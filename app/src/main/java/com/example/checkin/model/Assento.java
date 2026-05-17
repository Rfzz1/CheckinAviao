package com.example.checkin.model;

public class Assento {

    private String codigo;
    private boolean ocupado;
    private boolean vazio;
    private boolean selecionado;
    private String usuario;
    private boolean easterEgg;

    public Assento() {

    }

    public Assento(
            String codigo,
            boolean ocupado,
            boolean vazio,
            boolean easterEgg
    ) {

        this.codigo = codigo;
        this.ocupado = ocupado;
        this.vazio = vazio;
        this.easterEgg = easterEgg;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public boolean isEasterEgg() {
        return easterEgg;
    }

    public void setEasterEgg(boolean easterEgg) {
        this.easterEgg = easterEgg;
    }

    public boolean isVazio() {
        return vazio;
    }

    public void setVazio(boolean vazio) {
        this.vazio = vazio;
    }

    public boolean isSelecionado() {
        return selecionado;
    }

    public void setSelecionado(boolean selecionado) {
        this.selecionado = selecionado;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
