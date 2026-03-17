package carros;

public class Carro {
    private String modelo;
    private String marca;
    private int ano;
    private boolean alugado;

    public Carro(String modelo, String marca, int ano, boolean alugado){
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.alugado = alugado;
    }

    public Carro(boolean alugado){
        this.alugado = alugado;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public int getAno() {
        return ano;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    @Override
    public String toString() {
        return "Carro: " + "modelo = '" + modelo + "'" + ", marca = '" + marca + "'" + ", ano = " + ano + ", alugado = " + alugado;
    }
}
