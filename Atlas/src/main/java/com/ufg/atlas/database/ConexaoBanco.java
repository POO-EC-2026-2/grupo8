package com.ufg.atlas.database;

import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

    public class ConexaoBanco {

        private static final String URL =
                "jdbc:sqlite:database/atlas.db";

        private static ConnectionSource conexao;

        public static void conectar() throws SQLException, IOException {

            Files.createDirectories(Path.of("database"));

            conexao = new JdbcConnectionSource(URL);

            System.out.println("Banco conectado com sucesso!");
        }

        public static ConnectionSource getConexao() {
            return conexao;
        }

        /** Inclui as colunas de autenticação em bancos locais criados por versões anteriores. */
        public static void atualizarTabelaFuncionario() throws SQLException {
            boolean temEmail = false;
            boolean temSenhaHash = false;
            boolean temLogado = false;
            try (var jdbc = DriverManager.getConnection(URL);
                 var consulta = jdbc.createStatement()) {
                try (ResultSet colunas = consulta.executeQuery("PRAGMA table_info(funcionarios)")) {
                    while (colunas.next()) {
                        String nome = colunas.getString("name");
                        temEmail |= "email".equalsIgnoreCase(nome);
                        temSenhaHash |= "senhaHash".equalsIgnoreCase(nome);
                        temLogado |= "logado".equalsIgnoreCase(nome);
                    }
                }
                if (!temEmail) {
                    consulta.executeUpdate("ALTER TABLE funcionarios ADD COLUMN email VARCHAR");
                }
                if (!temSenhaHash) {
                    consulta.executeUpdate("ALTER TABLE funcionarios ADD COLUMN senhaHash VARCHAR");
                }
                if (!temLogado) {
                    consulta.executeUpdate("ALTER TABLE funcionarios ADD COLUMN logado BOOLEAN NOT NULL DEFAULT 0");
                }
            }
        }

        public static void atualizarTabelaComanda() throws SQLException {
            boolean temEnviadaCozinhaEm = false;
            boolean temStatusCozinha = false;
            boolean temDesconto = false;
            try (var jdbc = DriverManager.getConnection(URL);
                 var consulta = jdbc.createStatement()) {
                try (ResultSet colunas = consulta.executeQuery("PRAGMA table_info(comandas)")) {
                    while (colunas.next()) {
                        String nome = colunas.getString("name");
                        temEnviadaCozinhaEm |= "enviadaCozinhaEm".equalsIgnoreCase(nome);
                        temStatusCozinha |= "statusCozinha".equalsIgnoreCase(nome);
                        temDesconto |= "desconto".equalsIgnoreCase(nome);
                    }
                }
                if (!temEnviadaCozinhaEm) {
                    consulta.executeUpdate(
                            "ALTER TABLE comandas ADD COLUMN enviadaCozinhaEm INTEGER NOT NULL DEFAULT 0");
                }
                if (!temStatusCozinha) {
                    consulta.executeUpdate("ALTER TABLE comandas ADD COLUMN statusCozinha VARCHAR");
                }
                if (!temDesconto) {
                    consulta.executeUpdate("ALTER TABLE comandas ADD COLUMN desconto DOUBLE NOT NULL DEFAULT 0");
                }
            }
        }

        public static void atualizarTabelaMesa() throws SQLException {
            boolean temLocalizacao = false;
            try (var jdbc = DriverManager.getConnection(URL);
                 var consulta = jdbc.createStatement()) {
                try (ResultSet colunas = consulta.executeQuery("PRAGMA table_info(mesas)")) {
                    while (colunas.next()) {
                        temLocalizacao |= "localizacao".equalsIgnoreCase(colunas.getString("name"));
                    }
                }
                if (!temLocalizacao) {
                    consulta.executeUpdate(
                            "ALTER TABLE mesas ADD COLUMN localizacao VARCHAR NOT NULL DEFAULT 'INTERNA'");
                }
            }
        }

        public static void atualizarTabelaItemSolicitado() throws SQLException {
            boolean temAlimento = false;
            boolean temBebida = false;
            boolean temEnviadoCozinhaEm = false;
            try (var jdbc = DriverManager.getConnection(URL);
                 var consulta = jdbc.createStatement()) {
                try (ResultSet colunas = consulta.executeQuery("PRAGMA table_info(itens_solicitados_comanda)")) {
                    while (colunas.next()) {
                        String nome = colunas.getString("name");
                        temAlimento |= "alimento_id".equalsIgnoreCase(nome);
                        temBebida |= "bebida_id".equalsIgnoreCase(nome);
                        temEnviadoCozinhaEm |= "enviadoCozinhaEm".equalsIgnoreCase(nome);
                    }
                }
                if (!temAlimento) {
                    consulta.executeUpdate("ALTER TABLE itens_solicitados_comanda ADD COLUMN alimento_id INTEGER");
                }
                if (!temBebida) {
                    consulta.executeUpdate("ALTER TABLE itens_solicitados_comanda ADD COLUMN bebida_id INTEGER");
                }
                if (!temEnviadoCozinhaEm) {
                    consulta.executeUpdate("ALTER TABLE itens_solicitados_comanda ADD COLUMN enviadoCozinhaEm BIGINT NOT NULL DEFAULT 0");
                }
            }
        }

        public static void fechar() throws IOException {
            if (conexao != null) {
                conexao.closeQuietly();
                conexao = null;
            }
        }
    }
