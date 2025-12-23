package com.example.FirstApi;


import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String wish(){
        return "Hello";
    }

    public String great(){
        return "Hi springboot";
    }
}