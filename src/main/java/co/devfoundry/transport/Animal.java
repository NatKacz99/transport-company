package co.devfoundry.transport;

import co.devfoundry.visitor.TransportVisitor;

public class Animal implements Transportable {
    private String kind;
    private int weight;

    public Animal(String kind, int weight) {
        this.kind = kind;
        this.weight = weight;
    }

    public void accept(TransportVisitor transportVisitor) {
        transportVisitor.visit(this);
    }

    public String getKind() {
        return kind;
    }

    public int getWeight() {
        return weight;
    }
}
