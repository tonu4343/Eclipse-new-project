package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServletWorld extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // HTMLとして出力
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        pw.println("<html>");
        pw.println("<head><title>Servlet</title></head>");
        pw.println("<body>");
        pw.println("<h1>Hello Servlet World!!</h1>");
        pw.println("</body>");
        pw.println("</html>");

        pw.close();
    }
}