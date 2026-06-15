package com.hospital.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;

@WebServlet("/paiements")
public class PaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String message = facade.payerFacture(
                    Integer.parseInt(request.getParameter("factureId")),
                    request.getParameter("modePaiement"));
            request.getSession().setAttribute("message", message);
        } catch (RuntimeException ex) {
            request.getSession().setAttribute("error", ex.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
