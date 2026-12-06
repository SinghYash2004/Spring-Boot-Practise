package in.YashPratapStrikes.servlet;

import in.YashPratapStrikes.model.User;
import in.YashPratapStrikes.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if(id == null || name == null || email == null || mobile == null){
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"message\" : \"Some Fields Are Missing\"\n" +
                    "}");
        }

        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);

        if(createdUser == null){
            response.setStatus(409);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"message\" : \"User with this ID Already Exists\"\n" +
                    "}");
            return;

        }

        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write("{\n" +
                "    \"message\" : \"User Added Successfully\"\n" +
                "}");

    }

    @Override
    public void doGet(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");

        if(idParam == null){
            List<User> users = userService.getAllUsers();
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(usersToJson(users));
            return;
        }

        Integer id = Integer.parseInt(idParam);
        User userResponse = userService.getUserById(id);

        if(userResponse == null){
            response.setStatus(404);
            response.setContentType("application/json");
            return;
        }


        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(userToJson(userResponse));

    }

    @Override
    public void doPut(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        User user = new User(id, name, email, mobile);
        User updatedUser = userService.updateUserById(id, user);

        if(updatedUser == null){
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"error\" : \"User Does Not Exist\"\n" +
                    "}");
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(userToJson(updatedUser));
    }

    @Override
    public void doDelete(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        boolean isdeleted = userService.deleteUser(id);

        if(!isdeleted){
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"message\" : \"User Does Not Exist\"\n" +
                    "}");
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write("{\n" +
                "    \"message\" : \"User Deleted Successfully\"\n" +
                "}");
        return;

    }

    private String userToJson(User user){
        return "{\n" +
                "    \"id\" : " + user.getId() + ",\n" +
                "    \"name\" : " + user.getName() + ",\n" +
                "    \"email\" : " + user.getEmail() + ",\n" +
                "    \"mobile\" :  " + user.getMobile() + "\n" +
                "}";
    }

    private String usersToJson(List<User> users){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");

        for(int i = 0; i<users.size(); i++){
            stringBuilder.append(userToJson(users.get(i)));

            if(i<users.size()-1) {
                stringBuilder.append(",");
            }
        }

        stringBuilder.append("]");

        return stringBuilder.toString();
    }
}
