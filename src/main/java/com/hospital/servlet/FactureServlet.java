package com.hospital.servlet;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;

@WebServlet("/factures")
public class FactureServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String rendezVousId = request.getParameter("rendezVousId");
            int rdvId = rendezVousId == null || rendezVousId.trim().isEmpty() ? 0 : Integer.parseInt(rendezVousId);
            facade.ajouterFacture(
                    Integer.parseInt(request.getParameter("patientId")),
                    rdvId,
                    new BigDecimal(request.getParameter("montant")));
            request.getSession().setAttribute("message", "Facture ajoutee avec succes.");
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("error", ex.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/dashboard#factures");
    }
}
