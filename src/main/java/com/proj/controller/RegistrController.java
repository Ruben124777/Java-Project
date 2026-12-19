package com.proj.controller;

import com.proj.model.user;
import com.proj.repository.UserRepository;
import com.proj.request.UserRequest;
import com.proj.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static com.proj.enums.State.INACTIVE;

public class RegistrController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        String year = request.getParameter("year");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserRequest userRequest = new UserRequest(name, surname, Integer.parseInt(year), email, password );
        UserService userService = new UserService();

        userService.saveUser(userRequest);
    }
}
