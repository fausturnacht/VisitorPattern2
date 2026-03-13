public class FurnitureCommerceApp {
    public static void main(String[] args) {
        Chair chair = new Chair();
        Table table = new Table();
        Sofa sofa = new Sofa();

        Calculator calculator = new CalculateCost();

        int distance = 100; // Distance in kilometers
        int quantity = 2; // Quantity of items

        chair.accept(calculator, distance, quantity);
        table.accept(calculator, distance, quantity);
        sofa.accept(calculator, distance, quantity);
    }
}