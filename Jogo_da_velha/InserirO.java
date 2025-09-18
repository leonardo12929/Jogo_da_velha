public class InserirO {
    Cadeia cadeia;
    Exibir exibir;
    VitoriaO vitoriaO;
    public InserirO(Cadeia cadeia, Exibir exibir, VitoriaO vitoriaO) {
        this.cadeia = cadeia;
        this.exibir = exibir;
        this.vitoriaO = vitoriaO;
    }
    public void inserirO(int linha, int coluna) {
        if (cadeia.cadeia[linha][coluna] != "X") {
            this.cadeia.cadeia[linha][coluna] = "O";
            System.out.println("O jogou");
            this.exibir.exibir();
            this.vitoriaO.vitoriaO();
            this.vitoriaO.empateO();
        }
        else {
            System.out.println("Essa posição ja foi preenchida");
        }
    }
}
