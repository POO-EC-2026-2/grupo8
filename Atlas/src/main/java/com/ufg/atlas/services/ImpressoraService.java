package com.ufg.atlas.services;

import com.github.anastaciocintra.escpos.EscPos;
import com.github.anastaciocintra.escpos.EscPosConst;
import com.github.anastaciocintra.escpos.image.BitonalThreshold;
import com.github.anastaciocintra.escpos.image.EscPosImage;
import com.github.anastaciocintra.escpos.image.CoffeeImageImpl;
import com.github.anastaciocintra.escpos.image.RasterBitImageWrapper;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.ItemSolicitado;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.text.Normalizer;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class ImpressoraService {

    private static final String IMPRESSORA_CONTAS = "/dev/impressora_contas";
    private static final String IMPRESSORA_COZINHA = "/dev/impressora_cozinha";
    private static final String CAMINHO_LOGO = "/com/ufg/atlas/imagens/logo_atlas.png";
    private static final int LARGURA_PAPEL = 32;
    private static final int LARGURA_MAXIMA_IMAGEM = 384;
    private static final int LARGURA_LOGO = 350;
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy", LOCALE_BR);
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm", LOCALE_BR);

    private final ItemSolicitadoDao itemSolicitadoDao;

    public ImpressoraService(ItemSolicitadoDao itemSolicitadoDao) {
        if (itemSolicitadoDao == null) {
            throw new IllegalArgumentException("ItemSolicitadoDao não pode ser nulo.");
        }
        this.itemSolicitadoDao = itemSolicitadoDao;
    }

    public void imprimirPedidoCozinha(Comanda comanda, List<ItemSolicitado> itens) throws IOException {
        validarComanda(comanda);
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter pelo menos um item.");
        }
        if (!impressoraConectada(IMPRESSORA_COZINHA)) {
            return;
        }
        try (FileOutputStream fluxo = new FileOutputStream(IMPRESSORA_COZINHA);
             EscPos impressora = new EscPos(fluxo)) {
            imprimirCabecalho(impressora);
            imprimirIdentificacao(impressora, comanda, System.currentTimeMillis());
            linha(impressora, "PEDIDO PARA COZINHA");
            linha(impressora, "------------------------------");
            for (ItemSolicitado item : itens) {
                imprimirItemPedido(impressora, item);
            }
            imprimirRodape(impressora);
        }
    }

    public void imprimirConta(Comanda comanda) throws IOException, SQLException {
        validarComanda(comanda);
        if (!impressoraConectada(IMPRESSORA_CONTAS)) {
            return;
        }
        List<ItemSolicitado> itens = itemSolicitadoDao.ListarPorComanda(comanda.obterId());
        try (FileOutputStream fluxo = new FileOutputStream(IMPRESSORA_CONTAS);
             EscPos impressora = new EscPos(fluxo)) {
            imprimirCabecalho(impressora);
            imprimirIdentificacao(impressora, comanda, System.currentTimeMillis());
            linha(impressora, "CONTA");
            linha(impressora, "------------------------------");
            double subtotal = 0.0;
            for (ItemSolicitado item : itens) {
                imprimirItemConta(impressora, item);
                subtotal += item.calcularTotal();
            }
            double total = subtotal - subtotal * comanda.obterDesconto() / 100.0;
            double gorjeta = total * 0.10;
            linha(impressora, "------------------------------");
            imprimirValor(impressora, "Subtotal", subtotal);
            if (comanda.obterDesconto() > 0) {
                imprimirValor(impressora, "Desconto " + formatarNumero(comanda.obterDesconto()) + "%", total - subtotal);
            }
            imprimirValor(impressora, "Total", total);
            imprimirValor(impressora, "Gorjeta 10%", gorjeta);
            imprimirValor(impressora, "Total + gorjeta", total + gorjeta);
            imprimirRodape(impressora);
        }
    }

    private boolean impressoraConectada(String caminho) {
        return new File(caminho).exists();
    }

    private void imprimirCabecalho(EscPos impressora) throws IOException {
        RasterBitImageWrapper wrapper = new RasterBitImageWrapper()
                .setJustification(EscPosConst.Justification.Center);
        impressora.write(wrapper, new EscPosImage(new CoffeeImageImpl(carregarLogo()), new BitonalThreshold()));
        centralizado(impressora, "PIQUIRAS FLAMBOYANT");
        linha(impressora, "------------------------------");
    }

    private void imprimirIdentificacao(EscPos impressora, Comanda comanda, long instante) throws IOException {
        var dataHora = Instant.ofEpochMilli(instante).atZone(ZoneId.systemDefault());
        linha(impressora, "DATA: " + DATA.format(dataHora));
        linha(impressora, "HORA: " + HORA.format(dataHora));
        linha(impressora, "COMANDA: #" + comanda.obterId());
        if (comanda.obterMesa() != null) {
            linha(impressora, "MESA: " + comanda.obterMesa().obterNumero());
        }
        if (comanda.obterFuncionario() != null) {
            quebrarEImprimir(impressora, "ATENDENTE: " + comanda.obterFuncionario().obterNome());
        }
    }

    private void imprimirItemPedido(EscPos impressora, ItemSolicitado item) throws IOException {
        String nome = item.obterProduto() == null ? "Item" : item.obterProduto().obterNome();
        quebrarEImprimir(impressora, item.obterQuantidade() + "x " + nome);
    }

    private void imprimirItemConta(EscPos impressora, ItemSolicitado item) throws IOException {
        String nome = item.obterProduto() == null ? "Item" : item.obterProduto().obterNome();
        quebrarEImprimir(impressora, item.obterQuantidade() + "x " + nome);
        imprimirValor(impressora, "  ", item.calcularTotal());
    }

    private void imprimirValor(EscPos impressora, String rotulo, double valor) throws IOException {
        NumberFormat formatoMoeda = NumberFormat.getNumberInstance(LOCALE_BR);
        formatoMoeda.setMinimumFractionDigits(2);
        formatoMoeda.setMaximumFractionDigits(2);
        String quantia = "R$ " + formatoMoeda.format(valor);
        int espacos = LARGURA_PAPEL - rotulo.length() - quantia.length();
        if (espacos >= 1) {
            linha(impressora, rotulo + " ".repeat(espacos) + quantia);
        } else {
            quebrarEImprimir(impressora, rotulo);
            linha(impressora, quantia);
        }
    }

    private void imprimirRodape(EscPos impressora) throws IOException {
        linha(impressora, "==============================");
        imprimirMarcaComTrademark(impressora);
        centralizado(impressora, "TENHA TUDO SOBRE CONTROLE");
        impressora.feed(4).cut(EscPos.CutMode.PART);
    }

    /** Renderiza a marca como imagem porque CP850 não possui o caractere ™. */
    private void imprimirMarcaComTrademark(EscPos impressora) throws IOException {
        String marca = "ATLAS INC ™";
        Font fonte = new Font(Font.SANS_SERIF, Font.BOLD, 20);
        BufferedImage medicao = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graficoMedicao = medicao.createGraphics();
        graficoMedicao.setFont(fonte);
        int largura = graficoMedicao.getFontMetrics().stringWidth(marca) + 8;
        int altura = graficoMedicao.getFontMetrics().getHeight() + 4;
        graficoMedicao.dispose();

        BufferedImage imagem = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D grafico = imagem.createGraphics();
        grafico.setFont(fonte);
        grafico.setColor(Color.BLACK);
        grafico.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        grafico.drawString(marca, 4, grafico.getFontMetrics().getAscent() + 2);
        grafico.dispose();

        RasterBitImageWrapper wrapper = new RasterBitImageWrapper()
                .setJustification(EscPosConst.Justification.Center);
        impressora.write(wrapper, new EscPosImage(new CoffeeImageImpl(imagem), new BitonalThreshold()));
    }

    private void linha(EscPos impressora, String texto) throws IOException {
        quebrarEImprimir(impressora, texto);
    }

    private void centralizado(EscPos impressora, String texto) throws IOException {
        imprimirTextoRaster(impressora, texto, true, true);
    }

    /** Imprime texto como bitmap para não depender da tabela de caracteres da impressora. */
    private void imprimirTextoRaster(EscPos impressora, String texto, boolean centralizar, boolean negrito)
            throws IOException {
        Font fonte = new Font(Font.MONOSPACED, negrito ? Font.BOLD : Font.PLAIN, 18);
        BufferedImage medicao = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graficoMedicao = medicao.createGraphics();
        graficoMedicao.setFont(fonte);
        int larguraTexto = graficoMedicao.getFontMetrics().stringWidth(texto);
        int alturaTexto = graficoMedicao.getFontMetrics().getHeight();
        graficoMedicao.dispose();

        double escalaHorizontal = larguraTexto > LARGURA_MAXIMA_IMAGEM - 8
                ? (LARGURA_MAXIMA_IMAGEM - 8.0) / larguraTexto : 1.0;
        int largura = Math.min(LARGURA_MAXIMA_IMAGEM,
                (int) Math.ceil(larguraTexto * escalaHorizontal) + 8);
        int altura = alturaTexto + 4;
        BufferedImage imagem = new BufferedImage(Math.max(1, largura), altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D grafico = imagem.createGraphics();
        grafico.setFont(fonte);
        grafico.setColor(Color.BLACK);
        grafico.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        grafico.scale(escalaHorizontal, 1.0);
        grafico.drawString(texto, 4, grafico.getFontMetrics().getAscent() + 2);
        grafico.dispose();

        EscPosConst.Justification alinhamento = centralizar
                ? EscPosConst.Justification.Center : EscPosConst.Justification.Left_Default;
        RasterBitImageWrapper wrapper = new RasterBitImageWrapper().setJustification(alinhamento);
        impressora.write(wrapper, new EscPosImage(new CoffeeImageImpl(imagem), new BitonalThreshold()));
    }

    /** Envolve palavras em até 32 colunas sem separar palavras entre linhas. */
    private void quebrarEImprimir(EscPos impressora, String texto) throws IOException {
        String normalizado = Normalizer.normalize(texto == null ? "" : texto, Normalizer.Form.NFC);
        StringBuilder linha = new StringBuilder();
        for (String palavra : normalizado.trim().split("\\s+")) {
            if (palavra.isEmpty()) {
                continue;
            }
            if (linha.length() > 0 && linha.length() + 1 + palavra.length() > LARGURA_PAPEL) {
                imprimirTextoRaster(impressora, linha.toString(), false, false);
                linha.setLength(0);
            }
            if (linha.length() > 0) {
                linha.append(' ');
            }
            linha.append(palavra);
        }
        if (linha.length() > 0) {
            imprimirTextoRaster(impressora, linha.toString(), false, false);
        }
    }

    private BufferedImage carregarLogo() throws IOException {
        try (InputStream recurso = ImpressoraService.class.getResourceAsStream(CAMINHO_LOGO)) {
            if (recurso == null) {
                throw new IOException("Logo da Atlas não encontrado nos recursos do aplicativo.");
            }
            BufferedImage original = ImageIO.read(recurso);
            if (original == null) {
                throw new IOException("O arquivo do logo da Atlas não é uma imagem válida.");
            }
            int largura = Math.min(LARGURA_LOGO, LARGURA_MAXIMA_IMAGEM);
            if (original.getWidth() == largura) {
                return original;
            }
            int altura = (int) Math.round(original.getHeight()
                    * (largura / (double) original.getWidth()));
            BufferedImage reduzida = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = reduzida.createGraphics();
            grafico.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            grafico.drawImage(original, 0, 0, reduzida.getWidth(), reduzida.getHeight(), null);
            grafico.dispose();
            return reduzida;
        }
    }

    private String formatarNumero(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(LOCALE_BR);
        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);
        return formato.format(valor);
    }

    private void validarComanda(Comanda comanda) {
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda não pode ser nula.");
        }
    }
}
