package com.dao.impl;

import com.dao.AuthDao;
import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialException;
import com.repository.AuthRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {

    AuthRepository authRepository = new AuthRepository();
    @Override
    public Role login(String username, String password) throws InvalidCredentialException {
        Role role = authRepository.login(username,password);
        return role;
    }


    public void signup(Learner learner) throws SQLException {

        authRepository.signup(learner);
    }
}
