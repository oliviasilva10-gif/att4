package com.oliviamaria.att4.servlets;

import java.io.IOException;
import com.oliviamaria.att4.model.Usuario;
import com.oliviamaria.att4.model.UsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet{
private static final UsuarioService service = new UsuarioService();
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
    String nome = req.getParameter("nome");
    String email = req.getParameter("email");
    Usuario novoUsuario = service.cadastrar(nome,email);
    req.setAttribute(email, novoUsuario);
    req.getRequestDispatcher("/listar.jsp")
    .forward(req, resp);
}
}
