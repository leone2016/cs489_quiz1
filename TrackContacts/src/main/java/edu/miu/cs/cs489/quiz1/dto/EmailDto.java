package edu.miu.cs.cs489.quiz1.dto;

public class EmailDto {
    private String address;
    private String label;

    public EmailDto(String address, String label) {
        this.address = address;
        this.label = label;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
}
