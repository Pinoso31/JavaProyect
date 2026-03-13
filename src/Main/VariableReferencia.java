package Main;

import javax.swing.*;
import java.util.Scanner;

public class VariableReferencia {
    public static void main(String[] args) {
        //Scanner leer = new Scanner(System.in);
        //System.out.println("Cual es tu nombre?");

        String nombre = JOptionPane.showInputDialog("Dime tu nombre amor");
        System.out.println("Hola mi ahijado y querido " + nombre);

        JOptionPane.showMessageDialog(null,
                 "Hola mi querido padre, " +
                        "como estas mi nino?");
    }
}
