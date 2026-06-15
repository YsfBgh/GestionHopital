package com.hospital.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;

@WebServlet("/rendez-vous")
public class RendezVousServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String action = request.getParameter("action");
            if ("cancel".equals(action)) {
                facade.annulerRendezVous(Integer.parseInt(request.getParameter("id")));
                request.getSession().setAttribute("message", "Rendez-vous annule.");
            } else {
                facade.ajouterRendezVous(
                        Integer.parseInt(request.getParameter("patientId")),
                        Integer.parseInt(request.getParameter("medecinId")),
                        LocalDateTime.parse(request.getParameter("dateHeure")),
                        request.getParameter("motif"),
                        new BigDecimal(request.getParameter("montant")));
                request.getSession().setAttribute("message", "Rendez-vous ajoute et notification envoyee.");
            }
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("error", ex.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
