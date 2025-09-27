package BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.*;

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
	public void addEdge(int src, int dst) {
		mat[src][dst]=1;
	}
	public boolean checkEdge(int src, int dst)
	{
		if(mat[src][dst]==1)
			return true;
		else
			return false;
	}
	public void print() {
		System.out.print("");
		for(Node node: nodes)
			System.out.println(node.data+" ");
		System.out.println();
		for(int i=0;i<mat.length;i++) {
			System.out.print(nodes.get(i).data+" ");
		    for(int j=0;j<mat[i].length;j++)
		    	System.out.print(mat[i][j]+" ");
		    System.out.println();
		}
		System.out.println();    
	}
	public void BreadthFirstSearch(int src) {
		Queue<Integer> queue=new LinkedList<>();
		boolean[] visited=new boolean[mat.length];
		 queue.offer(src);
		 visited[src]=true;
		 while(queue.size()!=0)
		 {
			 src=queue.poll();
			 System.out.println(nodes.get(src).data+" = visited");
			 for(int i=0;i<mat[src].length;i++)
				 if(mat[src][i]==1 && !visited[i]) {
					 queue.offer(i);
			         visited[i]=true;
				 }
		 }
		
//		Queue queue = new Queue();
//		boolean[] visited=new boolean[mat.length];
//		queue.enqueue(src);
//		visited[src]=true;
//		while(queue.size!=0)
//		{
//			src=queue.front;
//			System.out.println(nodes.get(src).data+" = visited");
//			for(int i=0;i<mat[src].length;i++)
//				if(mat[src][i]==1 && !visited[i]) {
//					queue.enqueue(i);
//					visited[i]=true;
//				}
//		}
		
	}
	
}
