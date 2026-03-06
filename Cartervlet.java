import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Cartervlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException, IOException {

response.setContentType("text/html");
PrintWriter out = response.getWriter();

int laptopPrice = 50000;
int mobilePrice = 20000;
int headphonePrice = 2000;

int laptopQty = Integer.parseInt(request.getParameter("laptop"));
int mobileQty = Integer.parseInt(request.getParameter("mobile"));
int headphoneQty = Integer.parseInt(request.getParameter("headphone"));

int laptopTotal = laptopQty * laptopPrice;
int mobileTotal = mobileQty * mobilePrice;
int headphoneTotal = headphoneQty * headphonePrice;

int grandTotal = laptopTotal + mobileTotal + headphoneTotal;

out.println("<html><body>");
out.println("<h2>Shopping Bill</h2>");

out.println("<table border='1'>");
out.println("<tr><th>Product</th><th>Total Price</th></tr>");

out.println("<tr><td>Laptop</td><td>" + laptopTotal + "</td></tr>");
out.println("<tr><td>Mobile</td><td>" + mobileTotal + "</td></tr>");
out.println("<tr><td>Headphone</td><td>" + headphoneTotal + "</td></tr>");

out.println("</table>");

out.println("<h3>Grand Total = " + grandTotal + "</h3>");

out.println("<br><a href='index.jsp'>Back to Shop</a>");

out.println("</body></html>");
}
}