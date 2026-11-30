
package com.school.service;
import com.school.model.User;
public class AuthService {
   public User login(String username, String password)
   {
     if (username == null || username.trim().isEmpty()) {
    System.out.println("Username cannot be empty!");
    return null;
}

if (password == null || password.isEmpty()) {
    System.out.println("Password cannot be empty!");
    return null;
}  
// Database lookup 
return null;
   }
    
   public void logout() {
    System.out.println("User logged out successfully!");
}
   public boolean hasRole(User user, String requiredRole) {

    if (user == null || user.getRole() == null ||
        requiredRole == null || requiredRole.trim().isEmpty()) {
        return false;
    }

    return user.getRole().equalsIgnoreCase(requiredRole);
}
}
