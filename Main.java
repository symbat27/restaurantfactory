public class Main {
    public static void main(String[] args) {
        printMenu(new AmericanMenuFactory(), "American Menu");
        printMenu(new JapaneseMenuFactory(), "Japanese Menu");
    }

    private static void printMenu(MenuFactory factory, String title) {
        System.out.println(title + ":");
        for (Dish dish : factory.createMenu()) {
            System.out.println(dish.getName() + " - $" + dish.getPrice());
        }
        System.out.println();
    }
}

