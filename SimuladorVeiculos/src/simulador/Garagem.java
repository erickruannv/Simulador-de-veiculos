package simulador;

public class Garagem {

    private Veiculo[] veiculos;
    private int qtd;

    public Garagem(int tamanho) {
        veiculos = new Veiculo[tamanho];
        qtd = 0;
    }

    public void estacionar(Carro c) {
        adicionar(c);
    }

    public void estacionar(Moto m) {
        adicionar(m);
    }

    private void adicionar(Veiculo v) {
        if (qtd == veiculos.length) {
            System.out.println("Garagem cheia!");
            return;
        }
        veiculos[qtd++] = v;
    }

    public void listar() {
        for (int i = 0; i < qtd; i++) {
            System.out.println(veiculos[i]);
        }
    }
}