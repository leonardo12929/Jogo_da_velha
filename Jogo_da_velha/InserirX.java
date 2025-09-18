
public class InserirX {
    Cadeia cadeia;
    Exibir exibir;
    VitoriaX vitoriaX;
    public InserirX(Cadeia cadeia, Exibir exibir, VitoriaX vitoriaX){
        this.cadeia = cadeia;
        this.exibir = exibir;
        this.vitoriaX = vitoriaX;
    }
    public void inserirX(int linha, int coluna) {
        if (cadeia.cadeia[linha][coluna] != "O") {
            this.cadeia.cadeia[linha][coluna] = "X";
            System.out.println("X jogou");
            this.exibir.exibir();
            this.vitoriaX.vitoriaX();
            this.vitoriaX.empateX();
        }
        else {
            System.out.println("Essa posição ja foi preenchida");
        }
        
    }

}
