package co.devfoundry.visitor;

import co.devfoundry.transport.Animal;
import co.devfoundry.transport.Person;
import co.devfoundry.transport.Shipment;

public class PriceTransportVisitor implements TransportVisitor{

    public void visit(Animal animal){
        System.out.println("Price per kilometr for an animal: " + (animal.getWeight() * 0.2) + " PLN");
    }

    public void visit(Person person){
        int price = 6;
        if (person.isRegularCustomer()) {
            price = price / 2;
        }
        System.out.println("Price per kilometr for a person " + price + " PLN");
    }

    public void visit(Shipment shipment){
        int price = 2;
        if(shipment.isLarge()){
            price = price * 2;
        }
        System.out.println("Price per kilometr for a shipment " + price + " PLN");
    }

}
