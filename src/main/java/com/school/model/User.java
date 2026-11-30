
package com.school.model;

public class User {
   private String userID;
   private String username;
   private String passwordHash;
   private String role;
   private Person linkedPerson;
   public User(String userID,String username,String passwordHash,String role)
   {
       this.userID=userID;
       this.username=username;
       this.passwordHash=passwordHash;
       this.role=role;
   }
   public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public String getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }
    public void setLinkedPerson(Person linkedPerson) {
    this.linkedPerson = linkedPerson;
}

public Person getLinkedPerson() {
    return linkedPerson;
}
public void displayUserDetails() {
        System.out.println("User ID: " + userID);
        System.out.println("Username: " + username);
        System.out.println("Role: " + role);
    }
}
