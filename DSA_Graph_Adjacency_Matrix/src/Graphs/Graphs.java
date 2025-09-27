package Graphs;
import java.util.*;
public class Graphs {
	
	ArrayList<Node> nodes;
	int[][] mat;
	Graphs(int size)
	{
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
	public boolean CheckEdge(int src, int dst)
	{
		if(mat[src][dst]==1)
		return true;
		else
		return false;
	}
	public void print()
	{
		System.out.print("  ");
		for(Node node:nodes)
		{
			System.out.print(node.data+" ");
		}
		System.out.println();
		for(int i=0;i<mat.length;i++) {
			System.out.print(nodes.get(i).data+" ");
			for(int j=0;j<mat[i].length;j++)
			{
				System.out.print(mat[i][j]+" ");
			}
		System.out.println();
		}
	}
	
	

}
