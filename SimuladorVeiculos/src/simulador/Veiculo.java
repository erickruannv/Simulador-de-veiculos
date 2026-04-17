package simulador;

import java.util.Objects;

public class Veiculo {

    private String marca;
    private String modelo;
    private double velocidade;
    private String placa;
    private double combustivel;

    public Veiculo(String marca, String modelo, String placa) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.velocidade = 0;
        this.combustivel = 0;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getVelocidade() { return velocidade; }
    public String getPlaca() { return placa; }
    public double getCombustivel() { return combustivel; }

    public void setVelocidade(double velocidade) { this.velocidade = velocidade; }
    public void setCombustivel(double combustivel) { this.combustivel = combustivel; }

    public void acelerar() { velocidade += 10; }

    public void acelerar(int incremento) { velocidade += incremento; }

    public void frear() { velocidade -= 10; if (velocidade < 0) velocidade = 0; }

    public void frear(int decremento) { velocidade -= decremento; if (velocidade < 0) velocidade = 0; }

    public void ligar() { System.out.println("Veiculo ligado."); }

    public void ligar(String modo) { System.out.println("Veiculo ligado no modo " + modo); }

    public void abastecer(double litros) { combustivel += litros; }

    public void abastecer(double litros, String tipo) { combustivel += litros; }

    public double calcularConsumo() { return 10; }

    public void interagir(Veiculo outro) {
        System.out.println("Veiculos passando lado a lado.");
    }

    public void exibirStatus() {
        System.out.println("Veiculo: " + marca + " " + modelo);
    }

    @Override
    public String toString() {
        return "Veiculo: " + marca + " " + modelo + " - Velocidade: " + velocidade + " km/h";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Veiculo)) return false;
        Veiculo v = (Veiculo) obj;
        return Objects.equals(placa, v.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }
}