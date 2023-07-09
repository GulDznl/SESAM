package com.gpse.basis.domain.todoItem;

import com.gpse.basis.domain.users.Users;
import com.gpse.basis.domain.users.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TodoListUtils {

    private UsersService usersService;


    @Autowired
    public TodoListUtils(UsersService usersService) {
        this.usersService = usersService;
    }

    // generates to-do items
    public List<String> getLockedUsernames() {

        List<String> lockedUsernames = new ArrayList<>();
        List<Users> users = usersService.getUserList();

        for(Users user: users) {
            if(user.getRoleEditor().equals("Angefragt") || user.getRoleIssuer().equals("Angefragt") || user.getRoleAdmin().equals("Angefragt")) {
                lockedUsernames.add(user.getUsername());
            }
        }
        return lockedUsernames;
    }
}
