package BFS;

public class bfs_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Graph graph =new Graph(5);
		
		graph.addNode(new Node('A'));
		graph.addNode(new Node('B'));
		graph.addNode(new Node('C'));
		graph.addNode(new Node('D'));
		graph.addNode(new Node('E'));
		
		graph.addEdge(0,1);
		graph.addEdge(2,1);
		graph.addEdge(4,1);
		graph.addEdge(0,1);
		graph.addEdge(3,2);
		graph.addEdge(0,1);
		graph.addEdge(3,1);
		graph.addEdge(0,1);
		graph.addEdge(2,1);
		graph.addEdge(2,3);
		graph.addEdge(3,4);
		graph.addEdge(4,0);
		
//		System.out.println(graph.checkEdge(2, 1));
//		graph.print();
		
		graph.BreadthFirstSearch(0);

	}

}
