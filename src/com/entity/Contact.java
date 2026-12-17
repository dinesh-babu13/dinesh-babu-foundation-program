package com.entity;

public class Contact {
    private long id;
    private String primaryEmail;
    private String primaryNumber;
    private String secondaryEmail;
    private String secondaryNumber;
    public String getSecondaryEmail() {
        return secondaryEmail;
    }

    public void setSecondaryEmail(String secondaryEmail) {
        this.secondaryEmail = secondaryEmail;
    }

    public String getSecondaryNumber() {
        return secondaryNumber;
    }

    public void setSecondaryNumber(String secondaryNumber) {
        this.secondaryNumber = secondaryNumber;
    }


    public Contact() {
    }

    public Contact(long id, String primaryEmail, String primaryNumber) {
        this.id = id;
        this.primaryEmail = primaryEmail;
        this.primaryNumber = primaryNumber;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPrimaryEmail() {
        return primaryEmail;
    }

    public void setPrimaryEmail(String primaryEmail) {
        this.primaryEmail = primaryEmail;
    }

    public String getPrimaryNumber() {
        return primaryNumber;
    }

    public void setPrimaryNumber(String primaryNumber) {
        this.primaryNumber = primaryNumber;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "id=" + id +
                ", primaryEmail='" + primaryEmail + '\'' +
                ", primaryNumber='" + primaryNumber + '\'' +
                '}';
    }
}
