import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainGUI extends JFrame {

    private JTextField txtNama;
    private JTextField txtBounty;

    private final JButton btnTambah;

    private final DefaultTableModel model;

    private final JTable table;

    private final TargetDAO dao =
            new TargetDAO();

    public MainGUI() {

        btnTambah =
                new JButton("Tambahkan");

        model =
                new DefaultTableModel();

        table =
                new JTable(model);

        setTitle(
                "Database Buronan Nusantara Cyber"
        );

        setSize(600, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        JPanel panel =
                new JPanel(
                        new GridLayout(3, 2)
                );

        panel.add(
                new JLabel("Nama Target")
        );

        txtNama =
                new JTextField();

        panel.add(txtNama);

        panel.add(
                new JLabel("Harga Bounty")
        );

        txtBounty =
                new JTextField();

        panel.add(txtBounty);

        panel.add(
                new JLabel("")
        );

        panel.add(btnTambah);

        add(
                panel,
                BorderLayout.NORTH
        );

        model.addColumn("ID");
        model.addColumn("Nama Target");
        model.addColumn("Harga Bounty");

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        tampilData();

        btnTambah.addActionListener(e -> {

            try {

                String nama =
                        txtNama.getText();

                // [UAS] - Bukti Pemahaman
                // Validasi input bounty agar hanya menerima angka

                int bounty =
                        Integer.parseInt(
                                txtBounty.getText()
                        );

                Target t =
                        new Target(
                                nama,
                                bounty
                        );

                dao.simpanTarget(t);

                // [UAS] - Bukti Pemahaman
                // Refresh JTable setelah database berhasil diperbarui

                model.setRowCount(0);

                tampilData();

                txtNama.setText("");

                txtBounty.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Bounty harus berupa angka!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

            }

        });
    }

    private void tampilData() {

        for (Target t : dao.getAllTarget()) {

            model.addRow(
                    new Object[] {

                            t.getId(),

                            t.getNamaTarget(),

                            t.getHargaBounty()

                    }
            );

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new MainGUI().setVisible(true)
        );

    }
}