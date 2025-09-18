import java.util.Scanner;
public class Jogo {
      
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        PrimeiroX primeiroX = new PrimeiroX();
        PrimeiroO primeiroO = new PrimeiroO();
        int rodada = 2;
        
        externo:
        while (true) {
            int opc = 0;
            int opcW = 0;
            try {
                System.out.print("Quem vai começar\n1 - X\n2 - O\n-> ");
                opc = Integer.parseInt(leia.nextLine());
            }catch (Exception e) {}
            
                
            if (opc == 1) {
                System.out.println("alea jacta est!");
                primeiroX.primeiroX();
            }
            else if (opc == 2) {
                System.out.println("alea jacta est!");
                primeiroO.primeiroO();
            }
            else {
                System.out.println("Digite algo válido");
                continue;
            }
        
            while (true ) {
                try {
                    System.out.print("Deseja Continuar?\n1 - Sim\n2 - Não\n-> ");
                    opcW = Integer.parseInt(leia.nextLine());
                }catch(Exception e) {}
                
                
                if (opcW == 1) {
                    System.out.println("Rodada " + rodada);
                    rodada++;
                    continue externo;
                    
                }
                else if (opcW == 2) {
                    System.out.println("Fim do jogo");
                    break externo;
                }
                else {
                    System.out.println("Digite algo válido");
                    continue;
                }   
            
            }    
        
        } // while externo
        
    }   
}



