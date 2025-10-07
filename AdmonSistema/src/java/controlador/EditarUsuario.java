/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import modelo.Usuario;
import modelo.UsuarioDAO;

/**
 *
 * @author USUARIO
 */
public class EditarUsuario extends HttpServlet {

    int id;
    String identificacion;
    String nombre;
    String apellido;
    String email;
    String usuario;
    String clave;
    int idperfil;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        id = Integer.parseInt(request.getParameter("cidd"));
        identificacion = new String(request.getParameter("cid").getBytes("ISO-8859-1"), "UTF-8");
        nombre = new String(request.getParameter("cnombre").getBytes("ISO-8859-1"), "UTF-8");
        apellido = new String(request.getParameter("capellido").getBytes("ISO-8859-1"), "UTF-8");
        email = new String(request.getParameter("cmail").getBytes("ISO-8859-1"), "UTF-8");
        usuario = new String(request.getParameter("cusuario").getBytes("ISO-8859-1"), "UTF-8");
        clave = new String(request.getParameter("cclave").getBytes("ISO-8859-1"), "UTF-8");
        idperfil = Integer.parseInt(request.getParameter("cperfil"));

        Usuario a = new Usuario();
        a.setIddato(id);
        a.setIdentificacion(identificacion);
        a.setNombre(nombre);
        a.setApellido(apellido);
        a.setEmail(email);
        a.setUsuario(usuario);
        a.setClave(clave);
        a.setIdperfil(idperfil);

        UsuarioDAO udao = new UsuarioDAO();
        int status = udao.actualizarUsuarios(a);

        if (status > 0) {
            response.sendRedirect("listaUsuarios.jsp");
        }

    }

}
