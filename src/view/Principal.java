
package view;
import controller.ConverteController;
import javax.swing.JOptionPane;
public class Principal {
    public static void main(String[] args) throws Exception{
        int decimal = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite um número decimal até 1000: "));
        if(decimal>1000 || decimal<0){
            while(decimal>1000 || decimal<0){
                decimal = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite um número decimal até 1000: "));
            }
        }
        
        ConverteController c = new ConverteController();
        System.out.print(c.decToBin(decimal));
        
    
    }
}
