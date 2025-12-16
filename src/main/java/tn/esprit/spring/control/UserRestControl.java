package tn.esprit.spring.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.entities.User;
import tn.esprit.spring.services.IUserService;

@RestController
@RequestMapping("/user")   // OK
public class UserRestControl {

    private final IUserService userService;

    public UserRestControl(IUserService userService) {
        this.userService = userService;
    }

    // GET : /user/retrieve-all-users
    @GetMapping("/retrieve-all-users")
    public List<User> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

    // GET : /user/retrieve-user/{user-id}
    @GetMapping("/retrieve-user/{user-id}")
    public User retrieveUser(@PathVariable("user-id") String userId) {
        return userService.retrieveUser(userId);
    }

    // POST : /user/add-user
    @PostMapping("/add-user")
    public User addUser(@RequestBody User u) {
        return userService.addUser(u);
    }

    // DELETE : /user/remove-user/{user-id}
    @DeleteMapping("/remove-user/{user-id}")
    public void removeUser(@PathVariable("user-id") String userId) {
        userService.deleteUser(userId);
    }

    // PUT : /user/modify-user
    @PutMapping("/modify-user")
    public User updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }
}
