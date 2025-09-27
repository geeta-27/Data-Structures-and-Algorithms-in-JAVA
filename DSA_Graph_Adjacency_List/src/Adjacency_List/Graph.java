package Adjacency_List;
import java.util.*;
public class Graph {
	
	ArrayList<LinkedList<Node>> alist;
	Graph()
	{
		alist=new ArrayList<>();
	}
	public void addNode(Node node) {
		LinkedList<Node> currlist=new LinkedList<>();
		currlist.add(node);
		alist.add(currlist);
	}
	public void addEdge(int src, int dst) {
		LinkedList<Node> currlist=alist.get(src);
		Node dstNode=alist.get(dst).get(0);
		currlist.add(dstNode);
	}
	public boolean checkEdge(int src, int dst) {
		LinkedList<Node> currlist=alist.get(src);
		Node dstNode=alist.get(dst).get(0);
		for(Node node:currlist)
		{
			if(node==dstNode)
			{
				return true;
			}
		}
		return false;
	}
	public void print()
	{
		for(LinkedList<Node> currlist : alist)
		{
		   for(Node node : currlist)
		   {
			   System.out.print(node.data+"->");
		   }
		   System.out.println();
		}
	}

}
