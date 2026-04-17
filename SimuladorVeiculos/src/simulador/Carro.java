package simulador;

public class Carro extends Veiculo {

    private int portas;

    public Carro(String marca, String modelo, String placa) {
        super(marca, modelo, placa);
        this.portas = 4;
    }

    public Carro(String marca, String modelo, String placa, double velocidadeInicial) {
        super(marca, modelo, placa);
        setVelocidade(velocidadeInicial);
        this.portas = 4;
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 10);
    }

    @Override
    public void exibirStatus() {
        System.out.println("Carro: " + getMarca() + " " + getModelo() +
                " | Portas: " + portas +
                " | Velocidade: " + getVelocidade());
    }

    @Override
    public String toString() {
        return "Carro: " + getMarca() + " " + getModelo() +
                " - Velocidade: " + getVelocidade() + " km/h";
    }
}