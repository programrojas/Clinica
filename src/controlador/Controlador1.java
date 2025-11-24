
package controlador;

import Datos.Doctor;
import Datos.DoctorDAO;
import Vista.CRUDdoctor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Controlador1 implements ActionListener {

    DoctorDAO dao= new DoctorDAO();
    Doctor doc= new Doctor();
    CRUDdoctor vista= new CRUDdoctor();
    DefaultTableModel modelo= new DefaultTableModel();

    public Controlador1(CRUDdoctor v) {
        this.vista=v;
        this.vista.btnlistar.addActionListener(this);
        this.vista.btnagregar.addActionListener(this);
        this.vista.btndelete.addActionListener(this);
    }
    
     @Override
    public void actionPerformed(ActionEvent e) {
        // Verifica cuál botón fue presionado
        if (e.getSource() == vista.btnlistar) {
            Listar(vista.Tabla);
        }
        if (e.getSource() == vista.btnagregar) {
            add();
            Listar(vista.Tabla);
            LimpiarRegistro();
        }
        if (e.getSource() == vista.btndelete) {
            eliminar();
            Listar(vista.Tabla);
            LimpiarRegistro();
        }
    }
    
    public void Listar (JTable Tabla){
        modelo = (DefaultTableModel) Tabla.getModel();
    modelo.setRowCount(0); // limpia filas previas

    List<Doctor> lista = dao.Listar();
    Object[] objeto = new Object[4];

    for (int i = 0; i < lista.size(); i++) {
        objeto[0] = lista.get(i).getId_doctor();
        objeto[1] = lista.get(i).getNombre();
        objeto[2] = lista.get(i).getApellido();
        objeto[3] = lista.get(i).getEspecialidad();
        modelo.addRow(objeto);
    }

    Tabla.setRowHeight(35);
    Tabla.setRowMargin(10);
    }
    
    public void add(){
        String nombre = vista.txtnombre.getText();
        String apellido= vista.txtapellido.getText();
        String especialidad= vista.txtespecialidad.getText();
        doc.setNombre(nombre);
        doc.setApellido(apellido);
        doc.setEspecialidad(especialidad);
        int r = dao.agregar(doc);
        if (r==1){
            JOptionPane.showMessageDialog(vista, "Usuario agregado con exito");
        } else {
            JOptionPane.showMessageDialog(vista, "Error");
        }
    }
    
    private void LimpiarRegistro(){
        vista.txtid.setText(" ");
        vista.txtnombre.setText(" ");
        vista.txtapellido.setText(" ");
        vista.txtespecialidad.setText(" ");
        vista.txtnombre.setRequestFocusEnabled(true);
    }
    
    private void eliminar(){
         int fila = vista.Tabla.getSelectedRow();

    if (fila == -1) {
        JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
    } else {
        int ID_doctor = (int) vista.Tabla.getValueAt(fila, 0);

        if (dao.delete(ID_doctor)) {
            JOptionPane.showMessageDialog(vista, "Usuario eliminado");
        } else {
            JOptionPane.showMessageDialog(vista, "Error al eliminar");
        }
    }
    
    }
}

