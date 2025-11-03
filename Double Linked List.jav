package pack61;

public class Node {
    int data;
	
	Node next;
	Node previous ;
	
	public Node(int data) {
		this.data = data;
		next=null;
		previous= null;
	}
}
package pack61;

public class DoubleLinkedList {
	
	Node head ;
	Node tail ;
	Node temp;
	public DoubleLinkedList() {
		head = null;
		tail = null;
		
	}
	
	public void addFront(Node newNode) {
		if(head==null) {
			head=newNode;
			tail=newNode;
			
	    }
		else {
			newNode.next=head;
			head.previous=newNode;
			head=newNode;
		}
	
	}
	public void addTail(Node newNode) {
		
		if(tail==null) {
			head = newNode;
			tail = newNode;
		}
		else {
			tail.next= newNode;
			newNode.previous=tail;
			tail=newNode;
		}
	}
	
	  public void addBetween(Node newNode, Node searchedNode) {
		  
		  Node temp ;
		  
		  if(head==null) {
			  head = newNode ;
			  tail = newNode ;
			  
		  }
		  else {
			  temp = head ;
			  while(temp.data!=searchedNode.data) {
				 System.out.println("N : "+newNode+" "+searchedNode+" "+temp.data);
				  temp = temp.next;
			  }
		  if (temp.next==null) {
			  System.out.println("Data does not exist!");
		  }
		  else {
			  newNode.next=temp.next;
			  temp.next=newNode ;
			  newNode.previous=temp;
			  temp.next.previous = newNode;
		  }
		  }
	  }
	  	public Node searchData(Node searchedData) {
	  		
	  		Node temp = head;
	  		while(temp.next!=null) {
	  			if(temp==searchedData) {
	  				return temp;
	  		
	  		}
	  		temp= temp.next;
	  	}
	  		 
	  			return null;
	  		
}
	  	public void traverse() {
	  		Node temp = head ;
	  		while (temp!=null) {
	  			System.out.println(temp.data+" ");
	  			temp=temp.next;
	  		}
	  	}
	  	public void reverseTraverse () {
	  		Node temp = tail ;
	  		while(temp!= null) {
	  			System.out.println(temp.data+" ");
	  			temp= temp.previous;
	  		}
	  	}
}
package pack61;

public class Test {

	public static void main(String[] args) {
		
		Node n1 = new Node(17);
		Node n2 = new Node(24);
		Node n3 = new Node(61);
		Node n4 = new Node(8);
		
		DoubleLinkedList dll = new DoubleLinkedList ();
		
		dll.addFront(n1);
		dll.addFront(n2);
		dll.addTail(n3);
		dll.addBetween(n4, n2);
		dll.searchData(n3);
		dll.traverse();
		dll.reverseTraverse();
	}

}
