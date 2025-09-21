import java.util.ArrayList;
import java.util.List;

public class JapaneseMenuFactory implements MenuFactory {

    @Override
    public List<Dish> createMenu() {
        List<Dish> menu = new ArrayList<>();
        menu.add(new JapaneseDish("Sushi", 12.0));
        menu.add(new JapaneseDish("Ramen", 10.0));
        return menu;
    }
}
