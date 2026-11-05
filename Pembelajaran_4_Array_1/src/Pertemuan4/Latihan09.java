package Pertemuan4;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan09 {

    public static void main(String[] args) {

        ArrayList<Integer> nilai = new ArrayList<>();

        int jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah array:")
        );

        for (int i = 0; i < jumlah; i++) {

            int angka = Integer.parseInt(
                JOptionPane.showInputDialog(
                    "Masukkan angka index ke-" + i
                )
            );

            nilai.add(angka);
        }

        int terbesar = nilai.get(0);
        int terkecil = nilai.get(0);

        String output = "";

        for (int i = 0; i < nilai.size(); i++) {

            output += "x[" + i + "]=" + nilai.get(i) + "\n";

            if (nilai.get(i) > terbesar) {
                terbesar = nilai.get(i);
            }

            if (nilai.get(i) < terkecil) {
                terkecil = nilai.get(i);
            }
        }

        output += "Nilai terbesar adalah " + terbesar + "\n";
        output += "Nilai terkecil adalah " + terkecil;

        JOptionPane.showMessageDialog(null, output);
    }
}
