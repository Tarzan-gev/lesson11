package com;

import com.client.model.User;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;


@Component
public class RestClientApplication {

    private final String url = "http://94.198.50.185:7081/api/users";
    private final RestTemplate restTemplate = new RestTemplate();
    private final HttpHeaders headers = new HttpHeaders();
    static String res = "";

    public RestClientApplication() {
        String sessionId = getAllUsers();
        headers.set("cookie", sessionId);
    }

    public static void main(String[] args) {
        RestClientApplication rest = new RestClientApplication();
        rest.createUser();
        rest.updateUser();
        rest.deleteUser(3L);
        if (res.length() != 18) {
            System.out.println("Ошибка");
        } else {
            System.out.println("Итоговый код - " + res);
        }
    }

    public String getAllUsers() {
        ResponseEntity<String> forEntity = restTemplate.getForEntity(url, String.class);
        return String.join(";", Objects.requireNonNull(forEntity.getHeaders().get("set-cookie")));
    }

    public void createUser() {
        User user = new User("Aleks", "Volkov", (byte) 25);
        user.setId(3L);
        HttpEntity<User> entity = new HttpEntity<>(user, headers);
        String request = restTemplate.postForEntity(url, entity, String.class).getBody();
        res = res + request;
        new ResponseEntity<>(request, HttpStatus.OK);
    }

    public void updateUser() {
        User user = new User("Vasya", "Bridov", (byte) 32);
        user.setId(3L);
        HttpEntity<User> entity = new HttpEntity<>(user, headers);
        String response = restTemplate.exchange(url, HttpMethod.PUT, entity, String.class).getBody();
        res = res + response;
        new ResponseEntity<>(response, HttpStatus.OK);
    }

    public void deleteUser(@PathVariable Long id) {
        HttpEntity<User> entity = new HttpEntity<>(headers);
        String request = restTemplate.exchange(url + "/" + id, HttpMethod.DELETE, entity, String.class).getBody();
        res = res + request;
        new ResponseEntity<>(request, HttpStatus.OK);
    }
}