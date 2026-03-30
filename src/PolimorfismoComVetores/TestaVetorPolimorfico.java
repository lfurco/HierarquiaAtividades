package PolimorfismoComVetores;

public class TestaVetorPolimorfico {
    public static void main(String[] args) {

        // Criando vetor do tipo da superclasse
        Desenvolvedor[] devs = new Desenvolvedor[4];    // Tamanho 4, igual foi pedido

        // Preenchendo TODOS os objetos
        devs[0] = new Junior("Lucas","Java", 2400, "Daniel");
        devs[1] = new Pleno("Bianca","C++", 5000, 6);
        devs[2] = new Senior("João","C#", 8000, 10);
        devs[3] = new Desenvolvedor("CR7","JavaScript", 2500);

        // Percorrendo o vetor
        for (Desenvolvedor dev : devs) {

            // Chama o CODAR
            dev.codar();

            // Imprime o resultado do método calcularBonus
            System.out.println("Bônus: " + dev.calcularBonus());

            // Imprime toString do objeto
            System.out.println(dev);

        }
    }
}