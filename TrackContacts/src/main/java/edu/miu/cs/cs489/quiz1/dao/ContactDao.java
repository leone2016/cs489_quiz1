package edu.miu.cs.cs489.quiz1.dao;

import edu.miu.cs.cs489.quiz1.model.Contact;
import edu.miu.cs.cs489.quiz1.model.EmailAddress;
import edu.miu.cs.cs489.quiz1.model.PhoneNumber;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ContactDao {
    private final List<Contact> dataBase = new ArrayList<>();

    public ContactDao() {
        // Initialize mock database
        Contact contact1 = new Contact("David", "Sanger", "Argos LLC", "Sales Manager");
        contact1.addPhoneNumber(new PhoneNumber("240-133-0011", "Home"));
        contact1.addPhoneNumber(new PhoneNumber("240-112-0123", "Mobile"));
        contact1.addEmailAddress(new EmailAddress("dave.sang@gmail.com", "Home"));
        contact1.addEmailAddress(new EmailAddress("dsanger@argos.com", "Work"));

        Contact contact2 = new Contact("Carlos", "Jimenez", "Zappos", "Director");

        Contact contact3 = new Contact("Ali", "Gafar", "BMI Services", "HR Manager");
        contact3.addPhoneNumber(new PhoneNumber("412-116-9988", "Work"));
        contact3.addEmailAddress(new EmailAddress("ali@bmi.com", "Work"));

        dataBase.add(contact1);
        dataBase.add(contact2);
        dataBase.add(contact3);
    }

    public List<Contact> findAll() {
        return new ArrayList<>(dataBase);
    }
}
