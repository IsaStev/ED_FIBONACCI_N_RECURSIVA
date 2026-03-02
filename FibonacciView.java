package view;
import javax.swing.JOptionPane;
import controller.FibonacciController;
//SERIE DE FIBONACCI
public class FibonacciView {

	public static void main(String[] args) {
		
		FibonacciController fc = new FibonacciController();
		
        int n = Integer.parseInt(JOptionPane.showInputDialog("Posição Fibonacci (max 20):"));
        
        //VALIDAÇÃO
        if (n > 0 && n <= 20) {
            System.out.println("Valor na posição " + n + ": " + fc.fibonacci(n));
        }
	}
}