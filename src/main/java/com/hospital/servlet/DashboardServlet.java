package com.hospital.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("currentUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.setAttribute("patients", facade.listerPatients());
        request.setAttribute("medecins", facade.listerMedecins());
        request.setAttribute("rendezVous", facade.listerRendezVous());
        request.setAttribute("factures", facade.listerFactures());
        request.setAttribute("utilisateurs", facade.listerUtilisateurs());
        request.setAttribute("notifications", facade.listerNotifications());
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
