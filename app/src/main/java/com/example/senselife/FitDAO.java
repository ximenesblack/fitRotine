package com.example.senselife;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class FitDAO {

    // Construtor sem nenhum parâmetro
    public FitDAO() {
    }



    // Modelo de dados auxiliar para substituir o Cursor do SQLite
    public static class UsuarioDTO {
        public double peso;
        public double altura;
        public int idade;
        public String sexo;

        public UsuarioDTO(double peso, double altura, int idade, String sexo) {
            this.peso = peso;
            this.altura = altura;
            this.idade = idade;
            this.sexo = sexo;
        }
    }



    // CREATE - Cadastrar Usuário
    public long cadastrarUsuario(String nome, String email, String senha) {
        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (con == null) return -1;

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, senha);
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // READ - Autenticar Usuário
    public int autenticar(String email, String senha) {
        String sql = "SELECT id_usuario FROM usuario WHERE email = ? AND senha = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con == null) return -1;

            stmt.setString(1, email);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_usuario");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // UPDATE - Atualizar Biometria
    public boolean atualizarBiometria(int idUser, double peso, double altura, int idade, String sexo) {
        String sql = "UPDATE usuario SET peso = ?, altura = ?, idade = ?, sexo = ? WHERE id_usuario = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con == null) return false;

            stmt.setDouble(1, peso);
            stmt.setDouble(2, altura);
            stmt.setInt(3, idade);
            stmt.setString(4, sexo);
            stmt.setInt(5, idUser);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ - Buscar Dados do Usuário
    public UsuarioDTO getUsuario(int idUser) {
        String sql = "SELECT peso, altura, idade, sexo FROM usuario WHERE id_usuario = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con == null) return null;

            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new UsuarioDTO(
                            rs.getDouble("peso"),
                            rs.getDouble("altura"),
                            rs.getInt("idade"),
                            rs.getString("sexo")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // CREATE / UPDATE - Salvar Rotina de Sono
    public void salvarSono(int idUser, String dormir, String acordar) {
        String sql = "REPLACE INTO rotina_sono (id_usuario, dormir, acordar) VALUES (?, ?, ?)";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con != null) {
                stmt.setInt(1, idUser);
                stmt.setString(2, dormir);
                stmt.setString(3, acordar);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CREATE - Cadastrar Carga
    public long cadastrarCarga(int idUser, String exercicio, double carga, int reps) {
        // DATE_FORMAT converte a data atual do MySQL para String no formato DD/MM/YYYY
        String sql = "INSERT INTO exercicio_carga (id_usuario, nome_exercicio, carga_kg, repeticoes, data_registro) " +
                "VALUES (?, ?, ?, ?, DATE_FORMAT(NOW(), '%d/%m/%Y'))";

        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (con == null) return -1;

            stmt.setInt(1, idUser);
            stmt.setString(2, exercicio);
            stmt.setDouble(3, carga);
            stmt.setInt(4, reps);
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // READ - Buscar Cargas Formatadas
    public List<String> getCargasFormatadas(int idUser) {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT id_exercicio, nome_exercicio, carga_kg, repeticoes , data_registro FROM exercicio_carga WHERE id_usuario = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con == null) return lista;

            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(rs.getInt("id_exercicio") + " - " +
                            rs.getString("nome_exercicio") + ": " +
                            rs.getDouble("carga_kg") + "kg (" +
                            rs.getInt("repeticoes") + " reps)");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // DELETE - Deletar Carga
    public boolean deletarCarga(int idCarga) {
        String sql = "DELETE FROM exercicio_carga WHERE id_exercicio = ?";
        try (Connection con = ConexaoMySQL.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            if (con == null) return false;

            stmt.setInt(1, idCarga);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}