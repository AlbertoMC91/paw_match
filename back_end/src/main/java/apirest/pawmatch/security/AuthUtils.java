package apirest.pawmatch.security;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuthUtils {

    private static Claims claims() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return (Claims) auth.getPrincipal();
    }

    public static Integer idCuenta() {
        return claims().get("idCuenta", Integer.class);
    }

    public static Integer idUsuario() {
        return claims().get("idUsuario", Integer.class);
    }

    public static Integer idProtectora() {
        return claims().get("idProtectora", Integer.class);
    }

    public static String rol() {
        return claims().get("rol", String.class);
    }

    public static String correo() {
        return claims().getSubject();
    }
}