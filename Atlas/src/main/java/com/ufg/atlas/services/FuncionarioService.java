package com.ufg.atlas.services;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.modelos.StatusComanda;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioService {

    private final FuncionarioDao funcionarioDao;
    private final ComandaDao comandaDao;


    public FuncionarioService(FuncionarioDao funcionarioDao) {
        this(funcionarioDao, null);
    }


    public FuncionarioService(FuncionarioDao funcionarioDao, ComandaDao comandaDao) {
        if (funcionarioDao == null) {
            throw new IllegalArgumentException("FuncionarioDao não pode ser nulo.");
        }
        this.funcionarioDao = funcionarioDao;
        this.comandaDao = comandaDao;
    }


    private void validarGerente(Funcionario operador) {
        if (operador == null) {
            throw new IllegalArgumentException("O funcionário não pode ser nulo.");
        }
        if (operador.obterNivel() != NivelAcesso.NIVEL_3) {
            throw new SecurityException("Apenas o gerente pode ver o quadro de funcionários.");
        }
    }


    public List<Funcionario> listarTodos(Funcionario operador) throws SQLException {
        validarGerente(operador);
        return funcionarioDao.ListarTodos();
    }


    public List<Funcionario> buscar(Funcionario operador, String termo) throws SQLException {
        validarGerente(operador);
        List<Funcionario> todos = funcionarioDao.ListarTodos();
        if (termo == null || termo.trim().isEmpty()) {
            return todos;
        }
        String texto = termo.trim().toLowerCase();
        List<Funcionario> encontrados = new ArrayList<>();
        for (Funcionario funcionario : todos) {
            String nome = funcionario.obterNome() == null ? "" : funcionario.obterNome().toLowerCase();
            String codigo = String.valueOf(funcionario.obterId());
            if (nome.contains(texto) || codigo.equals(texto)) {
                encontrados.add(funcionario);
            }
        }
        return encontrados;
    }


    public int contarLogados(Funcionario operador) throws SQLException {
        validarGerente(operador);
        int quantidade = 0;
        for (Funcionario funcionario : funcionarioDao.ListarTodos()) {
            if (funcionario.estaLogado()) {
                quantidade++;
            }
        }
        return quantidade;
    }


    public int contarAusentes(Funcionario operador) throws SQLException {
        validarGerente(operador);
        int quantidade = 0;
        for (Funcionario funcionario : funcionarioDao.ListarTodos()) {
            if (!funcionario.estaLogado()) {
                quantidade++;
            }
        }
        return quantidade;
    }


    public void cadastrar(Funcionario operador, String nome, String email, String senha, NivelAcesso nivel) throws SQLException {
        validarGerente(operador);
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do funcionário não pode ser vazio.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail do funcionário não pode ser vazio.");
        }
        if (!emailValido(email.trim())) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        if (senha == null || senha.length() < 8) {
            throw new IllegalArgumentException("A senha precisa ter pelo menos 8 caracteres.");
        }
        if (nivel == null) {
            throw new IllegalArgumentException("Escolha o cargo do funcionário.");
        }
        String emailNormalizado = AutenticacaoService.normalizarEmail(email);
        if (funcionarioDao.acharPeloEmail(emailNormalizado) != null) {
            throw new IllegalArgumentException("Já existe um funcionário com esse e-mail.");
        }
        funcionarioDao.criar(new Funcionario(nome.trim(), emailNormalizado, AutenticacaoService.gerarHash(senha), nivel));
    }


    public void excluir(Funcionario operador, Funcionario alvo) throws SQLException {
        validarGerente(operador);
        if (alvo == null) {
            throw new IllegalArgumentException("Escolha o funcionário que será excluído.");
        }
        if (alvo.obterId() == operador.obterId()) {
            throw new IllegalArgumentException("O gerente não pode excluir o próprio cadastro.");
        }
        if (temComandaAberta(alvo)) {
            throw new IllegalStateException("O funcionário tem comanda aberta. Feche a comanda antes de excluir o cadastro.");
        }
        funcionarioDao.deletar(alvo.obterId());
    }


    private boolean emailValido(String email) {
        int arroba = email.indexOf('@');
        if (arroba <= 0 || arroba != email.lastIndexOf('@') || email.contains(" ")) {
            return false;
        }
        String dominio = email.substring(arroba + 1);
        return dominio.indexOf('.') > 0 && !dominio.endsWith(".");
    }


    private boolean temComandaAberta(Funcionario funcionario) throws SQLException {
        if (comandaDao == null) {
            return false;
        }
        for (Comanda comanda : comandaDao.ListarTodos()) {
            boolean aberta = comanda.obterStatus() == StatusComanda.ABERTA
                    || comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE;
            if (aberta && comanda.obterFuncionario() != null
                    && comanda.obterFuncionario().obterId() == funcionario.obterId()) {
                return true;
            }
        }
        return false;
    }
}
