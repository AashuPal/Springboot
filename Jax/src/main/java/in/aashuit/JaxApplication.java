package in.aashuit;

import in.aashuit.binding.Address;
import in.aashuit.binding.Person;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication
public class JaxApplication {

    public static void main(String[] args) throws JAXBException {
        SpringApplication.run(JaxApplication.class, args);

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
