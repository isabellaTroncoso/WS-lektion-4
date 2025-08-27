package com.isabella.lektion_4.controller;

import com.isabella.lektion_4.model.CustomUser;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController // contains @ResponseBody & @Controller
//@Controller // Is a specialized @Component for classpath Scanning and mapping
//@Component  // Enabled naming of Stereotype Annotations (service, repository, restcontroller). activation of classpath Scanning.
//@ResponseBody // Sends a result (JSON/HTML)
@RequestMapping(value="v1/user")
public class UserController {

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser("Benny","123",true),
                    new CustomUser("Frida","456",true),
                    new CustomUser("Anton","abc",true),
                    new CustomUser("Arvid","321",true)

            )
    );


    @GetMapping("/")
    public List<CustomUser> test() {

        return userList;
    }

    @DeleteMapping("/{username}")
    public CustomUser deleteUser(@PathVariable("username") String username) {

        CustomUser customUserDeleted;

        for (int i = 0; i < userList.size(); i++) {
            if(Objects.equals(userList.get(i).username(), username)) {
                customUserDeleted = userList.get(i);
                userList.remove(customUserDeleted);

                return customUserDeleted;
            }
        }

        /*userList.stream().map((user) -> Objects.equals(
                user.username(), username)
        );*/
        // Nisse was here
        return null;
    }
}
