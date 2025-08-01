package in.aashu.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table (name="Student_Table")
public class Student {
    @Id
    @Column(name = "Student_Id")
   private Integer id;
    @Column(name = "Student_Name")
   private String name;
    @Column(name = "Student_Course")
   private String course;
    @Column(name="Student_Gender")
   private String gender;
    @Column(name = "Student_Rank")
   private Long rank;

    public Student(Integer id, String name, String course, String gender, Long rank) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.gender = gender;
        this.rank = rank;
    }

    public Student() {
    }
}
