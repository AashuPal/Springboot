package in.aashuit.util;

import in.aashuit.binding.Address;
import in.aashuit.binding.Person;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.File;

public class Marshall {
    public static void main(String[] args) throws JAXBException {
        Address address = new Address();
        address.setCity("Hyd");
        address.setState("UP");
        address.setCountry("India");

        Person person = new Person();
        person.setId(2);
        person.setName("Aashu");
        person.setEmail("aashu@gmail.com");
        person.setGender("Male");
        person.setAddr(address);

        JAXBContext context = JAXBContext.newInstance(Person.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.marshal(person, new File("person.xml"));

        System.out.println("done.....");
    }
}
