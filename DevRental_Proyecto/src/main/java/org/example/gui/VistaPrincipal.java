package org.example.gui;

import org.example.modelo.*;
import org.example.mongo.ConexionMongo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import javax.swing.border.CompoundBorder;
import org.example.controller.AlquilerController;
import org.example.repository.mongo.MongoVehiculoRepository;
import org.example.service.VehiculoService;


public class VistaPrincipal extends JFrame {

    private AlquilerController controller;
    private JTextField txtCliente, txtDias;
    private JComboBox<Vehiculo> cmbVehiculos;
    private Agencia agencia = new Agencia();

    public VistaPrincipal() {

        MongoVehiculoRepository repo = new MongoVehiculoRepository();
        VehiculoService service = new VehiculoService(repo);
        controller = new AlquilerController(service);

        setTitle("DevRental – Alquiler de Vehículos");
        setSize(480, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== PANEL PRINCIPAL =====
        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBackground(new Color(240, 242, 245));
        principal.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(principal);

        // ===== TITULO =====
        JLabel titulo = new JLabel("🚗 DevRental", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(33, 150, 243));
        principal.add(titulo, BorderLayout.NORTH);

        // ===== TARJETA FORMULARIO =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 25, 20, 25)
        ));
        principal.add(form, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font fuenteLabel = new Font("Segoe UI", Font.PLAIN, 14);
        Font fuenteCampo = new Font("Segoe UI", Font.PLAIN, 14);

        // Cliente
        c.gridx = 0; c.gridy = 0;
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setFont(fuenteLabel);
        form.add(lblCliente, c);

        txtCliente = new JTextField();
        txtCliente.setFont(fuenteCampo);
        c.gridx = 1;
        form.add(txtCliente, c);

        // Días
        c.gridx = 0; c.gridy = 1;
        JLabel lblDias = new JLabel("Días:");
        lblDias.setFont(fuenteLabel);
        form.add(lblDias, c);

        txtDias = new JTextField();
        txtDias.setFont(fuenteCampo);
        c.gridx = 1;
        form.add(txtDias, c);

        // Vehículo
        c.gridx = 0; c.gridy = 2;
        JLabel lblVehiculo = new JLabel("Vehículo:");
        lblVehiculo.setFont(fuenteLabel);
        form.add(lblVehiculo, c);

        cmbVehiculos = new JComboBox<>();
        cmbVehiculos.setFont(fuenteCampo);
        c.gridx = 1;
        form.add(cmbVehiculos, c);

        // Botón
        JButton btnRegistrar = new JButton("Registrar Alquiler");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(76, 175, 80));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.addActionListener(e -> registrar());

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        form.add(btnRegistrar, c);

        // ===== FOOTER =====
        JLabel footer = new JLabel("Java Swing • MongoDB Atlas", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        footer.setForeground(Color.GRAY);
        principal.add(footer, BorderLayout.SOUTH);

        cargarVehiculos();
        setVisible(true);
    }

    // ===== MISMA LÓGICA =====
    private void cargarVehiculos() {
        cmbVehiculos.removeAllItems();
        agencia.obtenerDisponibles()
                .forEach(v -> cmbVehiculos.addItem(v));
    }

    // ===== MISMA LÓGICA =====
    private void registrar() {
        try {
            String cliente = txtCliente.getText();
            int dias = Integer.parseInt(txtDias.getText());
            Vehiculo v = (Vehiculo) cmbVehiculos.getSelectedItem();

            var alquiler = controller.registrar(cliente, v, dias);

            JOptionPane.showMessageDialog(this,
                    "Alquiler registrado\nTotal: $" + alquiler.getTotal());

            cargarVehiculos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Los días deben ser numéricos");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }


}
