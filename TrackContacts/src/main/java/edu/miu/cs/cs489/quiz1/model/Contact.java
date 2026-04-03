package edu.miu.cs.cs489.quiz1.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Contact {
    private String firstName;
    private String lastName;
    private String company;
    private String jobTitle;
    private List<PhoneNumber> phoneNumbers;
    private List<EmailAddress> emailAddresses;

    public Contact() {
        this.phoneNumbers = new ArrayList<>();
        this.emailAddresses = new ArrayList<>();
    }

    public Contact(String firstName, String lastName, String company, String jobTitle) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.company = company;
        this.jobTitle = jobTitle;
        this.phoneNumbers = new ArrayList<>();
        this.emailAddresses = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void addPhoneNumber(PhoneNumber phoneNumber) {
        if (phoneNumber != null) {
            this.phoneNumbers.add(phoneNumber);
        }
    }

    public List<EmailAddress> getEmailAddresses() {
        return emailAddresses;
    }

    public void addEmailAddress(EmailAddress emailAddress) {
        if (emailAddress != null) {
            this.emailAddresses.add(emailAddress);
        }
    }

    public String toJson() {
        String phoneJson = "[]";
        if (!phoneNumbers.isEmpty()) {
            phoneJson = "[" + phoneNumbers.stream().map(PhoneNumber::toJson).collect(Collectors.joining(", ")) + "]";
        }

        String emailJson = "[]";
        if (!emailAddresses.isEmpty()) {
            emailJson = "[" + emailAddresses.stream().map(EmailAddress::toJson).collect(Collectors.joining(", ")) + "]";
        }

        return String.format("{\"firstName\": \"%s\", \"lastName\": \"%s\", \"company\": \"%s\", \"jobTitle\": \"%s\", \"phoneNumbers\": %s, \"emailAddresses\": %s}",
                firstName, lastName, company, jobTitle, phoneJson, emailJson);
    }
}
