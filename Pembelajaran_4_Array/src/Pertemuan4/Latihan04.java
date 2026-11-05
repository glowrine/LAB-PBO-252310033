package Pertemuan4;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {

        ArrayList<ArrayList<String>> data = new ArrayList<>();

        for (int i = 0; i < 3; i++) {

            ArrayList<String> baris = new ArrayList<>();

            String nama = JOptionPane.showInputDialog("Masukkan Nama Lengkap:");
            String alamat = JOptionPane.showInputDialog("Masukkan Alamat:");
            String telp = JOptionPane.showInputDialog("Masukkan No Telepon:");

            baris.add(nama);
            baris.add(alamat);
            baris.add(telp);

            data.add(baris);
        }

        for (int i = 0; i < data.size() - 1; i++) {

            for (int j = 0; j < data.size() - 1 - i; j++) {

                if (data.get(j).get(0).compareToIgnoreCase(
                    data.get(j + 1).get(0)) > 0) {

                    ArrayList<String> sementara = data.get(j);

                    data.set(j, data.get(j + 1));
                    data.set(j + 1, sementara);
                }
            }
        }

        String output = "DATA MAHASISWA (ASCENDING)\n\n";

        for (int i = 0; i < data.size(); i++) {

            output += "Nama: " + data.get(i).get(0) + "\n";
            output += "Alamat: " + data.get(i).get(1) + "\n";
            output += "No Telp: " + data.get(i).get(2) + "\n\n";
        }

        JOptionPane.showMessageDialog(null, output);
    }
}
