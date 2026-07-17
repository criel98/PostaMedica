/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package Package_Formulario;

import Package_Clases.DatosPacienteCSV;
import Package_Clases.TomaSignosVitales;
import Package_Clases.Paciente;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 * Formulario de CONSULTA de pacientes por número de documento.
 * Permite buscar entre los pacientes ya registrados, listarlos en una tabla y,
 * al seleccionar una fila, autocompletar sus datos personales junto con sus
 * últimos signos vitales registrados. Es un formulario de solo lectura: no
 * modifica ninguna información.
 *
 * @author hp
 */
public class ConsultaPaciente extends javax.swing.JInternalFrame {

    private final DatosPacienteCSV gestor = new DatosPacienteCSV();
    private DefaultTableModel modeloTabla;

    /**
     * Creates new form ConsultaPaciente
     */
    public ConsultaPaciente() {
        initComponents();

        modeloTabla = (DefaultTableModel) tblConsulta.getModel();

        personalizarTabla();

        // Todos los campos son de solo lectura: esta pantalla únicamente consulta.
        bloquearCampos();

        // Cargamos de inicio todos los pacientes registrados.
        cargarTabla("");

        // Envolvemos el contenido en un JScrollPane para que, en pantallas
        // más pequeñas que el formulario, aparezca una barra de desplazamiento
        // y la sección de signos vitales siga siendo accesible.
        javax.swing.JScrollPane scrollContenido = new javax.swing.JScrollPane(jPanel1);
        scrollContenido.setBorder(null);
        scrollContenido.getVerticalScrollBar().setUnitIncrement(16);
        setContentPane(scrollContenido);
    }

    // Deja todos los campos como solo lectura (consulta)
    private void bloquearCampos() {
        javax.swing.JTextField[] campos = {
            txtId, txtNombres, txtApePaterno, txtApeMaterno, txtFechaNac,
            txtGenero, txtTipoDoc, txtNumDoc, txtTelefono,
            txtFecha, txtPeso, txtTalla, txtTemp, txtPulso, txtSat, txtPresion, txtRegistro
        };
        for (javax.swing.JTextField c : campos) {
            c.setEditable(false);
        }
    }

    // Estilos visuales de la tabla (coherentes con el resto del sistema)
    private void personalizarTabla() {
        tblConsulta.putClientProperty("FlatLaf.style",
                "rowHeight:34;"
                + "showHorizontalLines:true;"
                + "gridColor:#E5E7EB;"
                + "selectionBackground:#E8F1FF;"
                + "selectionForeground:#1F2937;"
                + "font:14 'Segoe UI';");
        tblConsulta.getTableHeader().putClientProperty("FlatLaf.style",
                "height:40;"
                + "background:#F8F9FA;"
                + "foreground:#000000;"
                + "font:bold 14 'Segoe UI';");
        tblConsulta.getTableHeader().setReorderingAllowed(false);
        tblConsulta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblConsulta.setFillsViewportHeight(true);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tblConsulta.getColumnCount(); i++) {
            if (i != 3) { // la columna "Paciente" (nombre) se deja alineada a la izquierda
                tblConsulta.getColumnModel().getColumn(i).setCellRenderer(centro);
            }
        }
    }

    // Carga en la tabla los pacientes registrados cuyo número de documento
    // contiene el filtro indicado. Si el filtro está vacío, muestra todos.
    private void cargarTabla(String filtro) {
        modeloTabla.setRowCount(0);
        String f = filtro == null ? "" : filtro.trim();
        java.util.ArrayList<Paciente> lista = gestor.listarPacientes();

        for (int i = lista.size() - 1; i >= 0; i--) {
            Paciente p = lista.get(i);
            if (f.isEmpty() || p.getNumeroDocumento().contains(f)) {
                modeloTabla.addRow(new Object[]{
                    p.getIdPaciente(),
                    p.getTipoDocumento(),
                    p.getNumeroDocumento(),
                    p.getNombre() + " " + p.getApellidoPaterno() + " " + p.getApellidoMaterno(),
                    p.getFechaNacimiento(),
                    p.getGenero(),
                    p.getNumeroTelefono()
                });
            }
        }
    }

    // Rellena los campos de datos y signos vitales del paciente seleccionado
    private void mostrarPaciente(Paciente p) {
        txtId.setText(String.valueOf(p.getIdPaciente()));
        txtNombres.setText(p.getNombre());
        txtApePaterno.setText(p.getApellidoPaterno());
        txtApeMaterno.setText(p.getApellidoMaterno());
        txtFechaNac.setText(p.getFechaNacimiento());
        txtGenero.setText(p.getGenero());
        txtTipoDoc.setText(p.getTipoDocumento());
        txtNumDoc.setText(p.getNumeroDocumento());
        txtTelefono.setText(String.valueOf(p.getNumeroTelefono()));

        // Últimos signos vitales registrados para este paciente (el más reciente)
        java.util.ArrayList<TomaSignosVitales> historial = gestor.listarHistoriasPorPaciente(p.getIdPaciente());
        if (historial.isEmpty()) {
            limpiarSignos();
            txtFecha.setText("Sin registro");
        } else {
            TomaSignosVitales hc = historial.get(historial.size() - 1);
            txtRegistro.setText(String.valueOf(hc.getIdRegistro()));
            txtFecha.setText(hc.getFecha());
            txtPeso.setText(String.valueOf(hc.getPeso()));
            txtTalla.setText(String.valueOf(hc.getTalla()));
            txtTemp.setText(String.valueOf(hc.getTemperatura()));
            txtPulso.setText(String.valueOf(hc.getPulso()));
            txtSat.setText(String.valueOf(hc.getSaturacion()));
            txtPresion.setText(hc.getPresionArterial());
        }
    }

    private void limpiarSignos() {
        txtRegistro.setText("");
        txtFecha.setText("");
        txtPeso.setText("");
        txtTalla.setText("");
        txtTemp.setText("");
        txtPulso.setText("");
        txtSat.setText("");
        txtPresion.setText("");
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
        lblDoc = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblConsulta = new javax.swing.JTable();
        lblSeccionDatos = new javax.swing.JLabel();
        jPanelDatos = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApePaterno = new javax.swing.JLabel();
        txtApePaterno = new javax.swing.JTextField();
        lblApeMaterno = new javax.swing.JLabel();
        txtApeMaterno = new javax.swing.JTextField();
        lblFechaNac = new javax.swing.JLabel();
        txtFechaNac = new javax.swing.JTextField();
        lblGenero = new javax.swing.JLabel();
        txtGenero = new javax.swing.JTextField();
        lblTipoDoc = new javax.swing.JLabel();
        txtTipoDoc = new javax.swing.JTextField();
        lblNumDoc = new javax.swing.JLabel();
        txtNumDoc = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblSeccionSignos = new javax.swing.JLabel();
        jPanelSignos = new javax.swing.JPanel();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblPeso = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        lblTalla = new javax.swing.JLabel();
        txtTalla = new javax.swing.JTextField();
        lblTemp = new javax.swing.JLabel();
        txtTemp = new javax.swing.JTextField();
        lblPulso = new javax.swing.JLabel();
        txtPulso = new javax.swing.JTextField();
        lblSat = new javax.swing.JLabel();
        txtSat = new javax.swing.JTextField();
        lblPresion = new javax.swing.JLabel();
        txtPresion = new javax.swing.JTextField();
        lblRegistro = new javax.swing.JLabel();
        txtRegistro = new javax.swing.JTextField();
        btnCerrar = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Consulta de Paciente");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 102, 204));
        jLabel7.setText("CONSULTA POR N° DOCUMENTO");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Busque por número de documento y seleccione un paciente de la tabla para ver sus datos y signos vitales registrados.");

        lblDoc.setForeground(new java.awt.Color(22, 30, 64));
        lblDoc.setText("N° Documento :");

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(51, 51, 51));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        tblConsulta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblConsulta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Tipo Doc.", "N° Documento", "Paciente", "F. Nacimiento", "Género", "Teléfono"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblConsulta.setRowHeight(30);
        tblConsulta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblConsultaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblConsulta);

        lblSeccionDatos.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSeccionDatos.setForeground(new java.awt.Color(0, 102, 204));
        lblSeccionDatos.setText("DATOS DEL PACIENTE");

        jPanelDatos.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDatos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(220, 224, 230)));

        lblId.setForeground(new java.awt.Color(22, 30, 64));
        lblId.setText("ID Paciente :");

        lblNombres.setForeground(new java.awt.Color(22, 30, 64));
        lblNombres.setText("Nombres :");

        lblApePaterno.setForeground(new java.awt.Color(22, 30, 64));
        lblApePaterno.setText("Apellido Paterno :");

        lblApeMaterno.setForeground(new java.awt.Color(22, 30, 64));
        lblApeMaterno.setText("Apellido Materno :");

        lblFechaNac.setForeground(new java.awt.Color(22, 30, 64));
        lblFechaNac.setText("Fecha de Nacimiento :");

        lblGenero.setForeground(new java.awt.Color(22, 30, 64));
        lblGenero.setText("Género :");

        lblTipoDoc.setForeground(new java.awt.Color(22, 30, 64));
        lblTipoDoc.setText("Tipo Documento :");

        lblNumDoc.setForeground(new java.awt.Color(22, 30, 64));
        lblNumDoc.setText("N° Documento :");

        lblTelefono.setForeground(new java.awt.Color(22, 30, 64));
        lblTelefono.setText("Teléfono :");

        javax.swing.GroupLayout jPanelDatosLayout = new javax.swing.GroupLayout(jPanelDatos);
        jPanelDatos.setLayout(jPanelDatosLayout);
        jPanelDatosLayout.setHorizontalGroup(
            jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDatosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGenero)
                    .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombres)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTipoDoc)
                    .addComponent(txtTipoDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblApePaterno)
                    .addComponent(txtApePaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNumDoc)
                    .addComponent(txtNumDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblApeMaterno)
                    .addComponent(txtApeMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaNac)
                    .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanelDatosLayout.setVerticalGroup(
            jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDatosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(lblNombres)
                    .addComponent(lblApePaterno)
                    .addComponent(lblApeMaterno)
                    .addComponent(lblFechaNac))
                .addGap(6, 6, 6)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApePaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApeMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblGenero)
                    .addComponent(lblTipoDoc)
                    .addComponent(lblNumDoc)
                    .addComponent(lblTelefono))
                .addGap(6, 6, 6)
                .addGroup(jPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTipoDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNumDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        lblSeccionSignos.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSeccionSignos.setForeground(new java.awt.Color(7, 132, 76));
        lblSeccionSignos.setText("ÚLTIMOS SIGNOS VITALES REGISTRADOS");

        jPanelSignos.setBackground(new java.awt.Color(255, 255, 255));
        jPanelSignos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(215, 226, 246)));

        lblFecha.setForeground(new java.awt.Color(22, 30, 64));
        lblFecha.setText("Fecha :");

        lblPeso.setForeground(new java.awt.Color(22, 30, 64));
        lblPeso.setText("Peso (kg) :");

        lblTalla.setForeground(new java.awt.Color(22, 30, 64));
        lblTalla.setText("Talla (cm) :");

        lblTemp.setForeground(new java.awt.Color(22, 30, 64));
        lblTemp.setText("Temperatura (°C) :");

        lblPulso.setForeground(new java.awt.Color(22, 30, 64));
        lblPulso.setText("Pulso (ppm) :");

        lblSat.setForeground(new java.awt.Color(22, 30, 64));
        lblSat.setText("Saturación O2 (%) :");

        lblPresion.setForeground(new java.awt.Color(22, 30, 64));
        lblPresion.setText("Presión Arterial :");

        lblRegistro.setForeground(new java.awt.Color(22, 30, 64));
        lblRegistro.setText("N° Registro :");

        javax.swing.GroupLayout jPanelSignosLayout = new javax.swing.GroupLayout(jPanelSignos);
        jPanelSignos.setLayout(jPanelSignosLayout);
        jPanelSignosLayout.setHorizontalGroup(
            jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSignosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPulso)
                    .addComponent(txtPulso, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPeso)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSat)
                    .addComponent(txtSat, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTalla)
                    .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPresion)
                    .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTemp)
                    .addComponent(txtTemp, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistro)
                    .addComponent(txtRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanelSignosLayout.setVerticalGroup(
            jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSignosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(lblPeso)
                    .addComponent(lblTalla)
                    .addComponent(lblTemp))
                .addGap(6, 6, 6)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTemp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPulso)
                    .addComponent(lblSat)
                    .addComponent(lblPresion)
                    .addComponent(lblRegistro))
                .addGap(6, 6, 6)
                .addGroup(jPanelSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPulso, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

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
                    .addComponent(lblSeccionDatos)
                    .addComponent(jPanelDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSeccionSignos)
                    .addComponent(jPanelSignos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblDoc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar))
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
                    .addComponent(lblDoc)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblSeccionDatos)
                .addGap(6, 6, 6)
                .addComponent(jPanelDatos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblSeccionSignos)
                .addGap(6, 6, 6)
                .addComponent(jPanelSignos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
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

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // Recarga la tabla mostrando solo los pacientes cuyo documento coincide.
        cargarTabla(txtBuscar.getText());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void tblConsultaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblConsultaMouseClicked
        int fila = tblConsulta.getSelectedRow();
        if (fila != -1) {
            int idSeleccionado = Integer.parseInt(tblConsulta.getValueAt(fila, 0).toString());
            Paciente p = gestor.buscarPorId(idSeleccionado);
            if (p != null) {
                mostrarPaciente(p);
            }
        }
    }//GEN-LAST:event_tblConsultaMouseClicked

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        // Cierra el formulario de consulta
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelDatos;
    private javax.swing.JPanel jPanelSignos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApeMaterno;
    private javax.swing.JLabel lblApePaterno;
    private javax.swing.JLabel lblDoc;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblFechaNac;
    private javax.swing.JLabel lblGenero;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblNumDoc;
    private javax.swing.JLabel lblPeso;
    private javax.swing.JLabel lblPresion;
    private javax.swing.JLabel lblPulso;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JLabel lblSat;
    private javax.swing.JLabel lblSeccionDatos;
    private javax.swing.JLabel lblSeccionSignos;
    private javax.swing.JLabel lblTalla;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTemp;
    private javax.swing.JLabel lblTipoDoc;
    private javax.swing.JTable tblConsulta;
    private javax.swing.JTextField txtApeMaterno;
    private javax.swing.JTextField txtApePaterno;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtNumDoc;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtPresion;
    private javax.swing.JTextField txtPulso;
    private javax.swing.JTextField txtRegistro;
    private javax.swing.JTextField txtSat;
    private javax.swing.JTextField txtTalla;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtTemp;
    private javax.swing.JTextField txtTipoDoc;
    // End of variables declaration//GEN-END:variables
}
