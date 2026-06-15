package com.hospital.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.hospital.facade.HospitalServiceFacade;
import com.hospital.model.Utilisateur;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final HospitalServiceFacade facade = HospitalServiceFacade.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Utilisateur utilisateur = facade.inscrireUtilisateur(
                request.getParameter("role"),
                request.getParameter("nom"),
                request.getParameter("email"),
                request.getParameter("login"),
                request.getParameter("password"),
                request.getParameter("detail"));
        request.getSession().setAttribute("currentUser", utilisateur);
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
