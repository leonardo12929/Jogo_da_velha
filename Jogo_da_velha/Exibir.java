public class Exibir  {
    Cadeia cadeia;
    public Exibir(Cadeia cadeia) {
        this.cadeia = cadeia;
    }
    public void exibir() {
        System.out.println("   0  1  2");
         for (int i = 0; i <= 2; i++) {  // Exibir cedeia
            System.out.print(i + " ");
            for (int j = 0; j <= 2; j++) { 
                System.out.print("[" + cadeia.cadeia[i][j] + "]");
            }
            System.out.print("\n");
        }
        
    }
}
