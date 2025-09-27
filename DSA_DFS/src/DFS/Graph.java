package DFS;

import java.util.ArrayList;

public class Graph {
	ArrayList<Node> nodes;
	int[][] mat;
	Graph(int size){
		nodes=new ArrayList<>();
		mat=new int[size][size];
	}
	public void addNode(Node node)
	{
		nodes.add(node);
	}
	public void addEdge(int src, int dst)
	{
		mat[src][dst]=1;
	}
	public boolean checkEdge(int src, int dst)
	{
		if(mat[src][dst]==1)
			return true;
		else
			return false;
	}
	
	
//	public void print() {
//		System.out.print(" ");
//		for(Node node: nodes)
//		{
//			System.out.print(node.data+" ");
//		}
//		System.out.println();
//		for(int i=0;i<mat.length;i++) {
//			System.out.print(nodes.get(i).data+" ");
//		    for(int j=0;j<mat[i].length;j++) {
//		    	System.out.print(mat[i][j]+" ");
//		    }
//		    System.out.println();
//		}
//		System.out.println();
//		    	
//	}
	
	
	public void DepthFirstSearch(int src)
	{
		boolean[] visited=new boolean[mat.length];
		dfsHelper(src, visited);
	}
	private void dfsHelper(int src, boolean[] visited) {
		// TODO Auto-generated method stub
		if(visited[src])
		{
			return;
		}
		else
		{
			visited[src]=true;
			System.err.println(nodes.get(src).data+" = Visited");
		}
		for(int i=0;i<mat.length;i++)
		{
			if(mat[src][i]==1)
			{
				dfsHelper(i, visited);
			}
		}
		return;
	}

}
