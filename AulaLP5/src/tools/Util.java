/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;

import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTextField;
import javax.swing.JFormattedTextField;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;

/**
 *
 * @author u03808019140
 */
public class Util {
    
    public static void habilitar(boolean valor, JComponent... componentes) {
        for (int i = 0; i < componentes.length; i++) {
            componentes[i].setEnabled(valor);
            
        }
    }
    
    public static void limpar(JComponent... components) {
        for (int i = 0; i < components.length; i++) {
            if (components[i] instanceof JTextField) {
                ((JTextField) components[i]).setText("");                
            }
            if (components[i] instanceof JComboBox) {
                ((JComboBox) components[i]).setSelectedIndex(-1);
            }
            if (components[i] instanceof JFormattedTextField) {
                ((JFormattedTextField) components[i]).setText("");
            }
            if (components[i] instanceof JPasswordField) {
                ((JPasswordField) components[i]).setText("");
            }
        }
    }
    
    public static void msg(String cad) {
        JOptionPane.showMessageDialog(null, cad);
    }

    public static boolean pergunta(String cad) {
        JOptionPane.showMessageDialog(null, cad);
        return true;
    }

    public static int strToInt(String num) {
        return Integer.valueOf(num);
    }

    public static String intToStr(int num) {
        return String.valueOf(num);
    }

    public static String strToDate(Date num) {
        return String.valueOf(num);
    }

    public static Date dateToStr(String num) {
        return Date.parse(num);
    }
}
