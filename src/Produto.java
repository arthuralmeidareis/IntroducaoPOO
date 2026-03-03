public class Produto {
public  String nome;
public  double quantidade;
public Double preco;
public  void addProduto (int quantidade){
    this.quantidade += quantidade;
}
 public void removerProduto(int quantidade){
    this.quantidade -= quantidade;
 }
}
