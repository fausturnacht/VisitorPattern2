public interface Calculator {
    void visit(Chair chair, int distance, int quantity);
    void visit(Table table, int distance, int quantity);
    void visit(Sofa sofa, int distance, int quantity);
}
