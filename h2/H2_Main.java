package h2;

public class H2_Main {

    public static void main(String[] args){
        Spielbrett s = new Spielbrett(3);
        Feld[][] f = new Feld[3][3];
        f[0][0] = new Feld(false,'L');
        f[0][1] = new Feld(true,'R');
        f[0][2] = new Feld(false,'L');
        f[1][0] = new Feld(false,'L');
        f[1][1] = new Feld(true,'R');
        f[1][2] = new Feld(false,'U');
        f[2][0] = new Feld(false,'L');
        f[2][1] = new Feld(false,'U');
        f[2][2] = new Feld(false,'U');

        s.setBrett(f);

        Spielstein stein = new Spielstein(s,2,2);
        for(int i =1; i<= 7;i++){
            stein.go(i);
            System.out.println(stein.getCurrentRow() +" "+ stein.getCurrentCol());
        }

    }


}
