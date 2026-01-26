import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // レスポンスヘッダの設定
        response.setContentType("text/html");
        response.setCharacterEncoding("sjis");

        // レスポンスのメッセージボディにHTMLを書き込む
        PrintWriter out = response.getWriter();
        out.println("<h1>こんにちは！</h1>");
        out.println("<h1>姓は〇〇！</h1>");
        out.println("<h1>名は××！</h1>");
    }
}
