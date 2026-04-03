package edu.miu.cs.cs489.quiz1.util;

import edu.miu.cs.cs489.quiz1.dto.ContactDto;
import edu.miu.cs.cs489.quiz1.dto.EmailDto;
import edu.miu.cs.cs489.quiz1.dto.PhoneDto;
import java.util.List;
import java.util.stream.Collectors;

public class JsonUtil {

    public static String toJson(List<ContactDto> contacts) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < contacts.size(); i++) {
            sb.append("  ").append(contactToJson(contacts.get(i)));
            if (i < contacts.size() - 1) {
                sb.append(",\n");
            } else {
                sb.append("\n");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private static String contactToJson(ContactDto contact) {
        String phoneJson = "[]";
        if (contact.getPhoneNumbers() != null && !contact.getPhoneNumbers().isEmpty()) {
            phoneJson = "[" + contact.getPhoneNumbers().stream()
                    .map(JsonUtil::phoneToJson)
                    .collect(Collectors.joining(", ")) + "]";
        }

        String emailJson = "[]";
        if (contact.getEmailAddresses() != null && !contact.getEmailAddresses().isEmpty()) {
            emailJson = "[" + contact.getEmailAddresses().stream()
                    .map(JsonUtil::emailToJson)
                    .collect(Collectors.joining(", ")) + "]";
        }

        return String.format("{\"firstName\": \"%s\", \"lastName\": \"%s\", \"company\": \"%s\", \"jobTitle\": \"%s\", \"phoneNumbers\": %s, \"emailAddresses\": %s}",
                contact.getFirstName(), contact.getLastName(), contact.getCompany(), contact.getJobTitle(), phoneJson, emailJson);
    }

    private static String phoneToJson(PhoneDto phone) {
        return String.format("{\"number\": \"%s\", \"label\": \"%s\"}", phone.getNumber(), phone.getLabel());
    }

    private static String emailToJson(EmailDto email) {
        return String.format("{\"address\": \"%s\", \"label\": \"%s\"}", email.getAddress(), email.getLabel());
    }
}
