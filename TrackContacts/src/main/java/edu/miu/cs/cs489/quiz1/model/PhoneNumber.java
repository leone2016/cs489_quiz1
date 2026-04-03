package edu.miu.cs.cs489.quiz1.model;

public class PhoneNumber {
    private String number;
    private String label;

    public PhoneNumber() {}

    public PhoneNumber(String number, String label) {
        this.number = number;
        this.label = label;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String toJson() {
        return String.format("{\"number\": \"%s\", \"label\": \"%s\"}", number, label);
    }
}
