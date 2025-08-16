package co.devfoundry.visitor;

import co.devfoundry.transport.Animal;
import co.devfoundry.transport.Person;
import co.devfoundry.transport.Shipment;

public class NameTransportVisitor implements TransportVisitor{
    public void visit(Animal animal){
        System.out.println("Type of an animal: " + animal.getKind());
    }

    public void visit(Person person){
        System.out.println("Name and surname of a person: " +
                person.getFirstName() + " " + person.getLastName());
    }

    public void visit(Shipment shipment){
        System.out.println("Prefix of shipment: " + shipment.getPrefix()
                + " and serial number of shipment " + shipment.getSerialNumber());
    }
}
