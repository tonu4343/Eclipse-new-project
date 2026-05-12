package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/KukuServlet")
public class KukuServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        pw.println("<html><head><title>kuku</title></head>");
        
        pw.println("<body>");
        for(int i=1;i<=9;i++) {
        	for(int j=1;j<=9;j++) {
        		int ans=i*j;
        		pw.println(i+"*"+j+"="+ans+"<br>");
        	}
        }
        pw.println("</body></html>");
        pw.close();
    }
}