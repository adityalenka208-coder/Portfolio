
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PortfolioServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Aditya lenka Portfolio</title>");
        out.println("</head>");

        out.println("<body style='font-family:Arial;'>");

        // ===== HEADER =====
        out.println("<center>");
        out.println("<img src='https://via.placeholder.com/120'>");
        out.println("<h1>Aditya lenka</h1>");
        out.println("<h3>Java Servlet & Web Developer</h3>");
        out.println("<p>Email: adityalenka208@gmail.com</p>");
        out.println("</center><hr>");

        // ===== NAVBAR =====
        out.println("<center>");
        out.println("<a href='#about'>About</a> | ");
        out.println("<a href='#skills'>Skills</a> | ");
        out.println("<a href='#projects'>Projects</a> | ");
        out.println("<a href='#contact'>Contact</a>");
        out.println("</center><hr>");

        // ===== ABOUT =====
        out.println("<section id='about'>");
        out.println("<h2>About Me</h2>");
        out.println("<p>");
        out.println("Hello! I am Aditya lenka, a Computer Science student ");
        out.println("passionate about Java programming and Web Development. ");
        out.println("I am currently learning Servlets, JSP, Cloud Computing ");
        out.println("and building dynamic web applications using Apache Tomcat.");
        out.println("</p>");
        out.println("</section><hr>");

        // ===== SKILLS =====
        out.println("<section id='skills'>");
        out.println("<h2>Skills</h2>");
        out.println("<ul>");
        out.println("<li>Java Programming</li>");
        out.println("<li>Servlet & JSP</li>");
        out.println("<li>HTML & CSS</li>");
        out.println("<li>MySQL Database</li>");
        out.println("<li>AWS Cloud Basics</li>");
        out.println("</ul>");
        out.println("</section><hr>");

        // ===== PROJECTS =====
        out.println("<section id='projects'>");
        out.println("<h2>Projects</h2>");
        out.println("<table border='1' cellpadding='8'>");
        out.println("<tr><th>Project Name</th><th>Technology</th></tr>");
        out.println("<tr><td>Portfolio Website</td><td>HTML, CSS</td></tr>");
        out.println("<tr><td>Java Servlet Project</td><td>Servlet, Tomcat</td></tr>");
        out.println("<tr><td>Jewelry E-Commerce Website</td><td>Java, AWS</td></tr>");
        out.println("</table>");
        out.println("</section><hr>");

        // ===== CONTACT FORM =====
        out.println("<section id='contact'>");
        out.println("<h2>Contact Me</h2>");

        out.println("<form action='portfolio' method='post'>");
        out.println("Name: <input type='text' name='username' required><br><br>");
        out.println("Email: <input type='email' name='email' required><br><br>");
        out.println("<input type='submit' value='Send Message'>");
        out.println("</form>");

        out.println("</section>");

        out.println("</body>");
        out.println("</html>");
    }

    // ===== FORM RESPONSE =====
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");
        String email = request.getParameter("email");

        out.println("<html><body>");
        out.println("<h2>Thank You, " + name + "!</h2>");
        out.println("<p>We received your details successfully.</p>");
        out.println("<p>Email: " + email + "</p>");
        out.println("<a href='portfolio'>Back to Portfolio</a>");
        out.println("</body></html>");
    }
}
