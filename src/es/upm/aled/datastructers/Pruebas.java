package es.upm.aled.datastructers;

public class Pruebas {
	
	public static void main (String[] args) {
		Node primero=new Node(7);
		Node segundo=new Node(3);
		primero.setNext(segundo);
		Node tercero=new Node(10);
		segundo.setNext(tercero);
	
		Node cuarto= new Node(2);
		//Solo puedo usar principio
		Node principio=primero;
		
		
		
		tercero.setNext(cuarto);
		cuarto.setNext(null);
		principio.getNext().getValue();
		
		//"->"
		
		System.out.print("Los nodos son: ");
		while(principio!=null) {
			System.out.print(principio.getValue());
			if(principio.getNext()!=null) {
				System.out.print(" -> ");
				principio=principio.getNext();
			}else break;
		}
		//System.out.println("Los nodos son: " + cuarto.toString() );
	}
	
}