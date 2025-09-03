import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ComplaintServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String description = request.getParameter("description");

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO complaints (name, email, phone, description) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, description);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                out.println("<h3>Complaint Registered Successfully!</h3>");
            } else {
                out.println("<h3>Error in registration. Try again.</h3>");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
