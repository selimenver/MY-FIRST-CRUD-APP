    package org.selim.siteseysi.Controllers;

    import jakarta.validation.Valid;
    import org.selim.siteseysi.services.UserService;
    import org.selim.siteseysi.User;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.server.ResponseStatusException;
    import java.util.List;

    @RestController
    public class UserController {

        private final UserService service;

        public UserController(UserService service) {
            this.service = service;
        }

        @GetMapping("/user")
        public List<User> showUser(){
            return service.showUsers();
        }
        @GetMapping("/user/{id}")
        public User showUserById(@PathVariable int id){
            return service.getUser(id);
        }

        @PutMapping("/user/{id}")
        public User Updateuser(@PathVariable int id, @Valid @RequestBody User user) {
            return service.updateUser(id,user);
        }
        @PostMapping("/user")
        public User MakeUser(@Valid @RequestBody User user){
            return service.createUser(user);
        }
        @DeleteMapping("/user/{id}")
        public void deleteUser(@PathVariable int id){
            service.deleteUser(id);
        }
    }
