/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package Package_Formulario;

import Package_Clases.DatosPacienteCSV;
import Package_Clases.TomaSignosVitales;
import Package_Clases.Paciente;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 * Formulario de REPORTES: informe de pacientes atendidos.
 * A partir de las atenciones registradas (signos vitales en historias.csv)
 * muestra un resumen general y una tabla que se puede alternar entre
 * "Pacientes atendidos por día" y "Ranking de pacientes más atendidos".
 *
 * @author hp
 */
public class InformePacientes extends javax.swing.JInternalFrame {

    private final DatosPacienteCSV gestor = new DatosPacienteCSV();

    /**
     * Creates new form InformePacientes
     */
    public InformePacientes() {
        initComponents();

        estilizarTabla();
        generarReporte();

        // Envolvemos el contenido en un JScrollPane por si la pantalla es pequeña.
        javax.swing.JScrollPane scrollContenido = new javax.swing.JScrollPane(jPanel1);
        scrollContenido.setBorder(null);
        scrollContenido.getVerticalScrollBar().setUnitIncrement(16);
        setContentPane(scrollContenido);
    }

    // Aplica los estilos visuales de la tabla (se vuelve a llamar tras cada setModel)
    private void estilizarTabla() {
        tblReporte.putClientProperty("FlatLaf.style",
                "rowHeight:34;"
                + "showHorizontalLines:true;"
                + "gridColor:#E5E7EB;"
                + "selectionBackground:#E8F1FF;"
                + "selectionForeground:#1F2937;"
                + "font:14 'Segoe UI';");
        tblReporte.getTableHeader().putClientProperty("FlatLaf.style",
                "height:40;"
                + "background:#F8F9FA;"
                + "foreground:#000000;"
                + "font:bold 14 'Segoe UI';");
        tblReporte.getTableHeader().setReorderingAllowed(false);
        tblReporte.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblReporte.setFillsViewportHeight(true);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tblReporte.getColumnCount(); i++) {
            // Centramos todo salvo la columna "Paciente" (nombre), que va a la izquierda
            if (!"Paciente".equals(tblReporte.getColumnName(i))) {
                tblReporte.getColumnModel().getColumn(i).setCellRenderer(centro);
            }
        }
    }

    private DefaultTableModel modeloNoEditable(Object[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    // Calcula el resumen y llena la tabla según el tipo de informe seleccionado
    private void generarReporte() {
        ArrayList<TomaSignosVitales> historias = gestor.listarTodasLasHistorias();

        // Conteo de atenciones por paciente (para resumen y ranking)
        LinkedHashMap<Integer, Integer> porPaciente = new LinkedHashMap<>();
        for (TomaSignosVitales hc : historias) {
            porPaciente.merge(hc.getIdPaciente(), 1, Integer::sum);
        }

        // Resumen general
        int totalAtenciones = historias.size();
        int pacientesDistintos = porPaciente.size();

        int idMax = -1;
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> e : porPaciente.entrySet()) {
            if (e.getValue() > maxCount) {
                maxCount = e.getValue();
                idMax = e.getKey();
            }
        }
        String pacienteMax = "—";
        if (idMax != -1) {
            Paciente p = gestor.buscarPorId(idMax);
            String nombre = (p != null)
                    ? p.getNombre() + " " + p.getApellidoPaterno() + " " + p.getApellidoMaterno()
                    : "ID " + idMax;
            pacienteMax = nombre + " (" + maxCount + " atenciones)";
        }

        lblResumen.setText("<html>"
                + "<b>Total de atenciones:</b> " + totalAtenciones + " &nbsp;&nbsp;&nbsp; "
                + "<b>Pacientes distintos atendidos:</b> " + pacientesDistintos + " &nbsp;&nbsp;&nbsp; "
                + "<b>Paciente más atendido:</b> " + pacienteMax
                + "</html>");

        // Tabla según el tipo seleccionado
        if (cboTipo.getSelectedIndex() == 1) {
            // Ranking de pacientes más atendidos (de mayor a menor)
            DefaultTableModel m = modeloNoEditable(new Object[]{"Código", "Paciente", "N° Documento", "N° Atenciones"});
            List<Map.Entry<Integer, Integer>> entradas = new ArrayList<>(porPaciente.entrySet());
            entradas.sort((a, b) -> b.getValue() - a.getValue());
            for (Map.Entry<Integer, Integer> e : entradas) {
                Paciente p = gestor.buscarPorId(e.getKey());
                String nombre = (p != null)
                        ? p.getNombre() + " " + p.getApellidoPaterno() + " " + p.getApellidoMaterno()
                        : "";
                String doc = (p != null) ? p.getNumeroDocumento() : "";
                m.addRow(new Object[]{e.getKey(), nombre, doc, e.getValue()});
            }
            tblReporte.setModel(m);
        } else {
            // Pacientes atendidos por día (una fila por atención, con el paciente)
            DefaultTableModel m = modeloNoEditable(new Object[]{"Fecha", "Código", "Paciente", "N° Documento"});
            List<TomaSignosVitales> ordenadas = new ArrayList<>(historias);
            java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            ordenadas.sort((a, b) -> {
                try {
                    return java.time.LocalDate.parse(a.getFecha(), fmt)
                            .compareTo(java.time.LocalDate.parse(b.getFecha(), fmt));
                } catch (Exception ex) {
                    return a.getFecha().compareTo(b.getFecha());
                }
            });
            for (TomaSignosVitales hc : ordenadas) {
                Paciente p = gestor.buscarPorId(hc.getIdPaciente());
                String nombre = (p != null)
                        ? p.getNombre() + " " + p.getApellidoPaterno() + " " + p.getApellidoMaterno()
                        : "";
                String doc = (p != null) ? p.getNumeroDocumento() : "";
                m.addRow(new Object[]{hc.getFecha(), hc.getIdPaciente(), nombre, doc});
            }
            tblReporte.setModel(m);
        }

        // Reaplicamos estilos porque setModel reemplaza las columnas
        estilizarTabla();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        btnGenerar = new javax.swing.JButton();
        lblResumen = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporte = new javax.swing.JTable();
        btnCerrar = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Informe de Pacientes");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 102, 204));
        jLabel7.setText("INFORME DE PACIENTES");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Informe de pacientes atendidos a partir de los signos vitales registrados en el sistema.");

        lblTipo.setForeground(new java.awt.Color(22, 30, 64));
        lblTipo.setText("Tipo de informe :");

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pacientes atendidos por día", "Ranking de pacientes más atendidos" }));

        btnGenerar.setBackground(new java.awt.Color(0, 102, 204));
        btnGenerar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGenerar.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        lblResumen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblResumen.setForeground(new java.awt.Color(22, 30, 64));
        lblResumen.setText("Resumen");

        tblReporte.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblReporte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Código", "Paciente", "N° Documento"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblReporte.setRowHeight(30);
        jScrollPane1.setViewportView(tblReporte);

        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(51, 51, 51));
        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(lblResumen)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblTipo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGenerar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnCerrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerar))
                .addGap(16, 16, 16)
                .addComponent(lblResumen)
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        generarReporte();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JTable tblReporte;
    // End of variables declaration//GEN-END:variables
}
