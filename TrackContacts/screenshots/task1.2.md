# TrackContacts Application UML Class Diagram

```mermaid
classDiagram
    class Contact {
        -String firstName
        -String lastName
        -String company
        -String jobTitle
        -List~PhoneNumber~ phoneNumbers
        -List~EmailAddress~ emailAddresses
        +Contact(firstName, lastName, company, jobTitle)
        +getFirstName() String
        +setFirstName(String)
        +getLastName() String
        +setLastName(String)
        +getCompany() String
        +setCompany(String)
        +getJobTitle() String
        +setJobTitle(String)
        +getPhoneNumbers() List~PhoneNumber~
        +addPhoneNumber(PhoneNumber)
        +getEmailAddresses() List~EmailAddress~
        +addEmailAddress(EmailAddress)
    }

    class PhoneNumber {
        -String number
        -String label
        +PhoneNumber(number, label)
        +getNumber() String
        +setNumber(String)
        +getLabel() String
        +setLabel(String)
    }

    class EmailAddress {
        -String address
        -String label
        +EmailAddress(address, label)
        +getAddress() String
        +setAddress(String)
        +getLabel() String
        +setLabel(String)
    }

    Contact "1" *-- "0..*" PhoneNumber : contains
    Contact "1" *-- "0..*" EmailAddress : contains
```
