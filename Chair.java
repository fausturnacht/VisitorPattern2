public class Chair implements Furniture {
    private int weight;
    private int cost;

    public Chair() {
        this.weight = 5;
        this.cost = 100;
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
