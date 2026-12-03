package servlet;

import java.io.IOException;

import dao.DAOFactory;
import entidades.Sucursales;
import interfaces.SucursalInterface;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



/**
 * Servlet implementation class SucursalServlet
 */

public class SucursalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SucursalServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface sucursalInterface = dao.getSucursal();

        request.setAttribute("sucursales", sucursalInterface.listar());
        request.getRequestDispatcher("sucursales.jsp").forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
        String region = request.getParameter("region");
        String provincia = request.getParameter("provincia");
        String distrito = request.getParameter("distrito");
        String direccion = request.getParameter("direccion");
        String gerente = request.getParameter("gerente");
        String dni = request.getParameter("dni");
        boolean estado = Boolean.parseBoolean(request.getParameter("estado"));

        if (nombre == null || nombre.trim().isEmpty() ||
            region == null || region.trim().isEmpty() ||
            provincia == null || provincia.trim().isEmpty() ||
            distrito == null || distrito.trim().isEmpty() ||
            direccion == null || direccion.trim().isEmpty() ||
            gerente == null || gerente.trim().isEmpty() ||
            dni == null || dni.trim().isEmpty()) {

            request.setAttribute("mensaje", "Todos los campos son obligatorios");
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
            return;
        }

        if (!dni.matches("[0-9]{8}")) {

            request.setAttribute("mensaje", "El DNI debe tener 8 digitos");
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
            return;
        }

        Sucursales sucursal = new Sucursales(0, nombre, region, provincia, distrito, direccion, null, gerente, dni, estado);

        DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface sucursalInterface = dao.getSucursal();

        int resultado = sucursalInterface.registrar(sucursal);

        if (resultado == 1) {
            //listar
            request.setAttribute("sucursales", sucursalInterface.listar());
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
        } else {
            //mensaje de error
            request.setAttribute("mensaje", "Error al registrar la sucursal");
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
        }
    }
}

