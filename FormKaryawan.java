import javax.swing.*;
import java.awt.*;
import java.io.*;

public class FormKaryawan extends JFrame {

    JTextField txtNIK, txtNama, txtTTL, txtTelepon, txtAlamat1, txtAlamat2;
    JTextArea txtAlamat;
    JRadioButton rbPria, rbWanita;
    JComboBox<String> cbStatus;
    JButton btnSimpan, btnReset;

    public FormKaryawan() {

        setTitle("Form Data Karyawan");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(10,2,5,5));

        panel.add(new JLabel("NIK"));
        txtNIK = new JTextField();
        panel.add(txtNIK);

        panel.add(new JLabel("Nama"));
        txtNama = new JTextField();
        panel.add(txtNama);

        panel.add(new JLabel("Tempat & Tanggal Lahir"));
        txtTTL = new JTextField();
        panel.add(txtTTL);

        panel.add(new JLabel("Jenis Kelamin"));

        JPanel panelJK = new JPanel();
        rbPria = new JRadioButton("Pria");
        rbWanita = new JRadioButton("Wanita");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbPria);
        bg.add(rbWanita);

        panelJK.add(rbPria);
        panelJK.add(rbWanita);
        panel.add(panelJK);

        panel.add(new JLabel("Telepon"));
        txtTelepon = new JTextField();
        panel.add(txtTelepon);

        panel.add(new JLabel("Status Pernikahan"));
        cbStatus = new JComboBox<>(new String[]{
                "Belum Menikah","Menikah","Cerai"
        });
        panel.add(cbStatus);

        panel.add(new JLabel("Alamat Lengkap"));
        txtAlamat = new JTextArea(3,20);
        panel.add(new JScrollPane(txtAlamat));

        panel.add(new JLabel("Alamat 1"));
        txtAlamat1 = new JTextField();
        panel.add(txtAlamat1);

        panel.add(new JLabel("Alamat 2"));
        txtAlamat2 = new JTextField();
        panel.add(txtAlamat2);

        // Tombol
        JPanel panelBtn = new JPanel();

        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");

        panelBtn.add(btnSimpan);
        panelBtn.add(btnReset);

        add(panel, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);

        // EVENT SIMPAN (KE FILE)
        btnSimpan.addActionListener(e -> simpanData());

        // EVENT RESET
        btnReset.addActionListener(e -> resetForm());

        setVisible(true);
    }

    // Method Simpan ke File
    private void simpanData() {

        String jk = rbPria.isSelected() ? "Pria" :
                    rbWanita.isSelected() ? "Wanita" : "-";

        try {

            FileWriter fw = new FileWriter("data_karyawan.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("================================\n");
            bw.write("NIK        : " + txtNIK.getText() + "\n");
            bw.write("Nama       : " + txtNama.getText() + "\n");
            bw.write("TTL        : " + txtTTL.getText() + "\n");
            bw.write("JK         : " + jk + "\n");
            bw.write("Telepon    : " + txtTelepon.getText() + "\n");
            bw.write("Status     : " + cbStatus.getSelectedItem() + "\n");
            bw.write("Alamat     : " + txtAlamat.getText() + "\n");
            bw.write("Alamat 1   : " + txtAlamat1.getText() + "\n");
            bw.write("Alamat 2   : " + txtAlamat2.getText() + "\n");

            bw.close();

            JOptionPane.showMessageDialog(this,
                    "Data berhasil disimpan!");

            resetForm();

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan file!");
        }
    }

    // Method Reset
    private void resetForm() {

        txtNIK.setText("");
        txtNama.setText("");
        txtTTL.setText("");
        txtTelepon.setText("");
        txtAlamat.setText("");
        txtAlamat1.setText("");
        txtAlamat2.setText("");

        rbPria.setSelected(false);
        rbWanita.setSelected(false);

        cbStatus.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new FormKaryawan();
    }
}
