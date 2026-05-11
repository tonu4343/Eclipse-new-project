package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.TaskDao;
import model.Task;

@WebServlet("/task")
public class TaskServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    TaskDao dao = new TaskDao();

    // =========================
    // GET : View / Delete / Done / Search
    // =========================
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // DELETE
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteTask(id);
        }

        // DONE
        else if ("done".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.markDone(id);
        }

        // SEARCH
        else if ("search".equals(action)) {
            String keyword = req.getParameter("keyword");

            List<Task> list = dao.searchTasks(keyword);
            req.setAttribute("tasks", list);

            RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
            rd.forward(req, res);
            return;
        }

        // LOAD ALL TASKS
        List<Task> list = dao.getAllTasks();
        req.setAttribute("tasks", list);

        RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
        rd.forward(req, res);
    }

    // =========================
    // POST : Add / Edit
    // =========================
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // EDIT
        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String title = req.getParameter("title");

            dao.updateTask(id, title);
            res.sendRedirect("task");
            return;
        }

        // ADD TASK
        String title = req.getParameter("title");
        dao.addTask(title);

        res.sendRedirect("task");
    }
}