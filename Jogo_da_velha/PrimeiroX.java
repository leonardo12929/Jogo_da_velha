import java.util.Scanner;
public class PrimeiroX {
    
    public void primeiroX() {
        Scanner leia = new Scanner(System.in);
        Cadeia cadeia = new Cadeia();
        Exibir exibir = new Exibir(cadeia);
        VitoriaX vitoriaX = new VitoriaX(cadeia);
        VitoriaO vitoriaO = new VitoriaO(cadeia);
        InserirO inserirO = new InserirO(cadeia, exibir, vitoriaO);
        InserirX inserirX = new InserirX(cadeia, exibir, vitoriaX);
        exibir.exibir();
        externo:
        while (true) {
            try {
                System.out.println("Vez do X");
                System.out.print("Linha: ");
                int linhaX = Integer.parseInt(leia.nextLine());
                System.out.print("Coluna: ");
                int colunaX = Integer.parseInt(leia.nextLine());
                inserirX.inserirX(linhaX,colunaX);
                if (inserirX.vitoriaX.stopX == 1) {
                break;
                }
            }catch (Exception e) {
                System.out.println("Digite algo válido");
                exibir.exibir();
                continue;
            }
            while (true) {
                try {
                    System.out.println("Vez do O");
                    System.out.print("Linha: ");
                    int linhaO = Integer.parseInt(leia.nextLine());
                    System.out.print("Coluna: ");
                    int colunaO = Integer.parseInt(leia.nextLine());
                    
                    inserirO.inserirO(linhaO,colunaO);
                    if (inserirO.vitoriaO.stopO == 1) {
                        break externo;
                    }
                }catch (Exception e) {
                    System.out.println("Digite algo válido");
                    exibir.exibir();
                    continue;
                }
                continue externo;
            }          
            
        }    
        
    }   
}

