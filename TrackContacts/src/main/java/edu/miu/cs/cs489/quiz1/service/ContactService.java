package edu.miu.cs.cs489.quiz1.service;

import edu.miu.cs.cs489.quiz1.dao.ContactDao;
import edu.miu.cs.cs489.quiz1.dto.ContactDto;
import edu.miu.cs.cs489.quiz1.dto.EmailDto;
import edu.miu.cs.cs489.quiz1.dto.PhoneDto;
import edu.miu.cs.cs489.quiz1.model.Contact;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactService {

    private final ContactDao contactDao;

    public ContactService(ContactDao contactDao) {
        this.contactDao = contactDao;
    }

    public List<ContactDto> getContactsSortedByLastName() {
        return contactDao.findAll().stream()
                .sorted(Comparator.comparing(Contact::getLastName))
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private ContactDto mapToDto(Contact contact) {
        List<PhoneDto> phoneDtos = contact.getPhoneNumbers().stream()
                .map(p -> new PhoneDto(p.getNumber(), p.getLabel()))
                .collect(Collectors.toList());

        List<EmailDto> emailDtos = contact.getEmailAddresses().stream()
                .map(e -> new EmailDto(e.getAddress(), e.getLabel()))
                .collect(Collectors.toList());

        return new ContactDto(
                contact.getFirstName(),
                contact.getLastName(),
                contact.getCompany(),
                contact.getJobTitle(),
                phoneDtos,
                emailDtos
        );
    }
}
