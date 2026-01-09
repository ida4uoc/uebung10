package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbours;
    private boolean isAliveNextGen;

    public int getIndexCol() {
        return indexCol;
    }

    public int getIndexRow() {
        return indexRow;
    }

    public void setIndexCol(int indexCol) {
        this.indexCol = indexCol;
    }

    public void setIndexRow(int indexRow) {
        this.indexRow = indexRow;
    }

    public boolean isAliveNextGen() {
        return isAliveNextGen;
    }

    public void setAliveNextGen(boolean aliveNextGen) {
        isAliveNextGen = aliveNextGen;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public int getNumLivingNeighbours() {
        return numLivingNeighbours;
    }

    public void setNumLivingNeighbours(int numLivingNeighbours) {
        this.numLivingNeighbours = numLivingNeighbours;
    }

    public Cell(int indexRow, int indexCol, boolean alive){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public Cell(int indexRow, int indexCol){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
    }

    public void countLivingNeighbours(Cell[][] gridArray){
        int rowUp = this.getIndexRow() - 1;
        int rowDown = this.getIndexRow() + 1;
        int colLeft = this.getIndexCol() - 1;
        int colRight = this.getIndexCol() + 1;
        int livingNeighbours = 0;

        //Zeile drueber
        if(rowUp >= 0){
            if(gridArray[rowUp][this.getIndexCol()].isAlive()){
                livingNeighbours += 1;
            }
            if(colLeft >= 0){
                if(gridArray[rowUp][colLeft].isAlive()){
                    livingNeighbours += 1;
                }
            }
            if(colRight < gridArray[0].length){
                if(gridArray[rowUp][colRight].isAlive()){
                    livingNeighbours += 1;
                }
            }


        }
        //Zeile drunter
        if(rowDown<gridArray.length){
            if(gridArray[rowDown][this.getIndexCol()].isAlive()){
                livingNeighbours += 1;
            }
            if(colLeft >= 0){
                if(gridArray[rowDown][colLeft].isAlive()){
                    livingNeighbours += 1;
                }
            }
            if(colRight < gridArray[0].length){
                if(gridArray[rowDown][colRight].isAlive()){
                    livingNeighbours += 1;
                }
            }
        }
        // gleiche Zeile
        if(colLeft >= 0){
            if(gridArray[this.getIndexRow()][colLeft].isAlive()){
                livingNeighbours += 1;
            }
        }
        if(colRight < gridArray[0].length){
            if(gridArray[this.getIndexRow()][colRight].isAlive()){
                livingNeighbours += 1;
            }
        }

        this.setNumLivingNeighbours(livingNeighbours);
        this.decideNextStatus();
    }




    private void decideNextStatus(){
        if(this.isAlive()){
            if(this.getNumLivingNeighbours() < 2 || this.getNumLivingNeighbours() > 3){
                this.setAliveNextGen(false);
            }else{
                this.setAliveNextGen(true);
            }
        } else if(!this.isAlive()){
            if(this.getNumLivingNeighbours() == 3){
                this.setAliveNextGen(true);
            }else{
                this.setAliveNextGen(false);
            }
        }

    }
}
