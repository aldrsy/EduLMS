package com.mycompany.edulms10.service;

import com.mycompany.edulms10.dao.UserDAO;
import com.mycompany.edulms10.exception.DuplicateEmailException;
import com.mycompany.edulms10.exception.EduLmsException;
import com.mycompany.edulms10.exception.InvalidCredentialsException;
import com.mycompany.edulms10.model.Student;
import com.mycompany.edulms10.model.Teacher;
import com.mycompany.edulms10.model.User;
import com.mycompany.edulms10.util.PasswordUtil;
import java.sql.SQLException;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public User register(String username, String email, String password, String role)
            throws SQLException, EduLmsException {
        if (userDAO.findByEmail(email) != null) {
            throw new DuplicateEmailException("البريد الإلكتروني مسجل مسبقًا");
        }

        User user;
        if ("TEACHER".equals(role)) {
            user = new Teacher();
        } else if ("STUDENT".equals(role)) {
            user = new Student();
        } else {
            throw new EduLmsException("نوع الحساب غير مسموح");
        }

        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(PasswordUtil.hash(password));
        userDAO.save(user);
        return user;
    }

    public User login(String email, String password) throws SQLException, InvalidCredentialsException {
        User user = userDAO.findByEmail(email);
        if (user == null || !user.verifyPassword(password)) {
            throw new InvalidCredentialsException("البريد الإلكتروني أو كلمة المرور غير صحيحة");
        }
        return user;
    }
}