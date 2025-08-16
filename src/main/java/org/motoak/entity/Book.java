package org.motoak.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        private String title;
        private String author;
        private int publishYear;

        // JPA requires a no-args constructor
        public Book() {}

        // Optional convenience constructor
        public Book(String title, String author, int publishYear) {
                this.title = title;
                this.author = author;
                this.publishYear = publishYear;
        }

        // Getters & setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }

        public int getPublishYear() { return publishYear; }
        public void setPublishYear(int publishYear) { this.publishYear = publishYear; }
}
