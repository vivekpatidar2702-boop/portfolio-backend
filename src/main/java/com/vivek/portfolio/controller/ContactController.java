package com.vivek.portfolio.controller;

import java.util.List;

import com.vivek.portfolio.Contact;
import com.vivek.portfolio.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*")
public class ContactController {

    private final ContactRepository repository;

    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return repository.save(contact);
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }
    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Integer id, @RequestBody Contact newContact) {

        Contact contact = repository.findById(id).orElseThrow();

        contact.setName(newContact.getName());
        contact.setEmail(newContact.getEmail());
        contact.setMessage(newContact.getMessage());

        return repository.save(contact);
    }
}