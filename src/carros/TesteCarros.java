package carros;

import java.util.Scanner;

public class TesteCarros {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Carro 1");

        System.out.println("Qual o modelo do carro? ");
        String modelo1 = entrada.nextLine();

        System.out.println("Qual a marca do carro? ");
        String marca1 = entrada.nextLine();

        System.out.println("Qual o ano do carro? ");
        int ano1 = entrada.nextInt();

        System.out.println("O carro é alugado? ");
        boolean alugado1 = entrada.nextBoolean();

        Carro c1 = new Carro(modelo1, marca1, ano1, alugado1);

        entrada.nextLine();

        System.out.println("\nCarro 2");

        System.out.println("O carro é alugado? ");
        boolean alugado2 = entrada.nextBoolean();

        Carro c2 = new Carro(alugado2);

        entrada.nextLine();

        System.out.println("Qual o modelo do carro? ");
        c2.setModelo(entrada.nextLine());

        System.out.println("Qual a marca do carro? ");
        c2.setMarca(entrada.nextLine());

        System.out.println("Qual o ano do carro? ");
        c2.setAno(entrada.nextInt());

        System.out.println("\nDados");
        System.out.println(c1);
        System.out.println(c2);

//        Carro c1 = new Carro("Logan", "Renault", 2020, false);
//        Carro c2 = new Carro(true);
//
//        c2.setModelo("Mobi");
//        c2.setMarca("Fiat");
//        c2.setAno(2018);
//

//        c1.setModelo("Logan");
//        c1.setMarca("Renault");
//        c1.setAno(2020);
//        c1.setAlugado(false);
//
//        c2.setModelo("Mobi");
//        c2.setMarca("Fiat");
//        c2.setAno(2018);
//        c2.setAlugado(true);








    }
}
