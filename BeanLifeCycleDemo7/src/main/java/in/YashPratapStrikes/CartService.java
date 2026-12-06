package in.YashPratapStrikes;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class CartService /*implements InitializingBean*/ {
    HashMap<Integer, String> map;

    public CartService(){
        map = new HashMap<>();
        System.out.println("CartService Constructor Called!");
    }

//    @Override
//    public void afterPropertiesSet() throws Exception{
//        System.out.println("Map mein Id aur Name daal diya gya through Initialization Callback!");
//        map.put(1, "Yash");
//        map.put(2, "Pratap");
//        map.put(3, "Singh");
//        System.out.println("Bean Ready to Use!");
//    }

    @PostConstruct
    public void start(){
        System.out.println("Map mein Id aur Name daal diya gya through Initialization Callback!");
        map.put(1, "Yash");
        map.put(2, "Pratap");
        map.put(3, "Singh");
        System.out.println("Bean Ready to Use!");
    }

    public void addToCart(){
        System.out.println("Item Added to Cart");
    }

    public String getValue(int key){
        if(map.containsKey(key)) return map.get(key);
        else return "Key Does Not Exist: " + key + ".";
    }
}
