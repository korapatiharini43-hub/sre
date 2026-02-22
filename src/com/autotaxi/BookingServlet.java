package com.autotaxi;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class BookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String pickup = request.getParameter("pickup");
        String destination = request.getParameter("destination");
        String contact = request.getParameter("contact");

        // Simple confirmation output
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        out.println("<html><body style='font-family:Arial;text-align:center;'>");
        out.println("<h2>Booking Confirmed!</h2>");
        out.println("<p>Thank you, " + name + ".</p>");
        out.println("<p>Your taxi from <b>" + pickup + "</b> to <b>" + destination + "</b> is being arranged.</p>");
        out.println("<p>We'll contact you at " + contact + ".</p>");
        out.println("<a href='index.html'>Home</a>");
        out.println("</body></html>");
    }
}