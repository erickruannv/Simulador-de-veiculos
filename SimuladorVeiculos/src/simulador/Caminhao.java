package simulador;

public class Caminhao extends Veiculo {

    public Caminhao(String marca, String modelo, String placa) {
        super(marca, modelo, placa);
    }

    @Override
    public double calcularConsumo() {
        return 5;
    }

    public void interagir(Caminhao c) {
        System.out.println("Caminhoes interagindo.");
    }
}