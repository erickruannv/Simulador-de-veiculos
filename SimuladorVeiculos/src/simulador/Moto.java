package simulador;

public class Moto extends Veiculo {

    private int cilindradas;

    public Moto(String marca, String modelo, String placa, int cilindradas) {
        super(marca, modelo, placa);
        this.cilindradas = cilindradas;
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 15);
    }

    @Override
    public void exibirStatus() {
        System.out.println("Moto: " + getMarca() + " " + getModelo() +
                " | Cilindradas: " + cilindradas +
                " | Velocidade: " + getVelocidade());
    }

    @Override
    public double calcularConsumo() {
        return 20;
    }
}