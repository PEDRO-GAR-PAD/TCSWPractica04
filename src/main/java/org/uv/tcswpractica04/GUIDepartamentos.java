package org.uv.tcswpractica04;

import javax.swing.JOptionPane;

/**
 *
 *  @author pedro
 */
public class GUIDepartamentos extends javax.swing.JInternalFrame {
    
    
    public GUIDepartamentos() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        Guardar = new javax.swing.JButton();

        setClosable(true);
        setResizable(true);
        setMinimumSize(new java.awt.Dimension(650, 450));
        setPreferredSize(new java.awt.Dimension(650, 450));
        getContentPane().setLayout(null);

        jLabel2.setText("Nombre:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(15, 12, 49, 17);
        getContentPane().add(txtNombre);
        txtNombre.setBounds(76, 9, 120, 23);

        Guardar.setText("Guardar");
        Guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarActionPerformed(evt);
            }
        });
        getContentPane().add(Guardar);
        Guardar.setBounds(236, 9, 76, 23);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarActionPerformed
        DAODepartamentos dao = new DAODepartamentos();
        Departamentos pojo = new Departamentos();
        pojo.setNombre(txtNombre.getText());

        boolean res = dao.guardar(pojo);
        if (res) {
            JOptionPane.showMessageDialog(this, "Se guardo correctamente");
            txtNombre.setText("");
        } else
            JOptionPane.showMessageDialog(this, "Error al guardar");
    }//GEN-LAST:event_GuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Guardar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
