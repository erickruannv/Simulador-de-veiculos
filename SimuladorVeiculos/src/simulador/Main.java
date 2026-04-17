package simulador;

public class Main {

    public static void main(String[] args) {

        Garagem garagem = new Garagem(5);

        Carro c1 = new Carro("Toyota", "Corolla", "ABC-1234");
        Moto m1 = new Moto("Honda", "CG", "XYZ-9999", 160);
        Caminhao cam1 = new Caminhao("Volvo", "FH", "TRK-2020");

        c1.abastecer(10);
        m1.abastecer(5);

        garagem.estacionar(c1);
        garagem.estacionar(m1);

        garagem.listar();

        SimuladorDeTrafego sim = new SimuladorDeTrafego();
        sim.simular(c1, m1);

        c1.exibirStatus();
        m1.exibirStatus();
        cam1.exibirStatus();
    }
}