package com.clinica.view;

import com.clinica.model.Paciente;
import com.clinica.util.Estilos;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {
    public static final String PANEL = "PANEL";
    public static final String CITAS = "CITAS";
    public static final String PACIENTES = "PACIENTES";
    public static final String MEDICOS = "MEDICOS";

    private final PanelGeneral panelGeneral = new PanelGeneral();
    private final PanelCitas panelCitas = new PanelCitas();
    private final PanelPacientes panelPacientes = new PanelPacientes();
    private final PanelMedicos panelMedicos = new PanelMedicos();

    private final Map<String, Recargable> paneles = new LinkedHashMap<>();
    private final Map<String, JButton> botones = new LinkedHashMap<>();
    private CardLayout tarjetas;

    public MainFrame() {
        initComponents();
        configurar();
    }

    private void configurar() {
        tarjetas = (CardLayout) pnlContenido.getLayout();
        botones.put(PANEL, btnPanel);
        botones.put(CITAS, btnCitas);
        botones.put(PACIENTES, btnPacientes);
        botones.put(MEDICOS, btnMedicos);
        UI.mano(btnPanel, btnCitas, btnPacientes, btnMedicos);

        panelGeneral.setVentana(this);
        panelCitas.setVentana(this);
        panelPacientes.setVentana(this);
        panelMedicos.setVentana(this);
        registrar(PANEL, panelGeneral, cardPanel);
        registrar(CITAS, panelCitas, cardCitas);
        registrar(PACIENTES, panelPacientes, cardPacientes);
        registrar(MEDICOS, panelMedicos, cardMedicos);

        ajustarTamano();
        mostrar(PANEL);
    }

    private void registrar(String clave, JPanel panel, JPanel tarjeta) {
        paneles.put(clave, (Recargable) panel);
        tarjeta.add(panel, BorderLayout.CENTER);
    }

    private void ajustarTamano() {
        Rectangle pantalla = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        if (pantalla.width >= 1440 && pantalla.height >= 900) {
            setSize(1440, 900);
            setLocationRelativeTo(null);
        } else {
            setBounds(pantalla);
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
    }

    public final void mostrar(String clave) {
        Recargable panel = paneles.get(clave);
        if (panel == null) {
            return;
        }
        botones.forEach((k, boton) -> {
            boolean activo = k.equals(clave);
            boton.setBackground(activo ? Estilos.MENU_ACTIVO : Estilos.MENU_FONDO);
            boton.setForeground(activo ? java.awt.Color.WHITE : Estilos.MENU_TEXTO);
        });
        tarjetas.show(pnlContenido, clave);
        panel.recargar();
    }

    public void actualizarPendientes(int pendientes) {
        btnCitas.setText(pendientes > 0
                ? "<html>Citas &nbsp;<font color='#FB7185'>● " + pendientes + "</font></html>" : "Citas");
    }

    public void irAPaciente(int idPaciente) {
        panelPacientes.seleccionarAlCargar(idPaciente);
        mostrar(PACIENTES);
    }

    public void irAMedico(String cmp) {
        panelMedicos.buscarAlCargar(cmp);
        mostrar(MEDICOS);
    }

    public void nuevaCita(Paciente pacientePreseleccionado) {
        DialogCita dialogo = pacientePreseleccionado == null
                ? new DialogCita(this)
                : new DialogCita(this, pacientePreseleccionado);
        if (dialogo.abrir()) {
            mostrar(CITAS);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        pnlMenu = new javax.swing.JPanel();
        pnlLogo = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        pnlOpciones = new javax.swing.JPanel();
        pnlPrincipal = new javax.swing.JPanel();
        lblSeccionPrincipal = new javax.swing.JLabel();
        btnPanel = new javax.swing.JButton();
        btnCitas = new javax.swing.JButton();
        btnPacientes = new javax.swing.JButton();
        btnMedicos = new javax.swing.JButton();
        pnlProximo = new javax.swing.JPanel();
        pnlProximoLista = new javax.swing.JPanel();
        lblSeccionProximo = new javax.swing.JLabel();
        btnHistorias = new javax.swing.JButton();
        btnConsultas = new javax.swing.JButton();
        btnRecetas = new javax.swing.JButton();
        btnMedicamentos = new javax.swing.JButton();
        btnPagos = new javax.swing.JButton();
        btnEspecialidades = new javax.swing.JButton();
        pnlUsuario = new javax.swing.JPanel();
        lblUsuario = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        pnlContenido = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        cardCitas = new javax.swing.JPanel();
        cardPacientes = new javax.swing.JPanel();
        cardMedicos = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Clínica Corazón - Sistema de gestión");
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setPreferredSize(new java.awt.Dimension(1440, 900));
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(pnlMenu, java.awt.BorderLayout.WEST);
        getContentPane().add(pnlContenido, java.awt.BorderLayout.CENTER);

        pnlMenu.setBackground(new java.awt.Color(15, 42, 67));
        pnlMenu.setPreferredSize(new java.awt.Dimension(236, 10));
        pnlMenu.setLayout(new java.awt.BorderLayout());
        pnlMenu.add(pnlLogo, java.awt.BorderLayout.NORTH);
        pnlMenu.add(pnlOpciones, java.awt.BorderLayout.CENTER);
        pnlMenu.add(pnlUsuario, java.awt.BorderLayout.SOUTH);

        pnlLogo.setBackground(new java.awt.Color(15, 42, 67));
        pnlLogo.setBorder(javax.swing.BorderFactory.createEmptyBorder(26, 24, 22, 24));
        pnlLogo.setLayout(new java.awt.BorderLayout());
        pnlLogo.add(lblLogo, java.awt.BorderLayout.WEST);

        lblLogo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblLogo.setForeground(new java.awt.Color(255, 255, 255));
        lblLogo.setText("♥  Clínica Corazón");

        pnlOpciones.setBackground(new java.awt.Color(15, 42, 67));
        pnlOpciones.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 12));
        pnlOpciones.setLayout(new java.awt.BorderLayout());
        pnlOpciones.add(pnlPrincipal, java.awt.BorderLayout.NORTH);
        pnlOpciones.add(pnlProximo, java.awt.BorderLayout.CENTER);

        pnlPrincipal.setBackground(new java.awt.Color(15, 42, 67));
        pnlPrincipal.setLayout(new java.awt.GridLayout(5, 1, 0, 4));
        pnlPrincipal.add(lblSeccionPrincipal);
        pnlPrincipal.add(btnPanel);
        pnlPrincipal.add(btnCitas);
        pnlPrincipal.add(btnPacientes);
        pnlPrincipal.add(btnMedicos);

        lblSeccionPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 11));
        lblSeccionPrincipal.setForeground(new java.awt.Color(111, 132, 153));
        lblSeccionPrincipal.setText("PRINCIPAL");
        lblSeccionPrincipal.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 12, 4, 0));

        btnPanel.setBackground(new java.awt.Color(15, 42, 67));
        btnPanel.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnPanel.setForeground(new java.awt.Color(220, 230, 240));
        btnPanel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPanel.setText("Panel");
        btnPanel.setFocusPainted(false);
        btnPanel.setBorderPainted(false);
        btnPanel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPanelActionPerformed(evt);
            }
        });

        btnCitas.setBackground(new java.awt.Color(15, 42, 67));
        btnCitas.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnCitas.setForeground(new java.awt.Color(220, 230, 240));
        btnCitas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCitas.setText("Citas");
        btnCitas.setFocusPainted(false);
        btnCitas.setBorderPainted(false);
        btnCitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCitasActionPerformed(evt);
            }
        });

        btnPacientes.setBackground(new java.awt.Color(15, 42, 67));
        btnPacientes.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnPacientes.setForeground(new java.awt.Color(220, 230, 240));
        btnPacientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPacientes.setText("Pacientes");
        btnPacientes.setFocusPainted(false);
        btnPacientes.setBorderPainted(false);
        btnPacientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPacientesActionPerformed(evt);
            }
        });

        btnMedicos.setBackground(new java.awt.Color(15, 42, 67));
        btnMedicos.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnMedicos.setForeground(new java.awt.Color(220, 230, 240));
        btnMedicos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMedicos.setText("Médicos");
        btnMedicos.setFocusPainted(false);
        btnMedicos.setBorderPainted(false);
        btnMedicos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMedicosActionPerformed(evt);
            }
        });

        pnlProximo.setBackground(new java.awt.Color(15, 42, 67));
        pnlProximo.setLayout(new java.awt.BorderLayout());
        pnlProximo.add(pnlProximoLista, java.awt.BorderLayout.NORTH);

        pnlProximoLista.setBackground(new java.awt.Color(15, 42, 67));
        pnlProximoLista.setLayout(new java.awt.GridLayout(7, 1, 0, 4));
        pnlProximoLista.add(lblSeccionProximo);
        pnlProximoLista.add(btnHistorias);
        pnlProximoLista.add(btnConsultas);
        pnlProximoLista.add(btnRecetas);
        pnlProximoLista.add(btnMedicamentos);
        pnlProximoLista.add(btnPagos);
        pnlProximoLista.add(btnEspecialidades);

        lblSeccionProximo.setFont(new java.awt.Font("Segoe UI", 1, 11));
        lblSeccionProximo.setForeground(new java.awt.Color(111, 132, 153));
        lblSeccionProximo.setText("PRÓXIMAMENTE");
        lblSeccionProximo.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 12, 4, 0));

        btnHistorias.setBackground(new java.awt.Color(15, 42, 67));
        btnHistorias.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnHistorias.setForeground(new java.awt.Color(111, 132, 153));
        btnHistorias.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnHistorias.setText("Historias clínicas");
        btnHistorias.setFocusPainted(false);
        btnHistorias.setBorderPainted(false);
        btnHistorias.setEnabled(false);

        btnConsultas.setBackground(new java.awt.Color(15, 42, 67));
        btnConsultas.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnConsultas.setForeground(new java.awt.Color(111, 132, 153));
        btnConsultas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConsultas.setText("Consultas");
        btnConsultas.setFocusPainted(false);
        btnConsultas.setBorderPainted(false);
        btnConsultas.setEnabled(false);

        btnRecetas.setBackground(new java.awt.Color(15, 42, 67));
        btnRecetas.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnRecetas.setForeground(new java.awt.Color(111, 132, 153));
        btnRecetas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRecetas.setText("Recetas");
        btnRecetas.setFocusPainted(false);
        btnRecetas.setBorderPainted(false);
        btnRecetas.setEnabled(false);

        btnMedicamentos.setBackground(new java.awt.Color(15, 42, 67));
        btnMedicamentos.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnMedicamentos.setForeground(new java.awt.Color(111, 132, 153));
        btnMedicamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMedicamentos.setText("Medicamentos");
        btnMedicamentos.setFocusPainted(false);
        btnMedicamentos.setBorderPainted(false);
        btnMedicamentos.setEnabled(false);

        btnPagos.setBackground(new java.awt.Color(15, 42, 67));
        btnPagos.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnPagos.setForeground(new java.awt.Color(111, 132, 153));
        btnPagos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPagos.setText("Pagos");
        btnPagos.setFocusPainted(false);
        btnPagos.setBorderPainted(false);
        btnPagos.setEnabled(false);

        btnEspecialidades.setBackground(new java.awt.Color(15, 42, 67));
        btnEspecialidades.setFont(new java.awt.Font("Segoe UI", 0, 14));
        btnEspecialidades.setForeground(new java.awt.Color(111, 132, 153));
        btnEspecialidades.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEspecialidades.setText("Especialidades");
        btnEspecialidades.setFocusPainted(false);
        btnEspecialidades.setBorderPainted(false);
        btnEspecialidades.setEnabled(false);

        pnlUsuario.setBackground(new java.awt.Color(15, 42, 67));
        pnlUsuario.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 20, 24));
        pnlUsuario.setLayout(new java.awt.GridLayout(2, 1, 0, 0));
        pnlUsuario.add(lblUsuario);
        pnlUsuario.add(lblRol);

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblUsuario.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuario.setText("Administrador");

        lblRol.setFont(new java.awt.Font("Segoe UI", 0, 11));
        lblRol.setForeground(new java.awt.Color(111, 132, 153));
        lblRol.setText("Recepción");

        pnlContenido.setBackground(new java.awt.Color(241, 245, 249));
        pnlContenido.setLayout(new java.awt.CardLayout());
        pnlContenido.add(cardPanel, "PANEL");
        pnlContenido.add(cardCitas, "CITAS");
        pnlContenido.add(cardPacientes, "PACIENTES");
        pnlContenido.add(cardMedicos, "MEDICOS");

        cardPanel.setOpaque(false);
        cardPanel.setLayout(new java.awt.BorderLayout());

        cardCitas.setOpaque(false);
        cardCitas.setLayout(new java.awt.BorderLayout());

        cardPacientes.setOpaque(false);
        cardPacientes.setLayout(new java.awt.BorderLayout());

        cardMedicos.setOpaque(false);
        cardMedicos.setLayout(new java.awt.BorderLayout());

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPanelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPanelActionPerformed
        mostrar(PANEL);
    }//GEN-LAST:event_btnPanelActionPerformed

    private void btnCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCitasActionPerformed
        mostrar(CITAS);
    }//GEN-LAST:event_btnCitasActionPerformed

    private void btnPacientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPacientesActionPerformed
        mostrar(PACIENTES);
    }//GEN-LAST:event_btnPacientesActionPerformed

    private void btnMedicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMedicosActionPerformed
        mostrar(MEDICOS);
    }//GEN-LAST:event_btnMedicosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCitas;
    private javax.swing.JButton btnConsultas;
    private javax.swing.JButton btnEspecialidades;
    private javax.swing.JButton btnHistorias;
    private javax.swing.JButton btnMedicamentos;
    private javax.swing.JButton btnMedicos;
    private javax.swing.JButton btnPacientes;
    private javax.swing.JButton btnPagos;
    private javax.swing.JButton btnPanel;
    private javax.swing.JButton btnRecetas;
    private javax.swing.JPanel cardCitas;
    private javax.swing.JPanel cardMedicos;
    private javax.swing.JPanel cardPacientes;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblSeccionPrincipal;
    private javax.swing.JLabel lblSeccionProximo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JPanel pnlLogo;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JPanel pnlOpciones;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JPanel pnlProximo;
    private javax.swing.JPanel pnlProximoLista;
    private javax.swing.JPanel pnlUsuario;
    // End of variables declaration//GEN-END:variables
}
