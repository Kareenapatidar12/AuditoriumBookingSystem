package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class BookingForm_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write('\n');

    String name = (String) session.getAttribute("username");
    String email = (String) session.getAttribute("email");

    if (name == null || email == null) {
        response.sendRedirect("Login.jsp");
        return;
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <title>Auditorium Booking Form</title>\n");
      out.write("        <link href=\"css/form.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <script>\n");
      out.write("            function calculateAmount() {\n");
      out.write("            let slot = document.getElementById(\"timeSlot\").value;\n");
      out.write("            let amountField = document.getElementById(\"amount\");\n");
      out.write("            let price = 0;\n");
      out.write("            if (slot === \"Morning (9 AM - 12 PM)\")\n");
      out.write("                    price = 4000;\n");
      out.write("            else if (slot === \"Afternoon (1 PM - 4 PM)\")\n");
      out.write("                    price = 3500;\n");
      out.write("            else if (slot === \"Evening (5 PM - 8 PM)\")\n");
      out.write("                    price = 5000;\n");
      out.write("            amountField.value = price;\n");
      out.write("            }\n");
      out.write("        </script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h2>🎫 Auditorium Booking</h2>\n");
      out.write("            <form action=\"BookConfirm.jsp\" method=\"post\">\n");
      out.write("                <label>Name:</label>\n");
      out.write("                <input type=\"text\"name=\"name\"value=\"");
      out.print(name);
      out.write("\"readonly>\n");
      out.write("                <label>Email:</label>\n");
      out.write("                <input type=\"email\" name=\"email\"value=\"");
      out.print(email);
      out.write("\"readonly>\n");
      out.write("                <label>Phone:</label>\n");
      out.write("                <input type=\"text\"name=\"phone\"required>\n");
      out.write("                <label>Event Name:</label>\n");
      out.write("                <select name=\"eventName\" required>\n");
      out.write("                    <option value=\"\">-- Select Event Type --</option>\n");
      out.write("                    <option>Seminar</option>\n");
      out.write("                    <option>Workshop</option>\n");
      out.write("                    <option>Conference</option>\n");
      out.write("                    <option>Guest Lecture</option>\n");
      out.write("                    <option>Training Program</option>\n");
      out.write("                    <option>Cultural Program</option>\n");
      out.write("                    <option>Annual Function</option>\n");
      out.write("                    <option>Fresher Party</option>\n");
      out.write("                    <option>Farewell Party</option>\n");
      out.write("                    <option>Award Ceremony</option>\n");
      out.write("                    <option>Other</option>\n");
      out.write("                </select>\n");
      out.write("                <label>Date:</label>\n");
      out.write("                <input type=\"date\"name=\"date\" min=\"");
      out.print(java.time.LocalDate.now());
      out.write("\"required>\n");
      out.write("                <label>Time Slot:</label>\n");
      out.write("                <select id=\"timeSlot\"name=\"timeSlot\" onchange=\"calculateAmount()\"required>\n");
      out.write("                    <option value=\"\">-- Select --</option>\n");
      out.write("                    <option value=\"Morning (9 AM - 12 PM)\">Morning (9 AM - 12 PM)</option>\n");
      out.write("\n");
      out.write("                    <option value=\"Afternoon (1 PM - 4 PM)\"> Afternoon (1 PM - 4 PM)</option>\n");
      out.write("\n");
      out.write("                    <option value=\"Evening (5 PM - 8 PM)\">Evening (5 PM - 8 PM)</option>\n");
      out.write("                </select>\n");
      out.write("                <label>Amount (₹):</label>\n");
      out.write("                <input type=\"text\" id=\"amount\"name=\"amount\"readonly>\n");
      out.write("                <button type=\"submit\">Book Now</button>\n");
      out.write("            </form>\n");
      out.write("            <a href=\"Home.jsp\" class=\"link\">\n");
      out.write("                Back to Home\n");
      out.write("            </a>\n");
      out.write("        </div>\n");
      out.write("    </body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
