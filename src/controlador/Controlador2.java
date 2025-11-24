package controlador;

import Datos.Paciente;
import Datos.PacienteDAO;
import Vista.CRUDpaciente;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Controlador2 implements ActionListener {

    PacienteDAO dao = new PacienteDAO();
    Paciente pac = new Paciente();
    CRUDpaciente vista = new CRUDpaciente();
    DefaultTableModel modelo = new DefaultTableModel();

    public Controlador2(CRUDpaciente v) {
        this.vista = v;
        this.vista.btnListar.addActionListener(this);
        this.vista.btnagregar.addActionListener(this);
        this.vista.btndelete.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnListar) {
            Listar(vista.tabla);
        }

        if (e.getSource() == vista.btnagregar) {
            add();
            Listar(vista.tabla);
            LimpiarRegistro();
        }

        if (e.getSource() == vista.btndelete) {
            eliminar();
            Listar(vista.tabla);
            LimpiarRegistro();
        }
    }

    // ----------------- LISTAR -----------------

    public void Listar(JTable tabla) {

        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0); // LIMPIA TABLA
        tabla.setModel(modelo);

        List<Paciente> lista = dao.Listar();
        Object[] obj = new Object[4];

        for (int i = 0; i < lista.size(); i++) {
            obj[0] = lista.get(i).getId_paciente();
            obj[1] = lista.get(i).getNombre();
            obj[2] = lista.get(i).getEdad();
            obj[3] = lista.get(i).getId_doctor();
            modelo.addRow(obj);
        }

        tabla.setRowHeight(30);
    }

    // ----------------- AGREGAR -----------------

    public void add() {

        try {

            String nombre = vista.txtnombre.getText();
            int edad = Integer.parseInt(vista.txtedad.getText());
            int idDoctor = Integer.parseInt(vista.txtid_doctor.getText());

            pac.setNombre(nombre);
            pac.setEdad(edad);
            pac.setId_doctor(idDoctor);

            boolean r = dao.insertar(pac);

            if (r) {
                JOptionPane.showMessageDialog(vista, "Paciente agregado con éxito");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al agregar paciente");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Datos inválidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ----------------- ELIMINAR -----------------

    private void eliminar() {

        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
        } else {

            int idPaciente = Integer.parseInt(vista.tabla.getValueAt(fila, 0).toString());

            boolean eliminado = dao.delete(idPaciente);

            if (eliminado) {
                JOptionPane.showMessageDialog(vista, "Paciente eliminado");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al eliminar");
            }
        }
    }

    // ----------------- LIMPIAR -----------------

    private void LimpiarRegistro() {
        vista.txtid.setText("");
        vista.txtnombre.setText("");
        vista.txtedad.setText("");
        vista.txtid_doctor.setText("");
        vista.txtnombre.requestFocus();
    }

}
