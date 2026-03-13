public class Sofa implements Furniture {
    private int weight;
    private int cost;

    public Sofa() {
        this.weight = 25;
        this.cost = 500;
    }

    public int getWeight() {
        return weight;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public void accept(Calculator visitor, int distance, int quantity) {
        visitor.visit(this, distance, quantity);
    }
}
