package Pertemuan4;

import javax.swing.JOptionPane;

public class Latihan07 {

    public static void main(String[] args) {

        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] C = new int[2][2];

        int npm = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan NPM:")
        );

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

                if (npm % 2 != 0) {
                    C[i][j] = A[i][j] + B[i][j];
                } else {
                    C[i][j] = A[i][j] - B[i][j];
                }
            }
        }

        String output = "";

        if (npm % 2 != 0) {
            output += "Matriks C = A + B\n";
        } else {
            output += "Matriks C = A - B\n";
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                output += C[i][j] + " ";
            }
            output += "\n";
        }

        JOptionPane.showMessageDialog(null, output);
    }
}
