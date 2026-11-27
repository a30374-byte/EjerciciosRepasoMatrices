import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random rand = new Random();

        int[][] matTresTres = new int[3][3];
        int iCount = 1;
        int iNum;

        for (int iPosFila = 0; iPosFila < matTresTres.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < matTresTres.length; iPosColumna++) {
                iNum = rand.nextInt(100);
                matTresTres[iPosFila][iPosColumna] = iNum;
            }
        }

        for (int iPosFila = 0; iPosFila < matTresTres.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < matTresTres.length; iPosColumna++) {
                System.out.printf("%d ", matTresTres[iPosFila][iPosColumna]);
            }
            System.out.println();
        }
    }
}
