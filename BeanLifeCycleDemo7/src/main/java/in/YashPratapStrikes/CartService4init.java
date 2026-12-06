package in.YashPratapStrikes;

import java.util.HashMap;


public class CartService4init {
    HashMap<Integer, String> map;

    public CartService4init(){
        map = new HashMap<>();
        System.out.println("CartService Constructor Called!");
    }

    public void start(){
        System.out.println("Map mein Id aur Name daal diya gya through Initialization Callback!");
        map.put(1, "Yash");
        map.put(2, "Pratap");
        map.put(3, "Singh");
        System.out.println("Bean Ready to Use!");
    }

    public String getValue(int key){
        if(map.containsKey(key)) return map.get(key);
        else return "Key Does Not Exist: " + key + ".";
    }
}
