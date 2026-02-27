/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxmlapplication;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;
import static javafxmlapplication.Utils.*;

/**
 *
 * @author jsoler
 */
public class FXMLDocumentController implements Initializable {
    private Label labelMessage;
    
    @FXML
    private GridPane tabla;
    @FXML
    private Circle circulo;
    double x_ini;
    double y_ini;
    //=========================================================
    // you must initialize here all related with the object 
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleKeyPressed(KeyEvent event) {
        int row = GridPane.getRowIndex(circulo); 
        int column = GridPane.getColumnIndex(circulo);
        switch (event.getCode()) {
        case UP:
            row--;
            break;
        case DOWN:
            row++;
            break;
        case LEFT:
            column--;
            break;
        case RIGHT:
            column++;
            break;
        default:
            return; // Si pulsa otra tecla, no hacemos nada
        }
        // 3. Normalizar para no salirnos del tablero (suponiendo que tu grid se llama miGrid)
        column = columnNorm(tabla, column);
        row = rowNorm(tabla, row);

        // 4. Aplicar la nueva posición
        GridPane.setColumnIndex(circulo, column);
        GridPane.setRowIndex(circulo, row);
    }
    @FXML
    private void handleMousePressed(MouseEvent event) {
        x_ini = event.getSceneX(); 
        y_ini = event.getSceneY();
    }
    

    @FXML
    private void handleMouseDragged(MouseEvent event) {
        circulo.setTranslateX(event.getSceneX() - x_ini); 
        circulo.setTranslateY(event.getSceneY() - y_ini);
    }

    @FXML
    private void handleMouseReleased(MouseEvent event) {
        circulo.setTranslateX(0);
        circulo.setTranslateY(0);
        
        int targetColumn = Utils.columnCalc(tabla, (int) event.getSceneX());
        int targetRow = Utils.rowCalc(tabla, (int) event.getSceneY());
        
        GridPane.setColumnIndex(circulo, targetColumn);
        GridPane.setRowIndex(circulo, targetRow);
        
        event.consume();
    }
    
}
