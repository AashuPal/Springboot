package in.aashu.entity;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @Column(name="Student_id")
    private int id;
    @Column(name="Student_Name")
    private String name;
    @Column(name = "Gender")
    private String gender;
    @Column(name="Student_Rank")
    private Long rank;


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", rank=" + rank +
                '}';
    }

    public Student() {
    }

    public Student(int id, String name, String gender, Long rank) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.rank = rank;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Long getRank() {
        return rank;
    }

    public void setRank(Long rank) {
        this.rank = rank;
    }
}
