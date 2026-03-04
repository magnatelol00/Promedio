package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import Operaciones.Persona;
import Operaciones.Procesos;
import javax.swing.JTextField;
import javax.swing.JButton;

public class VentanaOperaciones extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel panelPrincipal;
    private JTextField txtNombre;
    private JTextField txtDocumento;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;

    private JLabel lblResultado;
    private JLabel lblResPromedio;

    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnConsultar;
    private JButton btnEliminar;
    private JButton btnActualizar;
    private JButton btnLista;

    private JTextArea textArea;

    private Procesos misProcesos;

    public VentanaOperaciones() {
        misProcesos = new Procesos();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 620);
        setTitle("CALCULO DE PROMEDIO");
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    public void iniciarComponentes() {
        panelPrincipal = new JPanel();
        panelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(panelPrincipal);
        panelPrincipal.setLayout(null);

        JLabel lblTitulo = new JLabel("CALCULAR PROMEDIO");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblTitulo.setBounds(0, 10, 500, 42);
        panelPrincipal.add(lblTitulo);

        // Documento
        JLabel lblDocumento = new JLabel("Documento");
        lblDocumento.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblDocumento.setBounds(25, 65, 100, 24);
        panelPrincipal.add(lblDocumento);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(125, 65, 150, 24);
        panelPrincipal.add(txtDocumento);

        // Nombre
        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNombre.setBounds(25, 100, 100, 24);
        panelPrincipal.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(125, 100, 250, 24);
        panelPrincipal.add(txtNombre);

        // Notas
        JLabel lblNota1 = new JLabel("Nota 1");
        lblNota1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNota1.setBounds(25, 135, 58, 26);
        panelPrincipal.add(lblNota1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(94, 135, 41, 23);
        panelPrincipal.add(txtNota1);

        JLabel lblNota2 = new JLabel("Nota 2");
        lblNota2.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNota2.setBounds(155, 135, 58, 26);
        panelPrincipal.add(lblNota2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(224, 135, 41, 23);
        panelPrincipal.add(txtNota2);

        JLabel lblNota3 = new JLabel("Nota 3");
        lblNota3.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNota3.setBounds(294, 135, 58, 26);
        panelPrincipal.add(lblNota3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(355, 135, 41, 23);
        panelPrincipal.add(txtNota3);

        // Promedio y Resultado
        JLabel lblPromedio = new JLabel("Promedio:");
        lblPromedio.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblPromedio.setBounds(25, 175, 100, 30);
        panelPrincipal.add(lblPromedio);

        lblResPromedio = new JLabel("---");
        lblResPromedio.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblResPromedio.setBounds(130, 175, 200, 30);
        panelPrincipal.add(lblResPromedio);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblResultado.setBounds(25, 210, 400, 30);
        panelPrincipal.add(lblResultado);

        // Botones fila 1
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(25, 255, 100, 28);
        btnCalcular.addActionListener(this);
        panelPrincipal.add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(135, 255, 100, 28);
        btnLimpiar.addActionListener(this);
        panelPrincipal.add(btnLimpiar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(245, 255, 100, 28);
        btnConsultar.addActionListener(this);
        panelPrincipal.add(btnConsultar);

        btnLista = new JButton("Lista");
        btnLista.setBounds(355, 255, 100, 28);
        btnLista.addActionListener(this);
        panelPrincipal.add(btnLista);

        // Botones fila 2
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(135, 293, 100, 28);
        btnEliminar.addActionListener(this);
        panelPrincipal.add(btnEliminar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(245, 293, 100, 28);
        btnActualizar.addActionListener(this);
        panelPrincipal.add(btnActualizar);

        // Área de texto
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(25, 335, 455, 220);
        panelPrincipal.add(scrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            calcularProcesos();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnConsultar) {
            consultar();
        } else if (e.getSource() == btnEliminar) {
            eliminar();
        } else if (e.getSource() == btnActualizar) {
            actualizar();
        } else if (e.getSource() == btnLista) {
            mostrarLista();
        }
    }

    private void calcularProcesos() {
        try {
            String documento = txtDocumento.getText().trim();
            String nombre = txtNombre.getText().trim();

            if (documento.isEmpty() || nombre.isEmpty()) {
                textArea.setText("Complete documento y nombre.");
                return;
            }

            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());

            if (!misProcesos.validar(n1, n2, n3)) {
                lblResultado.setText("Notas deben estar entre 0 y 5.");
                lblResultado.setForeground(Color.RED);
                return;
            }

            Persona estudiante = new Persona();
            estudiante.setDocumento(documento);
            estudiante.setNombre(nombre);
            estudiante.setNota1(n1);
            estudiante.setNota2(n2);
            estudiante.setNota3(n3);

            double prom = (n1 + n2 + n3) / 3;
            estudiante.setPromedio(prom);

            lblResPromedio.setText(String.format("%.2f", prom));

            String respuesta = misProcesos.registrarPersona(estudiante);
            textArea.setText(respuesta.equals("ok")
                    ? "Persona registrada correctamente."
                    : "Aviso: " + respuesta);

            if (misProcesos.calcularDefinitiva(prom).equals("GANA")) {
                lblResultado.setText("RESULTADO: GANA LA MATERIA");
                lblResultado.setForeground(Color.GREEN);
            } else {
                lblResultado.setText("RESULTADO: PIERDE LA MATERIA");
                lblResultado.setForeground(Color.RED);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: ingrese solo números en las notas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResPromedio.setText("---");
        lblResultado.setText("Resultado:");
        lblResultado.setForeground(Color.BLACK);
        textArea.setText("");
    }

    private void consultar() {
        String documento = txtDocumento.getText().trim();
        if (documento.isEmpty()) {
            textArea.setText("Ingrese el documento a consultar.");
            return;
        }
        Persona p = misProcesos.consultarPersona(documento);
        if (p != null) {
            String info = "=== DATOS DE LA PERSONA ===\n";
            info += "Documento: " + p.getDocumento() + "\n";
            info += "Nombre:    " + p.getNombre() + "\n";
            info += "Nota 1:    " + p.getNota1() + "\n";
            info += "Nota 2:    " + p.getNota2() + "\n";
            info += "Nota 3:    " + p.getNota3() + "\n";
            info += "Promedio:  " + String.format("%.2f", p.getPromedio()) + "\n";
            info += "Estado:    " + (p.getPromedio() >= 3.5 ? "GANA" : "PIERDE");
            textArea.setText(info);
        } else {
            textArea.setText("Persona con documento '" + documento + "' no encontrada.");
        }
    }

    private void eliminar() {
        String documento = txtDocumento.getText().trim();
        if (documento.isEmpty()) {
            textArea.setText("Ingrese el documento a eliminar.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar persona con documento: " + documento + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String resultado = misProcesos.eliminarPersona(documento);
            textArea.setText(resultado.equals("ok")
                    ? "Persona eliminada correctamente."
                    : "Error: " + resultado);
            if (resultado.equals("ok")) limpiar();
        }
    }

    private void actualizar() {
        try {
            String documento = txtDocumento.getText().trim();
            String nombre = txtNombre.getText().trim();

            if (documento.isEmpty() || nombre.isEmpty()) {
                textArea.setText("Complete documento y nombre para actualizar.");
                return;
            }

            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());

            if (!misProcesos.validar(n1, n2, n3)) {
                textArea.setText("Error: las notas deben estar entre 0 y 5.");
                return;
            }

            Persona p = new Persona();
            p.setDocumento(documento);
            p.setNombre(nombre);
            p.setNota1(n1);
            p.setNota2(n2);
            p.setNota3(n3);
            p.setPromedio((n1 + n2 + n3) / 3);

            String resultado = misProcesos.actualizarPersona(p);
            textArea.setText(resultado.equals("ok")
                    ? "Persona actualizada correctamente."
                    : "Error: " + resultado);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: ingrese solo números en las notas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarLista() {
        String lista = misProcesos.imprimirLista();
        textArea.setText(lista);
        VentanaLista ventanaLista = new VentanaLista(lista);
        ventanaLista.setVisible(true);
    }
}