package edu.miu.cs.cs489.quiz1;

import edu.miu.cs.cs489.quiz1.dto.ContactDto;
import edu.miu.cs.cs489.quiz1.service.ContactService;
import edu.miu.cs.cs489.quiz1.util.JsonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TrackContactsApplication implements CommandLineRunner {

    private final ContactService contactService;

    @Autowired
    public TrackContactsApplication(ContactService contactService) {
        this.contactService = contactService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TrackContactsApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Fetch sorted data wrapped in DTOs from the Service layer
        List<ContactDto> sortedContacts = contactService.getContactsSortedByLastName();

    
        // Print formatted JSON utilizing utility class
        String jsonOutput = JsonUtil.toJson(sortedContacts);
        System.out.println(jsonOutput);
    }
}

