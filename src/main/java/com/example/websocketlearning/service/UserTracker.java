package com.example.websocketlearning.service;

import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class UserTracker {

    private final Set<String> users = ConcurrentHashMap.newKeySet();

    public void addUser(String sender) {

        users.add(sender);
    }

    public void removeUser(String sender) {

        users.remove(sender);
    }

    public int getOnlineCount(){
        return users.size();
    }


}
