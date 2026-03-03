import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Produto produto = new Produto();

        System.out.println("Digite as informações do produto:");

        System.out.println("Digite o nome do produto:");
        produto.nome = entrada.next();

        System.out.println("Digite o preço:");

        produto.preco = entrada.nextDouble();

        System.out.println("Digite a quantidade em estoque:");
        produto.quantidade = entrada.nextDouble();

        System.out.println("Confirmação dos dados : " + produto.nome +" , R$ " + produto.preco +" e o estoque atual é:" + produto.quantidade + "O preço total em estoque será: R$");
        System.out.printf("%.2f,",produto.quantidade*produto.preco);
        System.out.println("Deseja acrescentar produtos ao estoque?");
        int quantidade = entrada.nextInt();
        produto.addProduto(quantidade);

        System.out.println("Confirmação dos dados : " + produto.nome +" , R$ " + produto.preco +" e o estoque atual é:" + produto.quantidade +"O preço total em estoque será: R$");
        System.out.printf("%.2f,",produto.quantidade*produto.preco);
        System.out.println("Deseja remover produtos do estoque?");
         quantidade = entrada.nextInt();
        produto.removerProduto(quantidade);

        System.out.println("Atualização após a remoção de produtos : " + produto.nome +" , R$ " + produto.preco +" e o estoque atual é:" + produto.quantidade);
        System.out.printf("%.2f,",produto.quantidade*produto.preco);

        entrada.close();
    }
}