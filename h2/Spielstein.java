package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    public Spielstein(Spielbrett brett, int indexRow, int indexCol){
        currentRow = indexRow;
        currentCol = indexCol;
        this.brett = brett;
    }

    private boolean movesOut(){
        Feld[][] b = this.getBrett().getBrett();
        Feld pos = b[this.getCurrentRow()][this.getCurrentCol()];
        int r = this.getCurrentRow();
        int c = this.getCurrentCol();

        if(r == 0){
            if(pos.getDirection() == 'U'){
                return true;
            }
        } else if(c == 0){
            if(pos.getDirection() == 'L'){
                return true;
            }
        } else if(r == this.getBrett().getDim() - 1){
            if(pos.getDirection() == 'D'){
                return true;
            }
        } else if(c == this.getBrett().getDim() - 1){
            if(pos.getDirection() == 'R'){
                return true;
            }
        }
        return false;


    }

    public void go(int n) {
        Feld[][] b = this.getBrett().getBrett();
        Feld pos = b[this.getCurrentRow()][this.getCurrentCol()];
        int r = this.getCurrentRow();
        int c = this.getCurrentCol();

        if (!pos.isBoese()) {
            if (pos.getDirection() == 'U') {
                if(!this.movesOut()){
                    this.setCurrentRow(r-1);
                }
            } else if(pos.getDirection() == 'D'){
                if(!this.movesOut()){
                    this.setCurrentRow(r+1);
                }
            } else if(pos.getDirection() == 'L'){
                if(!this.movesOut()){
                    this.setCurrentCol(c-1);
                }
            } else if(pos.getDirection() == 'R'){
                if(!this.movesOut()){
                    this.setCurrentCol(c+1);
                }
            }
        }
    }

}
