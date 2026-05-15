import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiVentana {
    public static void main (String[] args){

        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }catch (Exception e) {e.printStackTrace();}

        JFrame frame = new JFrame("Mi Ventana");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel labNombre = new JLabel("Nombre");
        JTextField textNombre = new JTextField();
        JLabel labEdad = new JLabel("Edad");
        JTextField textEdad = new JTextField();
        JLabel labCurso = new JLabel("Curso");
        JTextField textCurso = new JTextField();
        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.addActionListener (new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String nombre = textNombre.getText();
                String edad = textEdad.getText();
                String curso = textCurso.getText();

                if (nombre.isEmpty() || edad.isEmpty() || curso.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Por favor, completa todos los campos.");
                    return;
                }

                JOptionPane.showMessageDialog(frame, "Estudiante : " + nombre + "\n" + "Edad: " + edad + "\n" + "Curso: " + curso + "\n" + "Datos registrados correctamente");
            }
        });

        panel.add(labNombre);
        panel.add(textNombre);
        panel.add(labEdad);
        panel.add(textEdad);
        panel.add(labCurso);
        panel.add(textCurso);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        frame.add(panel);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

    }
}
