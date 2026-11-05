package Pertemuan4;
import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {

        int jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah array:")
        );

        int[] nilai = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            nilai[i] = Integer.parseInt(
                JOptionPane.showInputDialog(
                    "Data array ke-" + i + "\nMasukkan angka:"
                )
            );
        }

        int terbesar = nilai[0];
        int terkecil = nilai[0];

        String output = "";

        for (int i = 0; i < jumlah; i++) {

            output += "x[" + i + "]=" + nilai[i] + "\n";

            if (nilai[i] > terbesar) {
                terbesar = nilai[i];
            }

            if (nilai[i] < terkecil) {
                terkecil = nilai[i];
            }
        }

        output += "Nilai terbesar adalah " + terbesar + "\n";
        output += "Nilai terkecil adalah " + terkecil;

        JOptionPane.showMessageDialog(
            null, output, "Output Array",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
