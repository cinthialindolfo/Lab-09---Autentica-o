package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.models.User;
import br.ufpb.dcx.dsc.figurinhas.services.UserService;
import br.ufpb.dcx.dsc.figurinhas.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User login) {
        User user = userService.findByUsername(login.getUserId());
        if (user != null && encoder.matches(login.getPassword(), user.getPassword().toString())) {
            String token = jwtUtil.generateToken(String.valueOf(user.getUserId()));
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(401).body("Credenciais inválidas");
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody User req) {
        userService.changePassword(String.valueOf(req.getUserId()), req.getPassword().toString());
        return ResponseEntity.ok("Senha alterada");
    }
}