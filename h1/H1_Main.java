package h1;

public class H1_Main {

    public static void main(String[] args){
        Cell[] c = new Cell[6];
        Cell[][] temp;

        c[0] = new Cell(0,4);
        c[1] = new Cell(1,1);
        c[2] = new Cell(2,2);
        c[3] = new Cell(2,3);
        c[4] = new Cell(3,1);
        c[5] = new Cell(3,2);

        Grid g = new Grid(c,4,5);

        for(int i = 0;i<4;i++){
            for(int j = 0;j<5;j++){
                temp = g.getGridArray();
                if(temp[i][j].isAlive()){
                    System.out.print(1 + " ");
                } else{
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }

        // Teste numLivNMethode - funktioniert

        //System.out.println(g.getGridArray()[3][2].getNumLivingNeighbours());

//        g.computeNextGen();
//        System.out.println();
//
//        for(int i = 0;i<4;i++){
//            for(int j = 0;j<5;j++){
//                temp = g.getGridArray();
//                if(temp[i][j].isAlive()){
//                    System.out.print(1 + " ");
//                } else{
//                    System.out.print(0 + " ");
//                }
//            }
//            System.out.println();
//        }
//
       System.out.println();
//
//        System.out.println(g.getGridArray()[2][3].getNumLivingNeighbours());

        g.computeGeneration(2);

        for(int i = 0;i<4;i++){
            for(int j = 0;j<5;j++){
                temp = g.getGridArray();
                if(temp[i][j].isAlive()){
                    System.out.print(1 + " ");
                } else{
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }




    }










}
