package br.com.creche.dao;

import br.com.creche.model.Professor;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public void inserir(Professor prof) throws SQLException {
        String sql = "INSERT INTO tb_professor (nome, cargo, data_contratacao, ativo) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, prof.getNome());
            ps.setString(2, prof.getCargo());
            ps.setDate(3, Date.valueOf(prof.getDataContratacao()));
            ps.setBoolean(4, prof.isAtivo());

            ps.executeUpdate();
        }
    }

    public List<Professor> listarTodos() throws SQLException {
        String sql = "SELECT * FROM tb_professor";
        List<Professor> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Professor p = new Professor();
                p.setIdProfessor(rs.getInt("id_professor"));
                p.setNome(rs.getString("nome"));
                p.setCargo(rs.getString("cargo"));
                Date data = rs.getDate("data_contratacao");
                if (data != null) {
                    p.setDataContratacao(data.toLocalDate());
                }
                p.setAtivo(rs.getBoolean("ativo"));
                lista.add(p);
            }
        }

        return lista;
    }
}