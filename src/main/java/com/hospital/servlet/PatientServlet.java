package com.hospital.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;

@WebServlet("/patients")
public class PatientServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            facade.ajouterPatient(
                    request.getParameter("nom"),
                    request.getParameter("prenom"),
                    request.getParameter("email"),
                    request.getParameter("telephone"),
                    Integer.parseInt(request.getParameter("age")),
                    request.getParameter("adresse"));
            request.getSession().setAttribute("message", "Patient ajoute avec succes.");
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("error", ex.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
