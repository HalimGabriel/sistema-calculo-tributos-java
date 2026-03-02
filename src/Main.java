import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("===== Menu ======\n");
            System.out.println("1 - Alimentação (1%)");
            System.out.println("2 - Saúde (1.5%)");
            System.out.println("3 - Vestuário (2.5%)");
            System.out.println("4 - Cultura (4%)");
            System.out.println("0 - Sair");
            System.out.print("Escolha o tipo de produto: ");

            opcao = scanner.nextInt();

            if (opcao == 0){
                System.out.println("Encerrado...");
                break;
            }

            System.out.print("Digite o valor do produto: ");
            double valor = scanner.nextDouble();

            Produtos produto = null;

            switch (opcao){
                case 1:
                    produto = new Alimentacao();
                    break;
                case 2:
                    produto = new Saude();
                    break;
                case 3:
                    produto = new Vestuario();
                    break;
                case 4:
                    produto = new Cultura();
                    break;
                default:
                    System.out.println("Opção inválida!!");
                    continue;

            }

            double imposto = produto.imposto(valor);

            System.out.println("Valor do imposto: R$ " + imposto);
            System.out.println("Valor total com imposto: R$ " + (valor + imposto));
            System.out.println();

        } while (opcao != 0);

        scanner.close();

    }

}