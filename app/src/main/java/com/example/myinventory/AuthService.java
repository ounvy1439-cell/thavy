package com.example.myinventory;

public class AuthService {

    // មុខងារសម្រាប់ឆែកមើល Username/Password
    public String login(String email, String password) {

        // ឧទាហរណ៍៖ Admin (អាចលុបទំនិញបាន)
        if (email.equals("admin") && password.equals("123")) {
            return "ADMIN";
        }
        // ឧទាហរណ៍៖ Staff (គ្រាន់តែលក់បាន)
        else if (email.equals("staff") && password.equals("123")) {
            return "STAFF";
        }

        // បើខុស
        return "INVALID";
    }
}