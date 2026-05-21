package dto;

import com.github.javafaker.Faker;

public class ContactFactory {

    public static Contact getContact(String jobTitle, String leadSource) {
        Faker faker = new Faker();
        return new Contact(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.phoneNumber().phoneNumber(),
                faker.internet().emailAddress(),
                jobTitle,
                "IT",
                leadSource,
                faker.address().streetAddress(),
                faker.lorem().sentence()
        );
    }
}
