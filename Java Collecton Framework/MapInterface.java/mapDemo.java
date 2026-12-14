// package MapInterface.java;




//Map store Data in key value pairs .it is simply a collection of key value pairs

import java.util.logging.Handler;
import java.util.*;


public class mapDemo {
  public static void main(String[] args) {
    

    //
    HashMap<Integer , String> hm = new HashMap<>();
    

    //key value pair rules key must be unique value can be dublicated it does not matter .it is like a primary key of sql database
    
    hm.put(1, "Asif");
    System.out.println(hm);

    HashMap<String, String> m = new HashMap<>();
 
   m.put("in", "india"); 
   m.put("en", "england"); 
   m.put("af", "africa"); 
   m.put("nz", "new Zealand"); 

   System.out.println(m);

   Map<Integer, String> mm = new HashMap<>();
   
   mm.put(101, "AasifRemove");
   mm.put(102, "Aasif");
   mm.put(103, "Aasif");
   mm.put(104, "Aasif4");
   mm.put(105, "Aasif");
   
   System.out.println(mm); 

Map<Integer, String> table = new HashMap<>();
    

table.putAll(mm);
   System.out.println(table);

   System.out.println(table.remove(101));
   System.out.println(table.size());


   System.out.println( m.putIfAbsent("in","bharat"));
    m.putIfAbsent("in","bharat1");
    m.putIfAbsent("bh","bharat");
   System.out.println(m);
   System.out.println(m.get("bh"));

   System.out.println(table.getOrDefault(104, null));
   System.out.println(table.getOrDefault(1099, null));

  
   System.out.println(m.containsKey("af"));
   System.out.println(m.containsKey("gf"));

   System.out.println(m.containsValue("Aasif"));
   System.out.println(m.containsValue("bharat"));
   System.out.println(m.containsValue("bharat1"));

   
   Set<String> keyset = m.keySet();
   System.out.println(keyset);
   System.out.println(m.keySet());

   Collection<String> valueSet = m.values();
   System.out.println(valueSet);

   Set<Map.Entry<String , String>> entryset = m.entrySet();


   System.out.println(entryset);




   //Iterating Over a map:

   for(Map.Entry<Integer , String> entry :mm.entrySet()){
System.out.println("key\t"+entry.getKey()+"\tvalues\t"+entry.getValue());
   }

      












// Why not use LinkedHashMap everywhere?
// Because we pay extra memory for:

// prev pointer
// next pointer

// for every node.

// So:

// HashMap = Faster + Less Memory
 
// LinkedHashMap = Ordered + More Memory
  }
  
}
