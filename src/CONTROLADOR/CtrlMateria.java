package CONTROLADOR;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import MODELO.ConsultasMateria;
import MODELO.Materia;
import VISTA.FrmMaterias;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class CtrlMateria implements ActionListener, ListSelectionListener {

    private Materia mod;
    private ConsultasMateria modC;
    private FrmMaterias frm;

    public CtrlMateria(Materia mod, ConsultasMateria modC, FrmMaterias frm) {
        this.mod = mod;
        this.modC = modC;
        this.frm = frm;

        // Listeners de botones
        this.frm.btnGuardar.addActionListener(this);
        this.frm.btnModificar.addActionListener(this);
        this.frm.btnEliminar.addActionListener(this);
        this.frm.btnLimpiar.addActionListener(this);
        this.frm.btnBuscar2.addActionListener(this);
        
        // Listener de la tabla
        this.frm.trtMateria.getSelectionModel().addListSelectionListener(this);
        
        this.frm.txtId.setVisible(false);
        cargarTabla(); // Carga los datos iniciales
    }

    public void cargarTabla() {
        frm.trtMateria.setModel(modC.listar());
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == frm.btnGuardar) {
            try {
                mod.setClave(frm.txtClave.getText());
                mod.setNombre(frm.txtNombre.getText());
                mod.setCreditos(Integer.parseInt(frm.txtCreditos.getText()));
                mod.setHorasSemana(Integer.parseInt(frm.txtHoras.getText()));
                mod.setSemestre(Integer.parseInt(frm.txtSemestre.getText()));
                mod.setIdProfesor(Integer.parseInt(frm.txtIdProfesor.getText()));
                mod.setDescripcion(frm.txtDescripcion.getText());

                if (modC.registrar(mod)) {
                    JOptionPane.showMessageDialog(null, "Materia Guardada");
                    limpiar();
                    cargarTabla(); // Refrescar tabla
                } else {
                    JOptionPane.showMessageDialog(null, "Error al Guardar");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Error de formato en campos numéricos.");
            }
        }

        if (e.getSource() == frm.btnModificar) {
            try {
                mod.setId(Integer.parseInt(frm.txtId.getText()));
                mod.setClave(frm.txtClave.getText());
                mod.setNombre(frm.txtNombre.getText());
                mod.setCreditos(Integer.parseInt(frm.txtCreditos.getText()));
                mod.setHorasSemana(Integer.parseInt(frm.txtHoras.getText()));
                mod.setSemestre(Integer.parseInt(frm.txtSemestre.getText()));
                mod.setIdProfesor(Integer.parseInt(frm.txtIdProfesor.getText()));
                mod.setDescripcion(frm.txtDescripcion.getText());

                if (modC.modificar(mod)) {
                    JOptionPane.showMessageDialog(null, "Materia Modificada");
                    limpiar();
                    cargarTabla(); // Refrescar tabla
                } else {
                    JOptionPane.showMessageDialog(null, "Error al Modificar");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Error de formato en campos numéricos.");
            }
        }

        if (e.getSource() == frm.btnEliminar) {
            try {
                mod.setId(Integer.parseInt(frm.txtId.getText()));

                if (modC.eliminar(mod)) {
                    JOptionPane.showMessageDialog(null, "Materia Eliminada");
                    limpiar();
                    cargarTabla(); // Refrescar tabla
                } else {
                    JOptionPane.showMessageDialog(null, "Error al Eliminar");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "No se puede eliminar: ID de materia inválido.");
            }
        }

        if (e.getSource() == frm.btnBuscar2) {
            mod.setClave(frm.txtClave.getText());

            if (modC.buscar(mod)) {
                frm.txtId.setText(String.valueOf(mod.getId()));
                frm.txtClave.setText(mod.getClave());
                frm.txtNombre.setText(mod.getNombre());
                frm.txtCreditos.setText(String.valueOf(mod.getCreditos()));
                frm.txtHoras.setText(String.valueOf(mod.getHorasSemana()));
                frm.txtSemestre.setText(String.valueOf(mod.getSemestre()));
                frm.txtIdProfesor.setText(String.valueOf(mod.getIdProfesor()));
                frm.txtDescripcion.setText(mod.getDescripcion());
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la materia");
                limpiar();
            }
        }

        if (e.getSource() == frm.btnLimpiar) {
            limpiar();
        }
    }

    public void limpiar() {
        frm.txtId.setText(null);
        frm.txtClave.setText(null);
        frm.txtNombre.setText(null);
        frm.txtCreditos.setText(null);
        frm.txtHoras.setText(null);
        frm.txtSemestre.setText(null);
        frm.txtIdProfesor.setText(null);
        frm.txtDescripcion.setText(null);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) {
            return;
        }
        int fila = frm.trtMateria.getSelectedRow();
        if (fila == -1) {
            return;
        }
        try {
            frm.txtId.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 0)));
            frm.txtClave.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 1)));
            frm.txtNombre.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 2)));
            frm.txtCreditos.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 3)));
            frm.txtHoras.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 4)));
            frm.txtSemestre.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 5)));
            frm.txtIdProfesor.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 6)));
            frm.txtDescripcion.setText(String.valueOf(frm.trtMateria.getValueAt(fila, 7)));
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar fila: " + ex.getMessage());
        }
    }
}

