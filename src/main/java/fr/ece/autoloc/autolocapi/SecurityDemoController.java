package fr.ece.autoloc.autolocapi;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SecurityDemoController {

    // 1. Tout le monde peut y accéder, même sans mot de passe
    @GetMapping("/public/ping")
    public Map<String, String> publicPing() {
        return Map.of("status", "ok", "scope", "public");
    }

    // 2. Il faut être connecté (student ou admin) - POUR L'ÉNONCÉ
    @GetMapping("/hello")
    public String hello() {
        return "Hello, authenticated user";
    }

    // 2bis. Ton ancien /me, je l'ai gardé
    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {
        return Map.of(
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities().toString()
        );
    }

    // 3. Il faut être ADMIN uniquement - POUR L'ÉNONCÉ
    @GetMapping("/admin/report")
    public String adminReport() {
        return "Confidential admin report";
    }

    // 3bis. Ton ancien /admin/ping, je l'ai gardé
    @GetMapping("/admin/ping")
    public Map<String, String> adminPing() {
        return Map.of("status", "ok", "scope", "admin");
    }
}