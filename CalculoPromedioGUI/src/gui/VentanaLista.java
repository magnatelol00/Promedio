package gui;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingConstants;

public class VentanaLista extends JFrame implements ActionListener {

    private JTextArea areaTexto;
    private JButton btnCerrar;

    public VentanaLista(String contenido) {
        setTitle("Lista de Personas");
        setSize(500, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblTitulo = new JLabel("LISTA DE PERSONAS REGISTRADAS");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 10, 490, 30);
        add(lblTitulo);

        areaTexto = new JTextArea();
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaTexto.setEditable(false);
        areaTexto.setText(contenido);

        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setBounds(20, 55, 450, 300);
        add(scrollPane);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(185, 370, 120, 30);
        btnCerrar.addActionListener(this);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            this.dispose();
        }
    }
}