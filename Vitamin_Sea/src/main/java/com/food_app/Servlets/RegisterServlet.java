package com.food_app.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;

import com.food_app.Models.User;
import com.food_app.DAO.UserDAO;
import com.food_app.DAOImpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Set content type
        resp.setContentType("text/html");

        // Retrieve form parameters
        int userId = Integer.parseInt(req.getParameter("userId"));
        String name = req.getParameter("name");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String phoneNumber = req.getParameter("phoneNumber");
        String address = req.getParameter("address");
        String role = req.getParameter("role");

        // Current timestamp for createDate and lastLoginDate
        Timestamp now = new Timestamp(System.currentTimeMillis());

        // Create User object
        User user = new User(userId, name, username, password, email, phoneNumber, address, role, now, now);

        // Use DAO to insert user
        UserDAO userDAO = new UserDAOImpl();
        userDAO.addUser(user);  // It already prints the result in the implementation

        // Respond to client
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Hi " + name + ", your registration was submitted.</h2>");
        out.println("<p><a href='login.html'>Go to Login</a></p>");
        out.println("</body></html>");
    }
}

