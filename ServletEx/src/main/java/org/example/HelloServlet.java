package org.example;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
        System.out.println("In Service");
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h1><b>Helloworld</b><h1>");
    }


}