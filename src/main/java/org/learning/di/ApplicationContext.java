package org.learning.di;

import org.learning.irctc.repository.UserRepository;

public class ApplicationContext {
    public UserRepository get(Class<UserRepository> userRepositoryClass) {
        return null;
    }
}
