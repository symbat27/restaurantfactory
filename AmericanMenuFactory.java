import java.util.ArrayList;
import java.util.List;

public class AmericanMenuFactory implements MenuFactory {

    @Override
    public List<Dish> createMenu() {
        List<Dish> menu = new ArrayList<>();
        menu.add(new AmericanDish("Burger", 8.5));
        menu.add(new AmericanDish("Fried Chicken", 9.0));
        return menu;
    }
}
