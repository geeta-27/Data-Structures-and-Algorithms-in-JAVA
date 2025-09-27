package hashtable;

import java.util.Hashtable;

public class Main {
	public static void main(String[] args) {
		
		Hashtable<Integer, String> table = new Hashtable<>(10);
		
		table.put(100, "Spongebob");
		table.put(123, "Partrick");
		table.put(321, "Sandy");
		table.put(555, "Squidward");
		table.put(777, "Gary");
		
		Hashtable<String, String> table1 = new Hashtable<>(10);
		
//		table1.put("100", "Spongebob");
//		table1.put("123", "Partrick");
//		table1.put("321", "Sandy");
//		table1.put("555", "Squidward");
//		table1.put("777", "Gary");
		
		//table.remove(321);
		
		for(Integer key : table.keySet())
		{ 
//			System.out.println(key.hashCode()+" "+key+" "+table.get(key));
//			System.out.println(key.hashCode() % 10+" "+key+" "+table.get(key));
			System.out.println(key.hashCode()+" "+key.hashCode() % 10+" "+key+" "+table.get(key));
		}
		
//		for(String key : table1.keySet())
//		{
			//System.out.println(key.hashCode()+"  "+key+"  "+table1.get(key));
			//System.out.println(key.hashCode() % 18+"  "+key+"  "+table1.get(key));
			//System.out.println(key.hashCode()+" "+key.hashCode() % 18+"  "+key+"  "+table1.get(key));
//		}
	}

}
