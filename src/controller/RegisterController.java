package controller;

import model.UserDAO;

public class RegisterController {
    private final UserDAO userDAO;

    public RegisterController() {
        this.userDAO = new UserDAO();
    }

    public boolean register(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        return userDAO.register(username.trim(), password);
    }
}
