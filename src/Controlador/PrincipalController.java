/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controlador;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author elio
 */
public class PrincipalController implements Initializable {

    @FXML
    private Label lblMensaje;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtApellidos;
    @FXML
    private TextField txtPrimer;
    @FXML
    private TextField txtSegundo;
    @FXML
    private TextField txtFinal;
    @FXML
    private Button btnCalcular;
    @FXML
    private Button btnAniadir;

    /**
     * Initializes the controller class.
     */
    Estudiante alumno;

    ArrayList<Estudiante> lista = new ArrayList<>();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void asignarFinal(ActionEvent event) {
        float n1, n2, notaFinal;

        n1 = Float.parseFloat(txtPrimer.getText());
        n2 = Float.parseFloat(txtSegundo.getText());
        notaFinal = (n1 + n2) / 2;

        txtFinal.setText(notaFinal + "");

        alumno = new Estudiante(
                txtNombre.getText(),
                txtApellidos.getText(),
                n1,
                n2,
                notaFinal);

        if (notaFinal >= 61) {
            lblMensaje.setText("APROBADO");
        } else {
            lblMensaje.setText("REPROBADO");
        }
    }

    @FXML
    private void aniadirEstudiante(ActionEvent event) {
        lista.add(alumno);
        alumno.mostrarEstudiante();
    }

}
