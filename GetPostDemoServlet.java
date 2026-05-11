// ============================================================
//  File : GetPostDemoServlet.java
//  Place: src/GetPostDemoServlet.java
//
//  Demonstrates the difference between HTTP GET and POST:
//    - doGet()  handles the GET form  (username + city)
//    - doPost() handles the POST form (username + password)
//
//  Both methods send a styled HTML response back to the browser.
// ============================================================

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/demo")
public class GetPostDemoServlet extends HttpServlet {

    // ─────────────────────────────────────────────────────────
    //  doGet() — Called when the form uses method="get"
    //  Data arrives in the URL: /demo?username=John&city=Delhi
    // ─────────────────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read query-string parameters from the URL
        String username = request.getParameter("username");
        String city     = request.getParameter("city");

        // Null-safety
        if (username == null || username.trim().isEmpty()) username = "N/A";
        if (city     == null || city.trim().isEmpty())     city     = "N/A";

        // Build the response
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        writeHtmlStart(out, "GET Request Received", "#1565c0");

        out.println("<div class='method-badge get-badge'>GET METHOD</div>");
        out.println("<h2>GET Request Handled by doGet()</h2>");
        out.println("<p class='explanation'>");
        out.println("  Data was sent via the <strong>URL query string</strong>.<br/>");
        out.println("  Look at the browser address bar &mdash; you can see the parameters there.");
        out.println("</p>");

        out.println("<div class='info-box'>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>HTTP Method</span>");
        out.println("    <span class='value get-color'>GET</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Username</span>");
        out.println("    <span class='value'>" + escapeHtml(username) + "</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>City</span>");
        out.println("    <span class='value'>" + escapeHtml(city) + "</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Data Location</span>");
        out.println("    <span class='value get-color'>Visible in URL (Query String)</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Servlet Method</span>");
        out.println("    <span class='value get-color'>doGet()</span>");
        out.println("  </div>");
        out.println("</div>");

        out.println("<a class='back-btn get-btn' href='index.html'>&larr; Back to Forms</a>");
        writeHtmlEnd(out);
    }


    // ─────────────────────────────────────────────────────────
    //  doPost() — Called when the form uses method="post"
    //  Data arrives in the HTTP request BODY (not in the URL)
    // ─────────────────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding BEFORE reading parameters
        request.setCharacterEncoding("UTF-8");

        // Read parameters from the request body
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Null-safety
        if (username == null || username.trim().isEmpty()) username = "N/A";
        if (password == null || password.trim().isEmpty()) password = "N/A";

        // Mask password for display (never show real passwords)
        String maskedPassword = "*".repeat(password.length());

        // Build the response
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        writeHtmlStart(out, "POST Request Received", "#6a1b9a");

        out.println("<div class='method-badge post-badge'>POST METHOD</div>");
        out.println("<h2>POST Request Handled by doPost()</h2>");
        out.println("<p class='explanation'>");
        out.println("  Data was sent via the <strong>HTTP Request Body</strong>.<br/>");
        out.println("  The URL does NOT contain the parameters &mdash; data is hidden and secure.");
        out.println("</p>");

        out.println("<div class='info-box'>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>HTTP Method</span>");
        out.println("    <span class='value post-color'>POST</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Username</span>");
        out.println("    <span class='value'>" + escapeHtml(username) + "</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Password</span>");
        out.println("    <span class='value post-color'>" + maskedPassword + "</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Data Location</span>");
        out.println("    <span class='value post-color'>Hidden in Request Body</span>");
        out.println("  </div>");
        out.println("  <div class='info-row'>");
        out.println("    <span class='field'>Servlet Method</span>");
        out.println("    <span class='value post-color'>doPost()</span>");
        out.println("  </div>");
        out.println("</div>");

        out.println("<a class='back-btn post-btn' href='index.html'>&larr; Back to Forms</a>");
        writeHtmlEnd(out);
    }


    // ─────────────────────────────────────────────────────────
    //  Helper: Write common HTML head + CSS
    // ─────────────────────────────────────────────────────────
    private void writeHtmlStart(PrintWriter out, String title, String accentColor) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'/>");
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'/>");
        out.println("  <title>" + title + "</title>");
        out.println("  <style>");
        out.println("    * { margin:0; padding:0; box-sizing:border-box; }");
        out.println("    body {");
        out.println("      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
        out.println("      background: #eef2f7;");
        out.println("      min-height: 100vh;");
        out.println("      display: flex;");
        out.println("      align-items: center;");
        out.println("      justify-content: center;");
        out.println("      padding: 40px 16px;");
        out.println("    }");
        out.println("    .card {");
        out.println("      background: #fff;");
        out.println("      border-radius: 14px;");
        out.println("      box-shadow: 0 8px 30px rgba(0,0,0,0.12);");
        out.println("      padding: 38px 36px;");
        out.println("      width: 100%;");
        out.println("      max-width: 480px;");
        out.println("    }");
        out.println("    .method-badge {");
        out.println("      display: inline-block;");
        out.println("      padding: 4px 16px;");
        out.println("      border-radius: 20px;");
        out.println("      font-size: 0.75rem;");
        out.println("      font-weight: 700;");
        out.println("      letter-spacing: 1px;");
        out.println("      margin-bottom: 12px;");
        out.println("    }");
        out.println("    .get-badge  { background: #e3f2fd; color: #1565c0; }");
        out.println("    .post-badge { background: #f3e5f5; color: #6a1b9a; }");
        out.println("    h2 { font-size: 1.3rem; color: #1a237e; margin-bottom: 10px; }");
        out.println("    .explanation {");
        out.println("      font-size: 0.88rem;");
        out.println("      color: #777;");
        out.println("      line-height: 1.6;");
        out.println("      margin-bottom: 24px;");
        out.println("      border-left: 3px solid " + accentColor + ";");
        out.println("      padding-left: 12px;");
        out.println("    }");
        out.println("    .info-box {");
        out.println("      background: #f8f9ff;");
        out.println("      border: 1.5px solid #e8eaf6;");
        out.println("      border-radius: 10px;");
        out.println("      padding: 18px;");
        out.println("      margin-bottom: 24px;");
        out.println("    }");
        out.println("    .info-row {");
        out.println("      display: flex;");
        out.println("      justify-content: space-between;");
        out.println("      padding: 9px 0;");
        out.println("      border-bottom: 1px solid #eee;");
        out.println("      font-size: 0.92rem;");
        out.println("    }");
        out.println("    .info-row:last-child { border-bottom: none; }");
        out.println("    .field { color: #888; font-weight: 600; }");
        out.println("    .value { color: #333; font-weight: 700; }");
        out.println("    .get-color  { color: #1565c0 !important; }");
        out.println("    .post-color { color: #6a1b9a !important; }");
        out.println("    .back-btn {");
        out.println("      display: inline-block;");
        out.println("      padding: 11px 26px;");
        out.println("      border-radius: 8px;");
        out.println("      text-decoration: none;");
        out.println("      font-size: 0.94rem;");
        out.println("      font-weight: 700;");
        out.println("      color: #fff;");
        out.println("      transition: opacity 0.2s;");
        out.println("    }");
        out.println("    .back-btn:hover { opacity: 0.85; }");
        out.println("    .get-btn  { background: #1565c0; }");
        out.println("    .post-btn { background: #6a1b9a; }");
        out.println("  </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='card'>");
    }

    // ─────────────────────────────────────────────────────────
    //  Helper: Close HTML tags
    // ─────────────────────────────────────────────────────────
    private void writeHtmlEnd(PrintWriter out) {
        out.println("</div>");   // .card
        out.println("</body>");
        out.println("</html>");
    }

    // ─────────────────────────────────────────────────────────
    //  Helper: Escape HTML to prevent XSS
    // ─────────────────────────────────────────────────────────
    private String escapeHtml(String input) {
        return input
            .replace("&",  "&amp;")
            .replace("<",  "&lt;")
            .replace(">",  "&gt;")
            .replace("\"", "&quot;")
            .replace("'",  "&#x27;");
    }
}
