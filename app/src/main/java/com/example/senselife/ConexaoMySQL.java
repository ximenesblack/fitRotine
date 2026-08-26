package com.example.senselife;

import android.os.StrictMode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL {
        private  static final String URL = "jdbc:mysql://10.15.107.55:3307/rotina?useSSL=false&allowPublicKeyRetrieval=true";
        private static final String USUARIO = "senac"; //super usuario do banco de dados
        private static final String SENHA = "123";

        public static Connection conectar() {
            try {
                try {
                    Class.forName("com.mysql.jdbc.Driver");
                    StrictMode.ThreadPolicy policy = new
                            StrictMode.ThreadPolicy.Builder().permitAll().build();
                    StrictMode.setThreadPolicy(policy);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
                return DriverManager.getConnection(URL, USUARIO, SENHA);
            } catch (SQLException e) {
                System.out.println("Erro ao conectar: " + e.getMessage());
                return null;

            }
        }

        public static void fecharConexao(Connection conexao) {
            try {
                if (conexao != null) {
                    conexao.close();
                }
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }


        public void validarUsuario(String nomeOuEmail, String senha) {
            Connection db = ConexaoMySQL.conectar();

            // Consulta SQL com placeholders (?) para evitar SQL Injection
            String query = "SELECT * FROM usuarios WHERE (nome = ? OR email = ?) AND senha = ?";
            String[] parametros = new String[]{nomeOuEmail, nomeOuEmail, senha};


            if (query.equals(parametros)) {
                boolean UsuariExiste;
            } else {
                boolean NULL;
                ;
            }
        }
    }



