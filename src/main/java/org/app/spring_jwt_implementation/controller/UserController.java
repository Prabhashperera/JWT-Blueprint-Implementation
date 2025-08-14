package org.app.spring_jwt_implementation.controller;

import lombok.RequiredArgsConstructor;
import org.app.spring_jwt_implementation.entity.AppUser;
import org.app.spring_jwt_implementation.repo.AppRepo;
import org.app.spring_jwt_implementation.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {
    private final JwtUtil jwtUtil;
    private final AppRepo appRepo;

    @PostMapping("userlogin")
    public String userLogin(@RequestBody AppUser user) {
        String username = user.getUsername();
        String password = user.getPassword();
        boolean isExist = appRepo.existsAppUserByPasswordAndUsername(password, username);
        if (isExist) {
            return jwtUtil.generateToken(username);
        }
        return "not Exists";
    }

    @PostMapping("register")
    public String userRegister(@RequestBody AppUser user) {
        appRepo.save(user);
        return jwtUtil.generateToken(user.getUsername());
    }

}
