package thanhtai.controllers.admin;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import thanhtai.entity.User;
import thanhtai.services.UserService;
import thanhtai.services.impl.UserServiceImpl;
import thanhtai.utils.Constant;

@WebServlet(urlPatterns = { "/admin/user/delete" })
public class UserDeleteController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null || currentUser.getRoleid() != Constant.ROLE_ADMIN) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            
            // Don't allow admin to delete themselves
            if (currentUser.getUserId() == id) {
                resp.sendRedirect(req.getContextPath() + "/admin/user/list?error=cannot_delete_self");
                return;
            }
            
            userService.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        resp.sendRedirect(req.getContextPath() + "/admin/user/list");
    }
}