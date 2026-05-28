package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Login;
import com.example.demo.Repository.LoginRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final LoginRepository repository;

    public List<Login> listarTodos() {
        return repository.findAll();
    }

    public Optional<Login> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Login salvar(Login login) {
        return repository.save(login);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
    public Login authenticate(String username, String password) {
    	Login user = repository.findByUsername(username);
    	
    	if(user != null&& user.getPassword().equals(password)) {
    		return user;
    	}
    	return null;
    }
}