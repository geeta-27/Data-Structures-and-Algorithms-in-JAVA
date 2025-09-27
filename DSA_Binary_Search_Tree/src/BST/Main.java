package BST;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BinarySearchTree tree= new BinarySearchTree();
		
		tree.insert(new Node(8));
		tree.insert(new Node(7));
		tree.insert(new Node(4));
		tree.insert(new Node(3));
		tree.insert(new Node(1));
		tree.insert(new Node(2));
		tree.insert(new Node(5));
		tree.insert(new Node(6));
		tree.insert(new Node(9));
		tree.insert(new Node(10));
		tree.insert(new Node(13));
		tree.insert(new Node(11));
		tree.insert(new Node(12));
		
//		tree.remove(0);
		tree.remove(10);
		System.out.println(tree.search(1));
		tree.display();
		
	}

}
