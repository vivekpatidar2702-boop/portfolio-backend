package com.vivek.portfolio.repository;

import com.vivek.portfolio.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

}