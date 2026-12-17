package com.dao;

import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialException;

import java.sql.SQLException;

public interface AuthDao {
    Role login(String username ,String password) throws InvalidCredentialException;
    void signup(Learner learner) throws SQLException;

}
