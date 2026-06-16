import java.util.HashMap;

public class AppState {
    
    public static HashMap<String, String> users = new HashMap<>();
    
     public static FoodCard loggedInUserCard = null;

    static {
        
        users.put("admin", "1234");
    }
}