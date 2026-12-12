package com.pm.patientservice.dto;

/*
    We use a Data Transfer Object (DTO) to carry only the specific data needed
    between layers or systems (like a client, API, controller, and service)
    without exposing internal database entities. It is a simple data container
    with no business logic.


    Key reasons to use DTOs:

    • Hide sensitive data:
        Prevent leaking fields like password hashes, internal IDs, or private flags when sending API responses.
    • Decouple layers and APIs:
        Change your database schema or internal entity structure without breaking external API contracts or UI code.
    • Send only what's needed:
        Avoid shipping bloated objects or triggering heavy lazy-loaded relationships and circular serialization errors.
    • Shape data per use case:
        Combine fields from multiple entities into one response, or restrict which fields a client can send on create vs. update.
    • Keep input validation clean:
        Apply request-specific validation rules on input DTOs instead of cluttering domain entities.

*/
public class PatientResponseDTO {

    // Properties
    private String id;
    private String name;
    private String email;
    private String address;
    private String dateOfBirth;

    // Generated getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }


}
