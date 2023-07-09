package com.gpse.basis.domain.to_do_item;

import com.gpse.basis.domain.credentials.Credential;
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

    // returns usernames with at least one role request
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

    public List<Users> getUsersWithCredentialRequests() {
        List<Users> users = usersService.getUserList();
        List<Users> usersWithCrReq = new ArrayList<>();
        for(Users user: users) {
            List<Credential> requestedCreds = user.getRequestedCredentials();
            if(!(requestedCreds == null || requestedCreds.isEmpty())) {
                usersWithCrReq.add(user);
            }
        }
        return usersWithCrReq;

    }


}
