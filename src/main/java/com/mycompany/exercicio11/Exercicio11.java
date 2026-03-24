/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio11;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class Exercicio11 {

    public static void main(String[] args) {
        int a;
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite o número:"));

        if ((a % 2) == 0) {
            JOptionPane.showMessageDialog(null, "É múltiplo de 2 !");
        }else{JOptionPane.showMessageDialog(null, "Não é mútiplo de 2 !");
        
        }

    }
}
