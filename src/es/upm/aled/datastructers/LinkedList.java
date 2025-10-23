package es.upm.aled.datastructers;

public class LinkedList {
	
		private Node primero;
		
		public LinkedList(Node n) {
			primero=n;
		}

		public Node getPrimero() {
			return primero;
		}     

		public void setPrimero(Node primero) {
			this.primero = primero;
		}


}
