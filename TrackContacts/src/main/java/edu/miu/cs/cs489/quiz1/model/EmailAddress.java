package edu.miu.cs.cs489.quiz1.model;

public class EmailAddress {
    private String address;
    private String label;

    public EmailAddress() {}

    public EmailAddress(String address, String label) {
        this.address = address;
        this.label = label;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String toJson() {
        return String.format("{\"address\": \"%s\", \"label\": \"%s\"}", address, label);
    }
}
