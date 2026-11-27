
public class Ejercicio1 {
    public static void main(String[] args) {
        int[][] matTresTres = new int[3][3];
        int iCount = 1;

        for (int iPosFila = 0; iPosFila < matTresTres.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < matTresTres.length; iPosColumna++) {
                matTresTres[iPosFila][iPosColumna] = iCount;
                iCount++;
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