/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ConsolaVideojuegos;
import modelo.EquipoReparacion;
import modelo.Estado;
import modelo.Laptop;
import modelo.Smartphone;
import modelo.Urgencia;
import servicio.GestorTaller;
/**
 *
 * @author JAMI
 */
public class FrmTechRepair extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmTechRepair.class.getName());
    private DefaultTableModel model;
    private GestorTaller gestor = new GestorTaller();
    
    /**
     * Creates new form FrmTechRepair
     */
    public FrmTechRepair() {
        initComponents();
         setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        buttonGroup1.add(rbNormal);
        buttonGroup1.add(rbPrioritario);
        buttonGroup1.add(rbGarantia);
        rbNormal.setSelected(true);
        initTabla();
        actualizarControlesPorTipo();
        refrescarTabla();
        setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        buttonGroup5 = new javax.swing.ButtonGroup();
        buttonGroup6 = new javax.swing.ButtonGroup();
        buttonGroup7 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        txtFalla = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbTipoEquipo = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        spnHoras = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();
        rbNormal = new javax.swing.JRadioButton();
        rbPrioritario = new javax.swing.JRadioButton();
        rbGarantia = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        chkRespaldo = new javax.swing.JCheckBox();
        chkLimpieza = new javax.swing.JCheckBox();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        cmbSO = new javax.swing.JComboBox<>();
        chkCambioPantalla = new javax.swing.JCheckBox();
        jLabel8 = new javax.swing.JLabel();
        chkGamer = new javax.swing.JCheckBox();
        chkRepuestoImportado = new javax.swing.JCheckBox();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        spnControles = new javax.swing.JSpinner();
        btnRegistrar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        cmbFiltroEstado = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOrdenes = new javax.swing.JTable();
        btnAvanzar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        lblRecaudacion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Registro de equipo"));

        jLabel1.setText("Cliente:");

        jLabel2.setText("Falla reportada:");

        txtCliente.addActionListener(this::txtClienteActionPerformed);

        jLabel3.setText("Tipo de equipo:");

        cmbTipoEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Smartphone", "Laptop", "Consola de Videojuegos" }));
        cmbTipoEquipo.addActionListener(this::cmbTipoEquipoActionPerformed);

        jLabel4.setText("Horas de mano de obra:");

        spnHoras.setModel(new javax.swing.SpinnerNumberModel(1, 1, 40, 1));

        jLabel5.setText("Urgencia:");

        rbNormal.setSelected(true);
        rbNormal.setText("Normal");

        rbPrioritario.setText("Prioritario");
        rbPrioritario.addActionListener(this::rbPrioritarioActionPerformed);

        rbGarantia.setText("Garantia");

        jLabel6.setText("Servicios:");

        chkRespaldo.setText("Respaldo de datos");

        chkLimpieza.setText("Limpieza interna");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1)
                                .addComponent(jLabel5))
                            .addGap(51, 51, 51))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(18, 18, 18)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(52, 52, 52)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 90, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(spnHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtFalla, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(rbNormal)
                                        .addGap(18, 18, 18)
                                        .addComponent(rbPrioritario))
                                    .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(rbGarantia))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(chkRespaldo)
                                .addGap(18, 18, 18)
                                .addComponent(chkLimpieza)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtFalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(spnHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbNormal)
                            .addComponent(rbPrioritario)
                            .addComponent(rbGarantia)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)))
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(chkLimpieza)
                    .addComponent(chkRespaldo))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos propios del tipo de equipo"));

        jLabel7.setText("Smartphone:");

        cmbSO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Android", "iOS" }));

        chkCambioPantalla.setText("Cambio de pantalla");
        chkCambioPantalla.addActionListener(this::chkCambioPantallaActionPerformed);

        jLabel8.setText("Laptop:");

        chkGamer.setText("Es Laptop Gamer");

        chkRepuestoImportado.setText("Repuesto importado");

        jLabel9.setText("Consola:");

        jLabel10.setText("Controles revisados:");

        spnControles.setModel(new javax.swing.SpinnerNumberModel(0, 0, 4, 1));

        btnRegistrar.setText("Registrar Orden");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addGap(28, 28, 28)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(cmbSO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(chkCambioPantalla))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(chkGamer)
                                    .addComponent(jLabel10))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(spnControles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(chkRepuestoImportado)))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(299, 299, 299)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cmbSO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkCambioPantalla))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chkGamer)
                    .addComponent(chkRepuestoImportado)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel10)
                        .addComponent(spnControles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Ordenes"));

        jLabel11.setText("Filtrar por estado:");

        cmbFiltroEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS", "RECIBIDO", "EN_DIAGNOSTICO", "LISTO_ENTREGA" }));
        cmbFiltroEstado.addActionListener(this::cmbFiltroEstadoActionPerformed);

        tblOrdenes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblOrdenes);

        btnAvanzar.setText("Avanzar Estado");
        btnAvanzar.addActionListener(this::btnAvanzarActionPerformed);

        jLabel12.setText("Recaudación proyectada total:");

        lblRecaudacion.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblRecaudacion.setText("L 0.00");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 593, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addGap(35, 35, 35)
                                        .addComponent(lblRecaudacion))
                                    .addComponent(btnAvanzar))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnAvanzar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(lblRecaudacion))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtClienteActionPerformed

    private void rbPrioritarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPrioritarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbPrioritarioActionPerformed

    private void chkCambioPantallaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkCambioPantallaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkCambioPantallaActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
         try {
            
            String cliente = txtCliente.getText();
            String falla = txtFalla.getText();
            int horas = (int) spnHoras.getValue();
            boolean respaldo = chkRespaldo.isSelected();
            boolean limpieza = chkLimpieza.isSelected();
             Urgencia urgencia = getUrgenciaSeleccionada();
            EquipoReparacion equipo;
            switch (cmbTipoEquipo.getSelectedIndex()) {
                case 0:
                    equipo = new Smartphone(cliente, falla, urgencia, horas, 
            respaldo, limpieza,
                            cmbSO.getSelectedItem().toString(), 
            chkCambioPantalla.isSelected());
                    break;
                case 1:
                    equipo = new Laptop(cliente, falla, urgencia, horas, 
            respaldo, limpieza,
                            chkGamer.isSelected(), 
            chkRepuestoImportado.isSelected());
                    break;
                default:
                    equipo = new ConsolaVideojuegos(cliente, falla, urgencia, 
            horas, respaldo, limpieza,
                            (int) spnControles.getValue());
            }
           
            gestor.registrar(equipo);
            refrescarTabla();
            limpiarFormulario();
        } catch (IllegalArgumentException ex) {
           
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos invalidos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
          int fila = tblOrdenes.getSelectedRow(); 
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una orden");
            return;
        }
             String codigo = model.getValueAt(fila, 0).toString();
        try {
            gestor.avanzarEstado(codigo);
            refrescarTabla();
        } catch (IllegalStateException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "No se pudo avanzar", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnAvanzarActionPerformed
        
    private void cmbTipoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoEquipoActionPerformed
        actualizarControlesPorTipo();
    }//GEN-LAST:event_cmbTipoEquipoActionPerformed

    private void cmbFiltroEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroEstadoActionPerformed
        refrescarTabla();
    }//GEN-LAST:event_cmbFiltroEstadoActionPerformed

     void initTabla() {
        
        String[] columnas = {"Orden", "Cliente", "Tipo", "Especificación", "Urgencia", "Estado", "Presupuesto"};
        this.model = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
     
        this.tblOrdenes.setModel(model);
    }
    void refrescarTabla() {
         model.setRowCount(0);
        ArrayList<EquipoReparacion> lista = 
        gestor.filtrarPorEstado(getFiltroSeleccionado());
        for (EquipoReparacion e : lista) {
            Object[] fila = {
                e.getCodigoOrden(),
                e.getNombreCliente(),
                tipoParaTabla(e),
                e.getEspecificacionTecnica(),
                e.getUrgencia(),
                e.getEstado(),
                String.format("L %,.2f", e.calcularPresupuesto())
            };
            model.addRow(fila);
        }
         lblRecaudacion.setText(String.format("L %,.2f", gestor.getRecaudacionTotal()));
    }
    String tipoParaTabla(EquipoReparacion e) {
        if (e instanceof Smartphone) {
            return "Smartphone";
        }
        if (e instanceof Laptop) {
            return "Laptop";
        }
        return "Consola";
    }
    Estado getFiltroSeleccionado() {
        String seleccion = cmbFiltroEstado.getSelectedItem().toString();
        if (seleccion.equals("TODOS")) {
            return null;
        }
        return Estado.valueOf(seleccion);
    }
    Urgencia getUrgenciaSeleccionada() {
        if (rbPrioritario.isSelected()) {
            return Urgencia.PRIORITARIO;
            }
        if (rbGarantia.isSelected()) {
            return Urgencia.GARANTIA;
        }
        return Urgencia.NORMAL;
    }
    void actualizarControlesPorTipo() {
        int tipo = cmbTipoEquipo.getSelectedIndex(); 
        cmbSO.setEnabled(tipo == 0);
        chkCambioPantalla.setEnabled(tipo == 0);
        chkGamer.setEnabled(tipo == 1);
        chkRepuestoImportado.setEnabled(tipo == 1);
        spnControles.setEnabled(tipo == 2);
        
        if (tipo != 0) {
            cmbSO.setSelectedIndex(0);
            chkCambioPantalla.setSelected(false);
        }
        if (tipo != 1) {
            chkGamer.setSelected(false);
            chkRepuestoImportado.setSelected(false);
        }
        if (tipo != 2) {
            spnControles.setValue(0);
        }
    }
    void limpiarFormulario() {
        txtCliente.setText("");
        txtFalla.setText("");
        spnHoras.setValue(1);
        rbNormal.setSelected(true);
        chkRespaldo.setSelected(false);
        chkLimpieza.setSelected(false);
        cmbTipoEquipo.setSelectedIndex(0);
        actualizarControlesPorTipo();
        txtCliente.grabFocus();
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new FrmTechRepair().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.JCheckBox chkCambioPantalla;
    private javax.swing.JCheckBox chkGamer;
    private javax.swing.JCheckBox chkLimpieza;
    private javax.swing.JCheckBox chkRepuestoImportado;
    private javax.swing.JCheckBox chkRespaldo;
    private javax.swing.JComboBox<String> cmbFiltroEstado;
    private javax.swing.JComboBox<String> cmbSO;
    private javax.swing.JComboBox<String> cmbTipoEquipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblRecaudacion;
    private javax.swing.JRadioButton rbGarantia;
    private javax.swing.JRadioButton rbNormal;
    private javax.swing.JRadioButton rbPrioritario;
    private javax.swing.JSpinner spnControles;
    private javax.swing.JSpinner spnHoras;
    private javax.swing.JTable tblOrdenes;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtFalla;
    // End of variables declaration//GEN-END:variables
}
