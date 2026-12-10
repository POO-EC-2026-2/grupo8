package com.ufg.atlas.services;

import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.NivelAcesso;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.text.Normalizer;
import java.util.Base64;
import java.util.Locale;

public class AutenticacaoService {

    private static final int ITERACOES = 120_000;
    private static final int TAMANHO_SALT = 16;
    private static final int TAMANHO_HASH_BITS = 256;
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private final FuncionarioDao funcionarioDao;

    public AutenticacaoService(FuncionarioDao funcionarioDao) {
        this.funcionarioDao = funcionarioDao;
    }

    public Funcionario autenticar(String email, String senha) throws SQLException {
        if (email == null || email.isBlank() || senha == null || senha.isBlank()) {
            return null;
        }

        Funcionario funcionario = funcionarioDao.acharPeloEmail(normalizarEmail(email));
        if (funcionario == null || funcionario.obterSenhaHash() == null
                || !verificarSenha(senha, funcionario.obterSenhaHash())) {
            return null;
        }
        funcionario.definirLogado(true);
        funcionarioDao.atualizar(funcionario);
        return funcionario;
    }

    public void sair(Funcionario funcionario) throws SQLException {
        if (funcionario == null) {
            return;
        }
        for (Funcionario cadastrado : funcionarioDao.ListarTodos()) {
            if (cadastrado.obterId() == funcionario.obterId()) {
                cadastrado.definirLogado(false);
                funcionarioDao.atualizar(cadastrado);
            }
        }
    }

    public void cadastrarFuncionario(String nome, String email, String senha, NivelAcesso nivel)
            throws SQLException {
        if (nome == null || nome.isBlank() || email == null || email.isBlank()
                || senha == null || senha.length() < 8 || nivel == null) {
            throw new IllegalArgumentException("Preencha nome, e-mail, nível e senha (mínimo de 8 caracteres).");
        }

        String emailNormalizado = normalizarEmail(email);
        if (funcionarioDao.acharPeloEmail(emailNormalizado) != null) {
            throw new IllegalArgumentException("Já existe um funcionário com esse e-mail.");
        }

        funcionarioDao.criar(new Funcionario(nome.trim(), emailNormalizado, gerarHash(senha), nivel));
    }

    private static String normalizarEmail(String email) {
        return Normalizer.normalize(email.trim(), Normalizer.Form.NFKC).toLowerCase(Locale.ROOT);
    }

    private static String gerarHash(String senha) {
        byte[] salt = new byte[TAMANHO_SALT];
        ALEATORIO.nextBytes(salt);
        byte[] hash = derivar(senha.toCharArray(), salt, ITERACOES);
        return ITERACOES + "$" + Base64.getEncoder().encodeToString(salt)
                + "$" + Base64.getEncoder().encodeToString(hash);
    }

    private static boolean verificarSenha(String senha, String valorArmazenado) {
        try {
            String[] partes = valorArmazenado.split("\\$");
            if (partes.length != 3) {
                return false;
            }
            int iteracoes = Integer.parseInt(partes[0]);
            if (iteracoes < 1 || iteracoes > 1_000_000) {
                return false;
            }
            byte[] salt = Base64.getDecoder().decode(partes[1]);
            byte[] hashEsperado = Base64.getDecoder().decode(partes[2]);
            byte[] hashInformado = derivar(senha.toCharArray(), salt, iteracoes);
            return MessageDigest.isEqual(hashEsperado, hashInformado);
        } catch (IllegalArgumentException erro) {
            return false;
        }
    }

    private static byte[] derivar(char[] senha, byte[] salt, int iteracoes) {
        PBEKeySpec especificacao = new PBEKeySpec(senha, salt, iteracoes, TAMANHO_HASH_BITS);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(especificacao).getEncoded();
        } catch (GeneralSecurityException erro) {
            throw new IllegalStateException("Não foi possível proteger a senha.", erro);
        } finally {
            especificacao.clearPassword();
        }
    }
}
