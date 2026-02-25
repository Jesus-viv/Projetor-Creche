package br.com.creche.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/db_creche_teste"
        + "?useSSL=false"
        + "&useUnicode=true"
        + "&characterEncoding=UTF-8"
        + "&serverTimezone=America/Sao_Paulo";

    // Ajuste o usuário e senha conforme seu MySQL
    private static final String USER = "root";
    private static final String PASS = "SUA_SENHA_AQUI";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}