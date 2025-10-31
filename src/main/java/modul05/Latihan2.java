/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul05;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 *
 * @author fahmi
 */
public class Latihan2 {
public static void main(String[] args) {
       // Menjalankan kode GUI di Event Dispatch thread (EDT)
       // Ini adalah praktik terbaik untuk menghindari masalah thread
       // Akan dijelaskan lebih detail nanti
       SwingUtilities.invokeLater(new Runnable () {
           public void run() {
               // 1. Buat objek JFrame
               JFrame frame = new JFrame ("Jendela Pertamaku");
           
               // 2. Atur ukuran jendela (lebar 400, tinggi 300)
               frame.setSize(400,300);
               
               JLabel label = new JLabel ("Ini adalah JLabel");
               // 2. Tambahkan JLabel ke JFrame
               // secara default, JFrame menggunakan BorderLayout,
               // dan .add() akan menambahkannya kebagian tengah (center).
               frame.add(label);
               
               // 3. Atur aksi saat tombol close (x) ditekan
               frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

               // 4. Buat jendela terlihat
               frame.setVisible(true);
           }
       });
   }    
}
