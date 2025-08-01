package in.aashu;

import in.aashu.entity.Student;
import in.aashu.entity.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class DataJpaApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(DataJpaApplication.class, args);
        StudentRepository bean = context.getBean(StudentRepository.class);
//        Student s = new Student();
//        s.setId(101);
//        s.setName("Ram");
//        s.setGender("Male");
//        s.setRank(56357l);
//        s.setCourse("B.Tech");


        Student s1=new Student(102,"Syam","B.Tech","Male",4566l);
        Student s2=new Student(103,"Rahul","BA","Male",4568l);
        Student s3=new Student(104,"Kapil","B.Tech","Male",4586l);
        Student s4=new Student(105,"Payal","B.Pharm","Female",7566l);
        Student s5=new Student(106,"Nandani","B.Tech","Female",9566l);
        Student s6=new Student(107,"Ravi","Bsc","Male",2566l);
        Student s7=new Student(108,"Norangi","B.Tech","Male",4266l);
        List<Student> list = Arrays.asList(s1, s2, s3, s4, s5, s6, s7);
        bean.saveAll(list);
        System.out.println("Data inserted successfully");
        Iterable<Student> all = bean.findAll();
        all.forEach(System.out::println);


    }

}
