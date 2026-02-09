import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Produto implements Comparable<Produto> {
    private String nome;
    private double custoUnitario;
    private int quantidade;

    public Produto(String nome, double custoInicial, int quantidadeInicial) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        if (custoInicial < 0 || quantidadeInicial < 0) {
            throw new IllegalArgumentException("Custo e quantidade iniciais não podem ser negativos.");
        }
        this.nome = nome;
        this.custoUnitario = custoInicial;
        this.quantidade = quantidadeInicial;
    }

    public String getNome(){ return nome; }
    public void setNome(String nome){ 
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        this.nome = nome;
    }
    public double getCustoUnitario(){ return custoUnitario; }
    public int getQuantidade() { return quantidade; }
    public double getPreco(){ return 1.1 * custoUnitario; }

    public void adicionaItem(int novaQuantidade, double valorItem){
        if (novaQuantidade <= 0 || valorItem < 0) {
            System.err.println("Erro: Quantidade para adicionar deve ser positiva e valor não negativo.");
            return;
        }

        double custoTotalAtual = this.quantidade * this.custoUnitario;
        double custoTotalNovo = novaQuantidade * valorItem; 
        int novaQuantidadeTotal = this.quantidade + novaQuantidade;
        
        if (novaQuantidadeTotal > 0) {
            this.custoUnitario = (custoTotalAtual + custoTotalNovo) / novaQuantidadeTotal;
        } else {
            this.custoUnitario = 0.0;
        }

        this.quantidade = novaQuantidadeTotal;
    }

    public void removerEstoque(int quantidadeRemover){
        if (quantidadeRemover <= 0) {
            throw new IllegalArgumentException("A quantidade a remover deve ser positiva.");
        }

        if (quantidadeRemover > this.quantidade) {
            throw new EstoqueInsuficienteException("Não há estoque suficiente para remover " + quantidadeRemover + " unidades. Estoque atual: " + this.quantidade);
        }

        this.quantidade -= quantidadeRemover;
    }
    
    @Override
    public int compareTo(Produto outro) {
        return this.nome.compareTo(outro.nome);
    }

    @Override
    public String toString(){
        return String.format("%-25s | Qtd: %3d | Custo Unit.: R$%.2f", 
                             nome, quantidade, custoUnitario);
    }
}

class EstoqueComparator implements Comparator<Produto> {
    
    @Override
    public int compare(Produto p1, Produto p2) {
        return p1.getQuantidade() - p2.getQuantidade();
    }
}

class Aula3 {

    public static void main(String[] args) {
        List<Produto> inventario = new ArrayList<>();
        
        inventario.add(new Produto("Teclado Mecânico", 300.0, 50));
        inventario.add(new Produto("Notebook Lenovo", 3200.0, 5));
        inventario.add(new Produto("Monitor Dell 27", 1500.0, 15));
        inventario.add(new Produto("Mouse Gamer", 150.0, 10));

        System.out.println("--- 1. INVENTÁRIO ORIGINAL ---");
        inventario.forEach(System.out::println);

        Collections.sort(inventario);
        
        System.out.println("\n--- 2. ORDENADO POR NOME (A-Z) ---");
        inventario.forEach(System.out::println);

        Collections.sort(inventario, new EstoqueComparator());
        
        System.out.println("\n--- 3. ORDENADO POR QUANTIDADE (Crescente) ---");
        inventario.forEach(System.out::println);

        System.out.println("\n\n--- TESTE DE EXCEÇÃO (Estoque Insuficiente) ---");
        Produto produtoUnico = inventario.get(0);
        
        try {
            System.out.println("Produto em teste: " + produtoUnico.getNome() + " (Qtd: " + produtoUnico.getQuantidade() + ")");
            System.out.println("Tentando remover 20 unidades...");
            
            produtoUnico.removerEstoque(20); 
            
        } catch (EstoqueInsuficienteException e) {
            System.err.println("ERRO: " + e.getMessage());
        }
    }
}