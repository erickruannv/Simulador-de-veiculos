package simulador;

public class SimuladorDeTrafego {

    public void simular(Veiculo v1, Veiculo v2) {
        v1.interagir(v2);
        v1.acelerar();
        v2.acelerar();
    }
}