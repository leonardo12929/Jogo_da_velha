public class VitoriaO  {
    Cadeia cadeia;
    int stopO;
    int emptO;
    public VitoriaO(Cadeia cadeia) {
        this.cadeia = cadeia;
    }
    public void vitoriaO() {
        // vitórias das linhas e colunas, e das diagonais
        
        for (int j = 0; j < 3; j++) { // linha 
            if(cadeia.cadeia[0][j].equals("O") &&
            cadeia.cadeia[1][j].equals("O") &&
            cadeia.cadeia[2][j].equals("O") ) {    
            System.out.println("O WIN");
            this.stopO = 1;          
            } 
        }           
        for (int i = 0; i < 3; i++) {   
            if (cadeia.cadeia[i][0].equals("O") && // coluna
                cadeia.cadeia[i][1].equals("O") && 
                cadeia.cadeia[i][2].equals("O") ) {
                System.out.println("O WIN");
                this.stopO = 1;   
            }  
        }       
        if (cadeia.cadeia[0][0].equals("O") &&  // diagonal principal
            cadeia.cadeia[1][1].equals("O") &&
            cadeia.cadeia[2][2].equals("O") ) {
            System.out.println("O WIN");
            this.stopO = 1;
        }
        if (cadeia.cadeia[0][2].equals("O") && // diagonal secundaria
            cadeia.cadeia[1][1].equals("O") &&
            cadeia.cadeia[2][0].equals("O") ) {
            System.out.println("O WIN");
            this.stopO = 1;
        }
    }                                    
    public void empateO() {
        emptO = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(cadeia.cadeia[i][j].equals("X") || cadeia.cadeia[i][j].equals("O")) {
                    emptO++;
                }        
            }
        }
        if (emptO == 9) {
            System.out.println("Empate");
            stopO = 1;
        }
    }
}
