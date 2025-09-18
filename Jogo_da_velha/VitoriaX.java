public class VitoriaX  {
    Cadeia cadeia;
    int stopX;
    int emptX;
    public VitoriaX(Cadeia cadeia) {
        this.cadeia = cadeia;
    }
    public void vitoriaX() {
        // vitórias das linhas e colunas, e das diagonais
        for (int j = 0; j < 3; j++) { // linha 
            if(cadeia.cadeia[0][j].equals("X") &&
            cadeia.cadeia[1][j].equals("X") &&
            cadeia.cadeia[2][j].equals("X") ) {    
            System.out.println("X WIN");
            this.stopX = 1;   
            } 
        } 
        for (int i = 0; i < 3; i++) {   
            if (cadeia.cadeia[i][0].equals("X") && // coluna
                cadeia.cadeia[i][1].equals("X") && 
                cadeia.cadeia[i][2].equals("X") ) {
                System.out.println("X WIN");
                this.stopX = 1; 
            }
        }                                               
        if (cadeia.cadeia[0][0].equals("X") &&  // diagonal principal
            cadeia.cadeia[1][1].equals("X") &&
            cadeia.cadeia[2][2].equals("X") ) {
            System.out.println("X WIN");
            this.stopX = 1;
        }
        if (cadeia.cadeia[0][2].equals("X") && // diagonal secundaria
            cadeia.cadeia[1][1].equals("X") &&
            cadeia.cadeia[2][0].equals("X") ) {
            System.out.println("X WIN");
            this.stopX = 1;
        }
        
    }             
    public void empateX() {
        emptX = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(cadeia.cadeia[i][j].equals("X") || cadeia.cadeia[i][j].equals("O")) {
                    emptX++;
                }        
            }
        }
        if (emptX == 9) {
            System.out.println("Empate");
            stopX = 1;
        }
    }
}
