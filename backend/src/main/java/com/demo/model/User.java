package com.demo.model;

public class User {
     private String id;
     private String firstName;
     private String lastName;
     private String email;
     private Role role;
     private Status status;

     public enum Role {
          CLIENT, ADMIN
     }

     public enum Status {
          A, I
     }

     public User() {
     }

     public User(String id, String firstName, String lastName, String email, Role role, Status status) {
          this.id = id;
          this.firstName = firstName;
          this.lastName = lastName;
          this.email = email;
          this.role = role;
          this.status = status;
     }

     public String getId() {
          return id;
     }

     public void setId(String id) {
          this.id = id;
     }

     public String getFirstName() {
          return firstName;
     }

     public void setFirstName(String firstName) {
          this.firstName = firstName;
     }

     public String getLastName() {
          return lastName;
     }

     public void setLastName(String lastName) {
          this.lastName = lastName;
     }

     public String getEmail() {
          return email;
     }

     public void setEmail(String email) {
          this.email = email;
     }

     public Role getRole() {
          return role;
     }

     public void setRole(Role role) {
          this.role = role;
     }

     public Status getStatus() {
          return status;
     }

     public void setStatus(Status status) {
          this.status = status;
     }
}
