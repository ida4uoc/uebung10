package h1;

public class Grid {

    Cell[][] gridArray;

    public void setGridArray(Cell[][] g){
        gridArray = g;
    }

    public Cell[][] getGridArray(){
        return gridArray;
    }

    public Grid(Cell[] cells, int gridRows, int gridCols){
        gridArray = new Cell[gridRows][gridCols];
        for(int i = 0;i<gridRows;i++){
            for(int j = 0;j<gridCols;j++){
                gridArray[i][j] = new Cell(i,j);
                for(int k = 0;k<cells.length;k++){
                    if(cells[k].getIndexRow() == i && cells[k].getIndexCol() == j){
                        gridArray[i][j].setAlive(true);
                    }
                }
            }
        }

        for(int i = 0;i<gridRows;i++){
            for(int j = 0;j<gridCols;j++){
                gridArray[i][j].countLivingNeighbours(gridArray);
            }
        }



    }




    public void computeNextGen(){
        for(int i = 0;i<gridArray.length;i++){
            for(int j = 0;j<gridArray[0].length;j++){
                gridArray[i][j].countLivingNeighbours(this.getGridArray());

            }
        }
        for(int i = 0;i<gridArray.length;i++){
            for(int j = 0;j<gridArray[0].length;j++){
                //aktualisiere generation
                gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
            }
        }

    }



    public void computeGeneration(int n){
        for(int t = 0; t<n;t++){
            computeNextGen();
        }
    }
}
