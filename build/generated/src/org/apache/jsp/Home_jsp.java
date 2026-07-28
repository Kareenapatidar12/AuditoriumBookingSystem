package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Home_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    // Get username from session
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("Login.jsp"); // Redirect if not logged in
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <title>Auditorium Booking</title>\n");
      out.write("        <link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <header>\n");
      out.write("            <h1>AUDITORIUM BOOKING</h1>\n");
      out.write("            <nav>\n");
      out.write("                <a href=\"home\">Home</a>\n");
      out.write("                <a href=\"about\">About</a>\n");
      out.write("                <a href=\"contact\">Contact</a>\n");
      out.write("                <a href=\"mybook\"> My Booking</a>\n");
      out.write("                <a href=\"logout\">logout</a>\n");
      out.write("                <span> Welcome, ");
      out.print( username);
      out.write("</span> <!-- Display name -->\n");
      out.write("            </nav>\n");
      out.write("        </header>\n");
      out.write("        <div class=\"hero\">\n");
      out.write("            <img src=\"image/auditorium.png\" alt=\"\"/>\n");
      out.write("            <div class=\"overlay\">\n");
      out.write("                <h1>Auditorium Booking System</h1>\n");
      out.write("                <p>Book your seats for an amazing event</p>\n");
      out.write("                <button onclick=\"location.href = 'BookingForm.jsp'\">Book Now</button>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"features\">\n");
      out.write("            <div class=\"feature-box\">\n");
      out.write("                <img src=\"image/Comfortable Seating.png\" alt=\"Comfortable Seating\">\n");
      out.write("                <h3>Comfortable Seating</h3>\n");
      out.write("                <p>Comfortable seating for all attendees</p>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"feature-box\">\n");
      out.write("                <img src=\"image/sound.png\" alt=\"Sound System\">\n");
      out.write("                <h3>State-of-the-art Sound System</h3>\n");
      out.write("                <p>High-quality sound system for clear audio</p>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"feature-box\">\n");
      out.write("                <img src=\"image/spacious.png\" alt=\"Spacious Venue\">\n");
      out.write("                <h3>Spacious Venue</h3>\n");
      out.write("                <p>Ample space for large events</p>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("        <footer>\n");
      out.write("            &copy; 2025 Auditorium Booking System\n");
      out.write("        </footer>\n");
      out.write("        <a href=\"Admin.jsp\">Admin</a>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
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
