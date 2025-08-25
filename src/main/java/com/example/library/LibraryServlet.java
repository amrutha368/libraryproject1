package com.example.library;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

public class LibraryServlet extends HttpServlet {
    private BookDao dao;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        String propsPath = config.getServletContext().getInitParameter("db.props");
        try {
            DbUtil.init(propsPath != null ? propsPath : "/db.properties");
            dao = new BookDao();
            dao.ensureSchema();
        } catch (IOException | SQLException e) {
            throw new ServletException("Failed to init DB: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        if (title != null && author != null && !title.isBlank() && !author.isBlank()) {
            try {
                dao.add(title, author);
                resp.sendRedirect(req.getContextPath() + "/books");
                return;
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            try {
                List<Book> books = dao.list();
                out.println("<table>");
                out.println("<tr><th>ID</th><th>Title</th><th>Author</th></tr>");
                for (Book b : books) {
                    out.printf("<tr><td>%d</td><td>%s</td><td>%s</td></tr>%n",
                            b.getId(),
                            escape(b.getTitle()),
                            escape(b.getAuthor()));
                }
                out.println("</table>");
            } catch (SQLException e) {
                out.printf("<p class='err'>DB error: %s</p>", e.getMessage());
            }
        }
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
}
