public class Table implements Furniture {
    private int weight;
    private int cost;  

    public Table() {
        this.weight = 15;
        this.cost = 200;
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
