package controller;
//SERIE DE FIBONACCI
public class FibonacciController {

	public FibonacciController() {
		super();
	}

	public int fibonacci(int n) {
       //CONDIÇÃO DE PARADA
        if (n == 1 || n == 2) {
            return 1;
        }
        //CHAMADA
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}