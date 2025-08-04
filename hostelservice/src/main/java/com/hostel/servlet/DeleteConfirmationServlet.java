package com.hostel.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DeleteConfirmationServlet")
public class DeleteConfirmationServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int visitorId = Integer.parseInt(request.getParameter("visitorId"));

        request.setAttribute("visitorId", visitorId);
        request.getRequestDispatcher("deleteConfirmation.jsp").forward(request, response);
    }
}
