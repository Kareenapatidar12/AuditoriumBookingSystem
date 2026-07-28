package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.List;
import model.Beanbooking;
import controller.Daobooking;

public final class Mybooking_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <title>My Booking</title>\n");
      out.write("        <link href=\"css/mybooking.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");

            String email = (String) session.getAttribute("email");

            List<Beanbooking> list = null;

            if (email != null) {
                list = Daobooking.myBooking(email);
            }
      out.write("\n");
      out.write("        <h2>My Booking Details</h2>\n");
      out.write("        <div class=\"table-container\">\n");
      out.write("            <table>\n");
      out.write("                <tr>\n");
      out.write("                    <th>Event</th>\n");
      out.write("                    <th>Date</th>\n");
      out.write("                    <th>Time Slot</th>\n");
      out.write("                    <th>Amount</th>\n");
      out.write("                    <th>Status</th>\n");
      out.write("                </tr>\n");
      out.write("                ");

                    if (list != null && !list.isEmpty()) {
                        for (Beanbooking b : list) {
                
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td>");
      out.print( b.getEventName());
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( b.getDate());
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( b.getTimeSlot());
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( (int) b.getAmount());
      out.write("</td>\n");
      out.write("                    <td>\n");
      out.write("                        ");

                            String status = b.getStatus();
                            if ("Pending".equalsIgnoreCase(status)) {
                        
      out.write("\n");
      out.write("                        <span class=\"pending\">Your booking request has been submitted successfully.\n");
      out.write("                            <br>\n");
      out.write("                            Please wait for approval.\n");
      out.write("                        </span>\n");
      out.write("                        ");

                        } else if ("Approved".equalsIgnoreCase(status)) {
                        
      out.write("\n");
      out.write("                        <span class=\"approved\">Congratulations! Your booking has been confirmed successfully</span>\n");
      out.write("                        ");
 } else {
      out.write("\n");
      out.write("                        <span class=\"rejected\">\n");
      out.write("                            Sorry! Your booking request has been rejected.\n");
      out.write("                        </span>\n");
      out.write("                        ");

                            }
                        
      out.write("\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                ");

                    }

                } else {
                
      out.write("\n");
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td colspan=\"5\" class=\"no-booking\">\n");
      out.write("                        You have not made any auditorium booking yet.\n");
      out.write("                        <br>\n");
      out.write("                        Please book an auditorium first.\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                ");

                    }
                
      out.write("\n");
      out.write("            </table>\n");
      out.write("             <a href=\"Home.jsp\" class=\"link\">← Back to Home</a>\n");
      out.write("        </div>\n");
      out.write("\n");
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
