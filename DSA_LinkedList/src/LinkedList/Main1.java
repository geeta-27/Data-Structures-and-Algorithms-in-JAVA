package LinkedList;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList list=new LinkedList();
		
		
		list.insert(190);
		list.insert(270);
		list.insert(30);
		list.insert(900);
		list.insert(50);
		list.insert(620);
		list.insert(710);
		list.insert(80);
		
		
		list.insertFirst(90);
		
		System.out.println("Search elemet found: "+list.search(620));
		list.delete(90);
	
		System.out.println("Number of nodes = " + list.countNodes());
		list.sortList();
		System.out.println("Sum of all nodes = " + list.sumNodes());
		list.display();
	}

}
