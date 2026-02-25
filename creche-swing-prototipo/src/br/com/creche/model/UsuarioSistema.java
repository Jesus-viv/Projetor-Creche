package br.com.creche.model;

public class UsuarioSistema {

    private int idUsuario;
    private String tipoUsuario; // Professor, Diretoria, Secretaria, Colaborador
    private int idOrigem;
    private String nomeUsuario;
    private boolean ativo;

    public UsuarioSistema() {}

    public UsuarioSistema(int idUsuario, String tipoUsuario, int idOrigem,
                          String nomeUsuario, boolean ativo) {
        this.idUsuario = idUsuario;
        this.tipoUsuario = tipoUsuario;
        this.idOrigem = idOrigem;
        this.nomeUsuario = nomeUsuario;
        this.ativo = ativo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public int getIdOrigem() {
        return idOrigem;
    }

    public void setIdOrigem(int idOrigem) {
        this.idOrigem = idOrigem;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}