package view;

import javax.swing.JOptionPane;
import controller.*;

public class Main{
    public static void main(String args[]){
        Controller controller = new Controller();

        String texto = JOptionPane.showInputDialog("Insira a string: ");
        String res = controller.inverterString(texto);
        System.out.println("Resultado: "+res);
    }
}