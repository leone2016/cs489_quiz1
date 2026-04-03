package edu.miu.cs.cs489.quiz1.dto;

import java.util.List;

public class ContactDto {
    private String firstName;
    private String lastName;
    private String company;
    private String jobTitle;
    private List<PhoneDto> phoneNumbers;
    private List<EmailDto> emailAddresses;

    public ContactDto(String firstName, String lastName, String company, String jobTitle, List<PhoneDto> phoneNumbers, List<EmailDto> emailAddresses) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.company = company;
        this.jobTitle = jobTitle;
        this.phoneNumbers = phoneNumbers;
        this.emailAddresses = emailAddresses;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public List<PhoneDto> getPhoneNumbers() { return phoneNumbers; }
    public void setPhoneNumbers(List<PhoneDto> phoneNumbers) { this.phoneNumbers = phoneNumbers; }
    public List<EmailDto> getEmailAddresses() { return emailAddresses; }
    public void setEmailAddresses(List<EmailDto> emailAddresses) { this.emailAddresses = emailAddresses; }


    @Override
    public String toString() {
        return "ContactDto{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", company='" + company + '\'' +
                ", jobTitle='" + jobTitle + '\'' +
                ", phoneNumbers=" + phoneNumbers +
                ", emailAddresses=" + emailAddresses +
                '}';
    }
}
