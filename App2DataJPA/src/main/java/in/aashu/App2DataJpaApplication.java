package in.aashu;

import in.aashu.entity.Student;
import in.aashu.entity.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class App2DataJpaApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext applicationContext = SpringApplication.run(App2DataJpaApplication.class, args);
        StudentRepository studentrepo = applicationContext.getBean(StudentRepository.class);

//        Student s = new Student();
//        s.setId(102);
//        s.setName("Pinki");
//        s.setRank(12343l);
//        s.setGender("Female");
//        studentrepo.save(s);
//        System.out.println("Data inserted successfully");

        Student s1 = new Student(2,"Khusi", "Female", 2535l);
        Student s2 = new Student(3,"Ram", "Male", 2135l);
        Student s3 = new Student(4,"Syam", "Male", 1335l);
        Student s4 = new Student(7,"Abhi", "Male", 6335l);
        Student s5 = new Student(8,"Payal", "Female", 8385l);

        List<Student> list = Arrays.asList(s1, s2, s3, s4, s5);
        studentrepo.saveAll(list);


        Iterable<Student> findAll = studentrepo.findAll();

        // findAll.forEach(System.out::println);

        findAll.forEach(s -> System.out.println(s));


    }


}
