package com.harmoni.harmonicare.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harmoni.harmonicare.dto.LoginRequest;
import com.harmoni.harmonicare.dto.LoginResponse;
import com.harmoni.harmonicare.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        boolean ok = authService.authenticate(request.getUsername(), request.getPassword());
        if (!ok) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = authService.generateToken(request.getUsername());
        LoginResponse resp = new LoginResponse(request.getUsername(), token);
        return ResponseEntity.ok(resp);
    }

    @GetMapping(value = "/login", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> loginForm() {
        String html = "<!doctype html>\n"
                + "<html><head><meta charset=\"utf-8\"><title>Login (test)</title></head>\n"
                + "<body>\n"
                + "<h2>Test login</h2>\n"
                + "<form method=\"post\" action=\"/api/auth/login\">\n"
                + "  <label>Username: <input name=\"username\"/></label><br/>\n"
                + "  <label>Password: <input type=\"password\" name=\"password\"/></label><br/>\n"
                + "  <button type=\"submit\">Login</button>\n"
                + "</form>\n"
                + "<p>Note: the form posts form-encoded data; the controller expects a JSON body for the POST API.\n"
                + "Use the form for a quick browser test, or use curl/HTTP client to POST JSON to <code>/api/auth/login</code>.</p>\n"
                + "</body></html>";
        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
    }

}
