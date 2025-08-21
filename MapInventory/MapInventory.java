import java.util.List;
import java.util.Map;
import java.util.stream.*;

public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        Integer price = inventory.get(productId);
        return price == null ? -1 : price;
    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        return inventory.entrySet().stream().filter(entry -> entry.getValue() == price).map(entry -> entry.getKey()).collect(Collectors.toList());
    }
}