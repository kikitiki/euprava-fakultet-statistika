package com.euprava.fakultet_service.model;

import jakarta.persistence.*;


@Entity
@Table(name = "study_programs")
public class StudyProgram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private  int durationInYears;

    @Column(nullable = false)
    private int totalEspb;

    public StudyProgram() {
    }

    public long getId() {
        return id;
    }

//    public void setId(long id) {
//        this.id = id;
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationInYears() {
        return durationInYears;
    }

    public void setDurationInYears(int durationInYears) {
        this.durationInYears = durationInYears;
    }

    public int getTotalEsp() {
        return totalEspb;
    }

    public void setTotalEsp(int totalEspb) {
        this.totalEspb = totalEspb;
    }

    public StudyProgram(String name, int durationInYears, int totalEspb) {
        this.name = name;
        this.durationInYears = durationInYears;
        this.totalEspb = totalEspb;
    }


}
