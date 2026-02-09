import java.util.List;
import java.util.stream.Collectors;

public class ShopService {
    public List<Product> filterByMaxPrice(List<Product> products, double limit) {
        return products.stream()
                .filter(p -> p.getPrice() <= limit)
                .collect(Collectors.toList());
    }
}