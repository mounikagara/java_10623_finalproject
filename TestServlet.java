package tmf.FinalFroject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/TestServlet")
public class TestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public TestServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("this is servlet program"); 
		String op=request.getParameter("op");
		int result=0;
		if(null != op && op.equals("add")) {
			result=(Integer.parseInt(request.getParameter("num1"))+Integer.parseInt(request.getParameter("num2")));
		}
		else {
			System.out.println(request.getParameter("num1"));
			System.out.println(request.getParameter("num2"));	
		}
		response.getWriter().append("<!DOCTYPE html>\r\n"
				+ "<html>\r\n"
				+ "<head>\r\n"
				+ "<meta charset=\"UTF-8\">\r\n"
				+ "<title>HireADriver Project</title>\r\n"
				+ "</head>\r\n"
				+ "<body>\r\n"
				+ "<p>Start a HireADriver Project</p>\r\n"
				+ "<form action=\"http://localhost:8082/HireADriver/TestServlet\" method=\"get\">\r\n"
				+ "	num1: <input name=\"num1\" type=\"text\"/>\r\n"
				+ "	num2: <input name=\"num2\" type=\"text\"/>\r\n"
				+ "	op: <input name=\"op\" type=\"text\"/>\r\n"
				+ "	<select name=\"op\">\r\n"
				+ "            <option value=\"add\">Add</option>\r\n"
				+ "            <option value=\"subtract\">Subtract</option>\r\n"
				+ "            <option value=\"multiply\">Multiply</option>\r\n"
				+ "            <option value=\"divide\">Divide</option>\r\n"
				+ "        </select><br>\r\n"
				+ "	<input type=\"submit\"/>\r\n"
				+ "	<input type= Result is: result/>\r\n"
				+ "</form>\r\n"
				+ "</body>\r\n"
				+ "</html>");
				
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}
}
