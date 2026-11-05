package Pertemuan4;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan06 {

    public static void main(String[] args) {

        int[][] A = new int[2][2];
        int[][] B = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                A[i][j] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        "Masukkan nilai A[" + i + "][" + j + "]"
                    )
                );

                B[i][j] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        "Masukkan nilai B[" + i + "][" + j + "]"
                    )
                );
            }
        }

        String output = "Matriks A:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                output += A[i][j] + " ";
            }
            output += "\n";
        }

        output += "\nMatriks B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                output += B[i][j] + " ";
            }
            output += "\n";
        }

        JOptionPane.showMessageDialog(null, output);
    }
}
