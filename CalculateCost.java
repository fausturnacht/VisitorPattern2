public class CalculateCost implements Calculator {

    @Override
    public void visit(Chair chair, int distance, int quantity) {
        int productCost = chair.getCost() * quantity;
        int shippingCost = 50 * quantity; 
        int totalCost = productCost + shippingCost;
        System.out.println("Total cost for Chair: " + productCost);
        System.out.println("Shipping cost for Chair: " + shippingCost);
        System.out.println("Total cost including shipping for Chair: " + totalCost + "\n");
    }

    @Override
    public void visit(Table table, int distance, int quantity) {
        int productCost = table.getCost() * quantity;
        int shippingCost = distance * quantity; 
        int totalCost = productCost + shippingCost;
        System.out.println("Total cost for Table: " + productCost);
        System.out.println("Shipping cost for Table: " + shippingCost);
        System.out.println("Total cost including shipping for Table: " + totalCost + "\n");
    }

    @Override
    public void visit(Sofa sofa, int distance, int quantity) {
        int productCost = sofa.getCost() * quantity;
        int shippingCost = distance * quantity; 
        int totalCost = productCost + shippingCost;
        System.out.println("Total cost for Sofa: " + productCost);
        System.out.println("Shipping cost for Sofa: " + shippingCost);
        System.out.println("Total cost including shipping for Sofa: " + totalCost + "\n");
    }

}