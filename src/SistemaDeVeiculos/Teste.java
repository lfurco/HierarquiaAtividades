package SistemaDeVeiculos;

public class Teste {
    public static void main(String[] args) {

        // instancias
        Aviao aviao = new Aviao("Airbus", "A320", 840, 11000);
        CarroEletrico carro = new CarroEletrico("BYD", "Dolphin", 160, 400);

        // Variável do tipo da classe pai
        Veiculo veiculo;

        //  SistemaDeVeiculos.Aviao
        veiculo = aviao;
        veiculo.mover(); // voar
        veiculo.abastecer(); // abastecer

        //  SistemaDeVeiculos.CarroEletrico
        veiculo = carro;
        veiculo.mover(); // mover carro
        veiculo.abastecer(); // abastecer
    }
}