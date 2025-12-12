package com.mycompany.java;

import javax.swing.*;
import java.awt.event.*;

public class Data_Pegawai extends JFrame {

    JLabel lNama, lUsia, lJabatan, lTipe;
    JTextField tfNama, tfUsia, tfJabatan;
    JComboBox<String> cbTipe;
    JButton btnProses, btnBersih;
    JTextArea taOutput;
    JScrollPane scroll;

    public Data_Pegawai() {
        setTitle("Aplikasi Biodata Pegawai");
        setSize(420, 360);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lNama = new JLabel("Nama:");
        lUsia = new JLabel("Usia:");
        lJabatan = new JLabel("Jabatan:");
        lTipe = new JLabel("Tipe Pegawai:");

        tfNama = new JTextField();
        tfUsia = new JTextField();
        tfJabatan = new JTextField();
        cbTipe = new JComboBox<>(new String[]{"Pegawai Tetap", "Pegawai Kontrak"});

        btnProses = new JButton("Proses");
        btnBersih = new JButton("Bersihkan");

        taOutput = new JTextArea();
        scroll = new JScrollPane(taOutput);

        lNama.setBounds(20, 20, 80, 25);
        tfNama.setBounds(120, 20, 260, 25);

        lUsia.setBounds(20, 55, 80, 25);
        tfUsia.setBounds(120, 55, 80, 25);

        lJabatan.setBounds(20, 90, 80, 25);
        tfJabatan.setBounds(120, 90, 260, 25);

        lTipe.setBounds(20, 125, 120, 25);
        cbTipe.setBounds(120, 125, 150, 25);

        btnProses.setBounds(120, 165, 100, 30);
        btnBersih.setBounds(230, 165, 100, 30);

        scroll.setBounds(20, 210, 360, 100);

        add(lNama); add(tfNama);
        add(lUsia); add(tfUsia);
        add(lJabatan); add(tfJabatan);
        add(lTipe); add(cbTipe);
        add(btnProses); add(btnBersih);
        add(scroll);

     
        btnProses.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                prosesData();
            }
        });

        
        btnBersih.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tfNama.setText("");
                tfUsia.setText("");
                tfJabatan.setText("");
                taOutput.setText("");
                cbTipe.setSelectedIndex(0);
            }
        });
    }

    private void prosesData() {
        String nama = tfNama.getText().trim();
        String usiaStr = tfUsia.getText().trim();
        String jabatan = tfJabatan.getText().trim();
        String tipe = cbTipe.getSelectedItem().toString();

        if (nama.isEmpty() || usiaStr.isEmpty() || jabatan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi");
            return;
        }

        int usia;
        try {
            usia = Integer.parseInt(usiaStr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Usia harus angka!");
            return;
        }

        Pegawai p;
        String desk;

        if (tipe.equals("Pegawai Tetap")) {
            p = new PegawaiTetap(nama, usia, jabatan);
            desk = "Pegawai tetap bekerja full-time dan memiliki tunjangan.";
        } else {
            p = new PegawaiKontrak(nama, usia, jabatan);
            desk = "Pegawai kontrak bekerja sesuai durasi perjanjian.";
        }

        taOutput.setText(
            "=== BIODATA PEGAWAI ===\n" +
            "Nama     : " + p.getNama() + "\n" +
            "Usia     : " + p.getUsia() + "\n" +
            "Jabatan  : " + p.getJabatan() + "\n" +
            "Deskripsi: " + desk

            "=== BIODATA KONTRAK ===/n" +
            "Nama : " + p.getNama() + "/n" +
            "Usia : " + p.getusia() + "/n" +
            "Jabatan : " + p.getJabatan() + "/n" +
            "Deskripsi : " + desk
        );
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Data_Pegawai().setVisible(true);
        });
    }
}
