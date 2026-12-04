package quiz;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;

public class guntingkertasbatu extends JFrame {

    String[] pilihan = {"Batu", "Gunting", "Kertas"};

    int scorePlayer = 0;
    int scoreComputer = 0;

    JLabel lblJudul, lblScore, lblPlayer, lblComputer, lblHasil;
    JButton btnBatu, btnGunting, btnKertas;

    public guntingkertasbatu() {
        setTitle("Suit");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null); 
        
        lblJudul = new JLabel("GUNTING BATU KERTAS");
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 24));
        lblJudul.setBounds(41, 40, 328, 30);
        getContentPane().add(lblJudul);

        
        lblScore = new JLabel("Player 0 : 0 Computer");
        lblScore.setForeground(new Color(255, 0, 102));
        lblScore.setHorizontalAlignment(SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.BOLD, 14));
        lblScore.setBounds(84, 214, 250, 25);
        getContentPane().add(lblScore);

      
        lblPlayer = new JLabel("Player : -");
        lblPlayer.setBounds(41, 99, 150, 25);
        getContentPane().add(lblPlayer);

       
        lblComputer = new JLabel(" - :Computer");
        lblComputer.setHorizontalAlignment(SwingConstants.RIGHT);
        lblComputer.setBounds(211, 99, 150, 25);
        getContentPane().add(lblComputer);

     
        btnBatu = new JButton("Batu");
        btnBatu.setBackground(new Color(255, 204, 255));
        btnBatu.setBounds(41, 134, 100, 40);
        getContentPane().add(btnBatu);

        btnGunting = new JButton("Gunting");
        btnGunting.setBackground(new Color(255, 255, 153));
        btnGunting.setBounds(151, 134, 100, 40);
        getContentPane().add(btnGunting);

        btnKertas = new JButton("Kertas");
        btnKertas.setBackground(new Color(153, 255, 153));
        btnKertas.setBounds(261, 134, 100, 40);
        getContentPane().add(btnKertas);

       
        lblHasil = new JLabel("Hasil : Silakan pilih!");
        lblHasil.setHorizontalAlignment(SwingConstants.CENTER);
        lblHasil.setFont(new Font("Arial", Font.BOLD, 16));
        lblHasil.setBounds(84, 249, 250, 30);
        getContentPane().add(lblHasil);
        
        JLabel lblNewLabel = new JLabel("SCORE");
        lblNewLabel.setForeground(new Color(255, 0, 102));
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 14));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(159, 199, 92, 12);
        getContentPane().add(lblNewLabel);

        
        btnBatu.addActionListener(e -> mainkan("Batu"));
        btnGunting.addActionListener(e -> mainkan("Gunting"));
        btnKertas.addActionListener(e -> mainkan("Kertas"));
    }

    void mainkan(String player) {
        int acak = (int) (Math.random() * 3);
        String computer = pilihan[acak];

        lblPlayer.setText("Player : " + player);
        lblComputer.setText(computer + " : Computer ");

        String hasil;
        if (player.equals(computer)) {
            hasil = "Seri!";
        } else if ((player.equals("Batu") && computer.equals("Gunting"))
                || (player.equals("Gunting") && computer.equals("Kertas"))
                || (player.equals("Kertas") && computer.equals("Batu"))) {
            hasil = "Kamu Menang!";
            scorePlayer++;
        } else {
            hasil = "Kamu Kalah!";
            scoreComputer++;
        }

        lblHasil.setText("Hasil : " + hasil);
        lblScore.setText("Score  Player " + scorePlayer + " : " + scoreComputer + " Computer");
    }

    public static void main(String[] args) {
        new guntingkertasbatu().setVisible(true);
    }
}