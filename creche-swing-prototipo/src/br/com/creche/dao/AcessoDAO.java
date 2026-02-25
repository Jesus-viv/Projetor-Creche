package br.com.creche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AcessoDAO {

    public static class ResultadoLogin {
        private int idUsuario;
        private String nomeUsuario;
        private String tipoUsuario;
        private String nivelAcesso;

        public ResultadoLogin(int idUsuario, String nomeUsuario,
                              String tipoUsuario, String nivelAcesso) {
            this.idUsuario = idUsuario;
            this.nomeUsuario = nomeUsuario;
            this.tipoUsuario = tipoUsuario;
            this.nivelAcesso = nivelAcesso;
        }

        public int getIdUsuario() { return idUsuario; }
        public String getNomeUsuario() { return nomeUsuario; }
        public String getTipoUsuario() { return tipoUsuario; }
        public String getNivelAcesso() { return nivelAcesso; }
    }

    public ResultadoLogin autenticar(String nomeUsuario, String senha) {
        String sql = "SELECT u.id_usuario, u.nome_usuario, u.tipo_usuario, a.nivel_acesso " +
                     "FROM usuario_sistema u " +
                     "JOIN tb_acesso a ON a.id_usuario = u.id_usuario " +
                     "WHERE u.nome_usuario = ? " +
                     "AND a.senha = ? " +
                     "AND u.ativo = 1 " +
                     "AND a.ativo = 1";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nomeUsuario);
            ps.setString(2, senha);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ResultadoLogin(
                        rs.getInt("id_usuario"),
                        rs.getString("nome_usuario"),
                        rs.getString("tipo_usuario"),
                        rs.getString("nivel_acesso")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}