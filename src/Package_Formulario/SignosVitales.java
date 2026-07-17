/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Package_Formulario;

import Package_Clases.GestorColas;
import Package_Clases.Paciente;
import Package_Clases.TomaSignosVitales;
import Package_Clases.DatosPacienteCSV;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JLabel;

public class SignosVitales extends javax.swing.JInternalFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SignosVitales.class.getName());
    DatosPacienteCSV gestorDB = new DatosPacienteCSV();
    java.util.Queue<Paciente> colaEspera = GestorColas.getInstancia().getColaTriaje();
    private Paciente pacienteEnAtencion = null;

    private void cargarTabla() {
        // 1. Obtenemos el modelo de tu jTable1
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) jTable1.getModel();

        // 2. Limpiamos la tabla por si ya tenía datos antiguos (evita duplicados)
        modelo.setRowCount(0);

        // 3. Obtenemos la cola actual desde el Gestor
        java.util.Queue<Package_Clases.Paciente> colaEsperaLocal = Package_Clases.GestorColas.getInstancia().getColaTriaje();

        // --- NUEVO: CONTADOR PARA LA COLUMNA "#" ---
        int numeroOrden = 1; 

        // 4. Recorremos la cola paciente por paciente
        for (Package_Clases.Paciente p : colaEsperaLocal) {
            
    
            
            // 5. Agregamos la fila con los 4 datos exactos para tus 4 columnas
            modelo.addRow(new Object[]{
                numeroOrden,                                   // Columna 0: El "#" (1, 2, 3...)
                p.getNombre(),  // Columna 1: Nombre 
                p.getNumeroDocumento(),
                p.calcularEdad()
            });
            
            // Aumentamos el contador para el siguiente paciente
            numeroOrden++;
        }
    }

    // Permite que otros formularios (como Admisiones) refresquen la tabla de la cola de espera
    public void actualizarColaEspera() {
        cargarTabla();
    }

   private void personalizarTabla() {

        // ==========================================
        // 1. TABLA (Cuerpo)
        // ==========================================
        // Centralizamos todos los estilos visuales en FlatLaf
        jTable1.putClientProperty("FlatLaf.style",
                "rowHeight:48;"
                + "showVerticalLines:true;"
                + "showHorizontalLines:true;"
                + "intercellSpacing:1,0;"
                + "gridColor:#E5E7EB;"
                + "selectionBackground:#E8F1FF;"
                + "selectionForeground:#1F2937;"
                + "selectionInactiveBackground:#E8F1FF;"
                + "selectionInactiveForeground:#1F2937;"
                + "font:14 'Segoe UI';");

        // Configuraciones lógicas (Comportamiento de Java)
        jTable1.setFillsViewportHeight(true);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // jTable1.setRowHeight(48); // ELIMINADO: Ya está definido en FlatLaf
        // jTable1.setBackground y setOpaque // ELIMINADO: FlatLaf ya lo gestiona por defecto

        // ==========================================
        // 2. ENCABEZADO (Header)
        // ==========================================
        jTable1.getTableHeader().putClientProperty("FlatLaf.style",
                "height:45;"
                + "background:#F8F9FA;"
                + "foreground:#000000;"
                + "font:bold 14 'Segoe UI';"
                + "separatorColor:#E3E6EB;"
                + "bottomSeparatorColor:#E3E6EB;");

        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.getTableHeader().setResizingAllowed(false);

        // ==========================================
        // 3. PANEL CONTENEDOR (Bordes redondeados)
        // ==========================================
        subPanelTable.putClientProperty("FlatLaf.style",
                "arc:20;"
                + "background:#FFFFFF;"
                + "border:1,1,1,1,#D9E2F2");

        // ==========================================
        // 4. SCROLLPANE (Limpieza de bordes)
        // ==========================================
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        // ELIMINADO: setBackground(Color.WHITE). Si le dices que sea Opaque(false) [transparente], 
        // asignarle un color de fondo es redundante porque Java lo ignora.

        // ==========================================
        // 5. ANCHO DE COLUMNAS Y ALINEACIÓN
        // ==========================================
        if (jTable1.getColumnCount() == 4) {

            // Ajuste de anchos
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(45);
            jTable1.getColumnModel().getColumn(1).setPreferredWidth(110);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(120);
            jTable1.getColumnModel().getColumn(3).setPreferredWidth(130);

            // Alineación al centro (Instanciado una sola vez para optimizar memoria)
            DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
            centro.setHorizontalAlignment(JLabel.CENTER);

            jTable1.getColumnModel().getColumn(0).setCellRenderer(centro); // Columna #
            jTable1.getColumnModel().getColumn(1).setCellRenderer(centro); // Columna Nombre
            jTable1.getColumnModel().getColumn(2).setCellRenderer(centro); // Columna DNI
            jTable1.getColumnModel().getColumn(3).setCellRenderer(centro); // Columna DNI
        }
    }

    private void limpiarFormularioTriaje() {
        // 1. Limpiamos los datos personales del paciente
        txtIDPaciente.setText("");
        txtNombres.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtTipoDocumento.setText("");
        txtNumDocumento.setText("");

        // 2. Limpiamos las cajas de los signos vitales
        txtPeso.setText("");
        txtTalla.setText("");
        txtTemperatura.setText("");
        txtPulso.setText("");
        txtSaturacion.setText("");
        txtPresionArterial.setText("");
    }

    public SignosVitales() {
        initComponents();
        cargarTabla();
        personalizarTabla();
        subjPanelMonitor.setOpaque(false);
        subJPanelDatos.setOpaque(false);
        subjPanelRegistroSigno.setOpaque(false);
        jPanelLogo.putClientProperty("FlatLaf.style", "arc: 20; border: 1,1,1,1, #E2E6EE");

        jPanelDatosPaciente.putClientProperty("FlatLaf.style", "arc: 20; border: 1,1,1,1, #d1d1d1");
        jPanelRegistroSignos.putClientProperty("FlatLaf.style", "arc: 20; border: 1,1,1,1, #D7E2F6");
        jPanelMonitoreo.putClientProperty("FlatLaf.style", "arc: 20; border: 1,1,1,1, #d1d1d1");

        subJPanelDatos.putClientProperty("FlatLaf.style", "arc: 20");
        subjPanelMonitor.putClientProperty("FlatLaf.style", "arc: 20");
        subjPanelRegistroSigno.putClientProperty("FlatLaf.style", "arc: 20");

        // Envolvemos el contenido en un JScrollPane para que, en pantallas
        // más pequeñas que el formulario, aparezca una barra de desplazamiento
        // y los botones inferiores sigan siendo accesibles.
        javax.swing.JScrollPane scrollContenido = new javax.swing.JScrollPane(jPanel1);
        scrollContenido.setBorder(null);
        scrollContenido.getVerticalScrollBar().setUnitIncrement(16);
        setContentPane(scrollContenido);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBox1 = new javax.swing.JCheckBox();
        jPanel1 = new javax.swing.JPanel();
        jPanelDatosPaciente = new javax.swing.JPanel();
        subJPanelDatos = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        txtTipoDocumento = new javax.swing.JTextField();
        txtNumDocumento = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtIDPaciente = new javax.swing.JTextField();
        btnSiguientePaciente = new javax.swing.JButton();
        btnTransferirConsultorio = new javax.swing.JButton();
        jPanelLogo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanelMonitoreo = new javax.swing.JPanel();
        subjPanelMonitor = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        subPanelRefresh = new javax.swing.JPanel();
        btnRefrescar = new javax.swing.JButton();
        subPanelTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanelRegistroSignos = new javax.swing.JPanel();
        subjPanelRegistroSigno = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        txtPulso = new javax.swing.JTextField();
        txtPresionArterial = new javax.swing.JTextField();
        txtTalla = new javax.swing.JTextField();
        txtTemperatura = new javax.swing.JTextField();
        txtSaturacion = new javax.swing.JTextField();
        btnRegistrarSignos = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        jCheckBox1.setText("jCheckBox1");

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setIconifiable(true);
        setMaximizable(true);
        setPreferredSize(new java.awt.Dimension(883, 868));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanelDatosPaciente.setBackground(new java.awt.Color(252, 252, 253));
        jPanelDatosPaciente.setEnabled(false);

        subJPanelDatos.setBackground(new java.awt.Color(236, 243, 252));
        subJPanelDatos.setPreferredSize(new java.awt.Dimension(215, 47));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(7, 83, 206));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/usuario_azul.png"))); // NOI18N
        jLabel2.setText("DATOS DEL PACIENTE");

        javax.swing.GroupLayout subJPanelDatosLayout = new javax.swing.GroupLayout(subJPanelDatos);
        subJPanelDatos.setLayout(subJPanelDatosLayout);
        subJPanelDatosLayout.setHorizontalGroup(
            subJPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, subJPanelDatosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        subJPanelDatosLayout.setVerticalGroup(
            subJPanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Nombres:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Apelllido:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Edad:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Tipo de Documento:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("N° Documento:");

        txtNombres.setEditable(false);
        txtNombres.setBackground(new java.awt.Color(255, 255, 255));

        txtApellido.setEditable(false);
        txtApellido.setBackground(new java.awt.Color(255, 255, 255));

        txtEdad.setEditable(false);
        txtEdad.setBackground(new java.awt.Color(255, 255, 255));

        txtTipoDocumento.setEditable(false);
        txtTipoDocumento.setBackground(new java.awt.Color(255, 255, 255));

        txtNumDocumento.setEditable(false);
        txtNumDocumento.setBackground(new java.awt.Color(255, 255, 255));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setText("ID Paciente:");

        txtIDPaciente.setEditable(false);
        txtIDPaciente.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanelDatosPacienteLayout = new javax.swing.GroupLayout(jPanelDatosPaciente);
        jPanelDatosPaciente.setLayout(jPanelDatosPacienteLayout);
        jPanelDatosPacienteLayout.setHorizontalGroup(
            jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(subJPanelDatos, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
            .addGroup(jPanelDatosPacienteLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanelDatosPacienteLayout.createSequentialGroup()
                        .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(75, 75, 75)
                        .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtEdad, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtApellido, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNombres, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtIDPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)))
                    .addGroup(jPanelDatosPacienteLayout.createSequentialGroup()
                        .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(18, 18, 18)
                        .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTipoDocumento)
                            .addComponent(txtNumDocumento))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelDatosPacienteLayout.setVerticalGroup(
            jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDatosPacienteLayout.createSequentialGroup()
                .addComponent(subJPanelDatos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtIDPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelDatosPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtNumDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 18, Short.MAX_VALUE))
        );

        btnSiguientePaciente.setBackground(new java.awt.Color(0, 102, 204));
        btnSiguientePaciente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSiguientePaciente.setForeground(new java.awt.Color(255, 255, 255));
        btnSiguientePaciente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha_derecha_blanco_32.png"))); // NOI18N
        btnSiguientePaciente.setText("LLAMAR SIGUIENTE PACIENTE");
        btnSiguientePaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiguientePacienteActionPerformed(evt);
            }
        });

        btnTransferirConsultorio.setBackground(new java.awt.Color(7, 132, 76));
        btnTransferirConsultorio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTransferirConsultorio.setForeground(new java.awt.Color(255, 255, 255));
        btnTransferirConsultorio.setText("TRANSFERIR PACIENTE A CONSULTORIO");
        btnTransferirConsultorio.setEnabled(false);
        btnTransferirConsultorio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransferirConsultorioActionPerformed(evt);
            }
        });

        jPanelLogo.setBackground(new java.awt.Color(244, 246, 249));
        jPanelLogo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 230, 238)));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("ENFERMERÍA");

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/estetoscopio.png"))); // NOI18N

        javax.swing.GroupLayout jPanelLogoLayout = new javax.swing.GroupLayout(jPanelLogo);
        jPanelLogo.setLayout(jPanelLogoLayout);
        jPanelLogoLayout.setHorizontalGroup(
            jPanelLogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelLogoLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelLogoLayout.setVerticalGroup(
            jPanelLogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelLogoLayout.createSequentialGroup()
                .addGroup(jPanelLogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 67, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanelMonitoreo.setBackground(new java.awt.Color(252, 252, 253));

        subjPanelMonitor.setBackground(new java.awt.Color(11, 97, 208));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/groups_blanco.png"))); // NOI18N
        jLabel8.setText("COLA DE ESPERA PACIENTE");

        javax.swing.GroupLayout subjPanelMonitorLayout = new javax.swing.GroupLayout(subjPanelMonitor);
        subjPanelMonitor.setLayout(subjPanelMonitorLayout);
        subjPanelMonitorLayout.setHorizontalGroup(
            subjPanelMonitorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, subjPanelMonitorLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(19, 19, 19))
        );
        subjPanelMonitorLayout.setVerticalGroup(
            subjPanelMonitorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subjPanelMonitorLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel8)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        subPanelRefresh.setBackground(new java.awt.Color(252, 252, 253));

        btnRefrescar.setBackground(new java.awt.Color(233, 241, 252));
        btnRefrescar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/refresh_blue.png"))); // NOI18N
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout subPanelRefreshLayout = new javax.swing.GroupLayout(subPanelRefresh);
        subPanelRefresh.setLayout(subPanelRefreshLayout);
        subPanelRefreshLayout.setHorizontalGroup(
            subPanelRefreshLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, subPanelRefreshLayout.createSequentialGroup()
                .addGap(0, 293, Short.MAX_VALUE)
                .addComponent(btnRefrescar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        subPanelRefreshLayout.setVerticalGroup(
            subPanelRefreshLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefrescar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        subPanelTable.setBackground(new java.awt.Color(252, 252, 253));

        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "#", "Nombre", "N° Documento", "Edad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout subPanelTableLayout = new javax.swing.GroupLayout(subPanelTable);
        subPanelTable.setLayout(subPanelTableLayout);
        subPanelTableLayout.setHorizontalGroup(
            subPanelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, subPanelTableLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        subPanelTableLayout.setVerticalGroup(
            subPanelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subPanelTableLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 413, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanelMonitoreoLayout = new javax.swing.GroupLayout(jPanelMonitoreo);
        jPanelMonitoreo.setLayout(jPanelMonitoreoLayout);
        jPanelMonitoreoLayout.setHorizontalGroup(
            jPanelMonitoreoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(subjPanelMonitor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMonitoreoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(subPanelTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMonitoreoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(subPanelRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        jPanelMonitoreoLayout.setVerticalGroup(
            jPanelMonitoreoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMonitoreoLayout.createSequentialGroup()
                .addComponent(subjPanelMonitor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(subPanelTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(subPanelRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jPanelRegistroSignos.setBackground(new java.awt.Color(252, 252, 253));

        subjPanelRegistroSigno.setBackground(new java.awt.Color(224, 241, 233));
        subjPanelRegistroSigno.setPreferredSize(new java.awt.Dimension(299, 47));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(34, 107, 68));
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/heart_verde.png"))); // NOI18N
        jLabel9.setText("REGISTRO DE SIGNOS VITALES");

        javax.swing.GroupLayout subjPanelRegistroSignoLayout = new javax.swing.GroupLayout(subjPanelRegistroSigno);
        subjPanelRegistroSigno.setLayout(subjPanelRegistroSignoLayout);
        subjPanelRegistroSignoLayout.setHorizontalGroup(
            subjPanelRegistroSignoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, subjPanelRegistroSignoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        subjPanelRegistroSignoLayout.setVerticalGroup(
            subjPanelRegistroSignoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
        );

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("Peso (kg):");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("Pulso(ppm):");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("Presion Arterial:");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("Talla (cm):");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("Temperatura (°C):");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("Saturacion O2 (%):");

        btnRegistrarSignos.setBackground(new java.awt.Color(7, 132, 76));
        btnRegistrarSignos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegistrarSignos.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrarSignos.setText("REGISTRAR SIGNOS");
        btnRegistrarSignos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarSignosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelRegistroSignosLayout = new javax.swing.GroupLayout(jPanelRegistroSignos);
        jPanelRegistroSignos.setLayout(jPanelRegistroSignosLayout);
        jPanelRegistroSignosLayout.setHorizontalGroup(
            jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(subjPanelRegistroSigno, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
            .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel10))
                        .addGap(18, 18, 18)
                        .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPeso)
                            .addComponent(txtPulso)
                            .addComponent(txtPresionArterial))
                        .addGap(33, 33, 33)
                        .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel14)
                                    .addComponent(jLabel13))
                                .addGap(18, 18, Short.MAX_VALUE)
                                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTemperatura)
                                    .addComponent(txtTalla)))
                            .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtSaturacion, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnRegistrarSignos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelRegistroSignosLayout.setVerticalGroup(
            jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRegistroSignosLayout.createSequentialGroup()
                .addComponent(subjPanelRegistroSigno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel13)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel14)
                    .addComponent(txtPulso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTemperatura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanelRegistroSignosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel15)
                    .addComponent(txtPresionArterial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSaturacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegistrarSignos, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(51, 51, 51));
        btnCerrar.setText("Cerrar");
        btnCerrar.setPreferredSize(new java.awt.Dimension(180, 40));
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
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanelDatosPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelRegistroSignos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSiguientePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTransferirConsultorio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(10, 10, 10)
                        .addComponent(jPanelMonitoreo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(29, 29, 29))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanelLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanelDatosPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelRegistroSignos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSiguientePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTransferirConsultorio, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanelMonitoreo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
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

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        // Cierra el formulario de triaje
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int fila = jTable1.getSelectedRow();

        if (fila != -1) {
            java.util.List<Paciente> listaPacientes = new java.util.ArrayList<>(colaEspera);
            // 4. Obtenemos el paciente de la fila seleccionada
            Paciente p = listaPacientes.get(fila);

            // 5. Llenamos los campos de texto
            txtIDPaciente.setText(String.valueOf(p.getIdPaciente()));
            txtNombres.setText(p.getNombre());
            txtApellido.setText(p.getApellidoPaterno()); // Ajusta según tus métodos en Paciente
            txtEdad.setText(String.valueOf(p.calcularEdad())); // Si tienes un método getEdad()
            txtTipoDocumento.setText(p.getTipoDocumento());
            txtNumDocumento.setText(p.getNumeroDocumento());
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void btnRegistrarSignosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarSignosActionPerformed
        if (pacienteEnAtencion == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Debe hacer clic en 'LLAMAR SIGUIENTE PACIENTE' antes de registrar signos.",
                    "Atención", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int idRegistro = (int) (System.currentTimeMillis() % 100000);
            String fechaActual = new java.text.SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());

            TomaSignosVitales nuevaConsulta = new TomaSignosVitales(
                    idRegistro,
                    pacienteEnAtencion.getIdPaciente(),
                    fechaActual,
                    Double.parseDouble(txtPeso.getText().trim()),
                    Double.parseDouble(txtTalla.getText().trim()),
                    Double.parseDouble(txtTemperatura.getText().trim()),
                    Integer.parseInt(txtPulso.getText().trim()),
                    Integer.parseInt(txtSaturacion.getText().trim()),
                    txtPresionArterial.getText().trim()
            );

            // Guardamos la historia clínica en el disco duro
            gestorDB.guardarHistoriaClinica(nuevaConsulta);

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Signos vitales guardados correctamente.\nAhora puede transferir al paciente a Consultorio.",
                    "Registro Exitoso", javax.swing.JOptionPane.INFORMATION_MESSAGE);

            // Habilitamos el botón para transferir al paciente a consultorio
            btnTransferirConsultorio.setEnabled(true);

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error de escritura: Asegúrese de ingresar solo NÚMEROS enteros o decimales en Peso, Talla, Temperatura, Pulso y Saturación.",
                    "Error de Formato", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarSignosActionPerformed

    private void btnTransferirConsultorioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransferirConsultorioActionPerformed
        if (pacienteEnAtencion == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No hay un paciente en atención para transferir.",
                    "Atención", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Cola FIFO: el primero en entrar es el primero en salir de la cola de espera
        GestorColas.getInstancia().getColaTriaje().poll();

        // Pasa a la cola interna de consultorio (aún no existe formulario, solo se informa)
        GestorColas.getInstancia().encolarConsultorio(pacienteEnAtencion);

        javax.swing.JOptionPane.showMessageDialog(this,
                "¡El paciente " + pacienteEnAtencion.getNombre() + " fue transferido a Consultorio con éxito!",
                "Transferencia Exitosa", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        // Reiniciamos la atención, refrescamos la cola de espera y bloqueamos el botón
        pacienteEnAtencion = null;
        limpiarFormularioTriaje();
        cargarTabla();
        btnTransferirConsultorio.setEnabled(false);
    }//GEN-LAST:event_btnTransferirConsultorioActionPerformed

    private void btnSiguientePacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguientePacienteActionPerformed
        if (colaEspera.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "No hay pacientes en espera para Triaje.");
            return;
        }

        // Saca al primero de la lista de forma oficial
        pacienteEnAtencion = colaEspera.peek();

        // Llenamos sus datos
        txtIDPaciente.setText(String.valueOf(pacienteEnAtencion.getIdPaciente()));
        txtNombres.setText(pacienteEnAtencion.getNombre());
        txtApellido.setText(pacienteEnAtencion.getApellidoPaterno());
        txtEdad.setText(String.valueOf(pacienteEnAtencion.calcularEdad()));
        txtTipoDocumento.setText(pacienteEnAtencion.getTipoDocumento());
        txtNumDocumento.setText(pacienteEnAtencion.getNumeroDocumento());

        // ¡AHORA SÍ DESBLOQUEAMOS LOS SIGNOS VITALES!
        txtPeso.setEditable(true);
        txtTalla.setEditable(true);
        txtTemperatura.setEditable(true);
        txtPulso.setEditable(true);
        txtSaturacion.setEditable(true);
        txtPresionArterial.setEditable(true);

        txtPeso.requestFocus(); // Ponemos el cursor en el peso

        cargarTabla(); // Refrescamos la tabla para que este
    }//GEN-LAST:event_btnSiguientePacienteActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new SignosVitales().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnRegistrarSignos;
    private javax.swing.JButton btnSiguientePaciente;
    private javax.swing.JButton btnTransferirConsultorio;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelDatosPaciente;
    private javax.swing.JPanel jPanelLogo;
    private javax.swing.JPanel jPanelMonitoreo;
    private javax.swing.JPanel jPanelRegistroSignos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel subJPanelDatos;
    private javax.swing.JPanel subPanelRefresh;
    private javax.swing.JPanel subPanelTable;
    private javax.swing.JPanel subjPanelMonitor;
    private javax.swing.JPanel subjPanelRegistroSigno;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtIDPaciente;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtNumDocumento;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtPresionArterial;
    private javax.swing.JTextField txtPulso;
    private javax.swing.JTextField txtSaturacion;
    private javax.swing.JTextField txtTalla;
    private javax.swing.JTextField txtTemperatura;
    private javax.swing.JTextField txtTipoDocumento;
    // End of variables declaration//GEN-END:variables
}
