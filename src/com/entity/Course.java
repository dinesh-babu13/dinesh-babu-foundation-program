package com.entity;

public class Course {
    private long id;
    private String name;
    private double fee;
    private Instructor instructor;
    private Departement departement;

    public Course() {
    }

    public Course(long id, String name, double fee, Instructor instructor, Departement departement) {
        this.id = id;
        this.name = name;
        this.fee = fee;
        this.instructor = instructor;
        this.departement = departement;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", fee=" + fee +
                ", instructor=" + instructor +
                ", departement=" + departement +
                '}';
    }
}
