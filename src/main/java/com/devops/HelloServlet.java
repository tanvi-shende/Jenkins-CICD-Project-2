package com.devops;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println(
            "<html><body><h1>Jenkins CI/CD Project 2</h1>" +
            "<h2>Build and Deployment Successful!</h2>" +
            "<p>Deployed using Jenkins, Maven, SonarQube, JFrog and Tomcat.</p>" +
            "</body></html>"
        );
    }
}
