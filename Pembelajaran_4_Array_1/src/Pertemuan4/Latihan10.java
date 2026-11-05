package Pertemuan4;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan10 {

    public static void main(String[] args) {

        String[] field = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        ArrayList<String> data = new ArrayList<>();

        for (int i = 0; i < field.length; i++) {

            String isi = JOptionPane.showInputDialog(
                "Masukkan " + field[i] + ":"
            );

            data.add(isi);
        }

        String output = "";

        for (int i = 0; i < field.length; i++) {

            output += field[i] + ": " + data.get(i) + "\n";
        }

        JOptionPane.showMessageDialog(
            null,
            output,
            "Message",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
