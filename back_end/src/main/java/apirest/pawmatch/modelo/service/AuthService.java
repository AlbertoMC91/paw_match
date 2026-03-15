package apirest.pawmatch.modelo.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import apirest.pawmatch.modelo.dto.AuthResponse;
import apirest.pawmatch.modelo.dto.LoginRequest;
import apirest.pawmatch.modelo.dto.RegisterRequest;
import apirest.pawmatch.modelo.entities.Cuenta;
import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.enums.Rol;
import apirest.pawmatch.modelo.repository.CuentaRepository;
import apirest.pawmatch.modelo.repository.ProtectoraRepository;
import apirest.pawmatch.modelo.repository.UsuarioRepository;
import apirest.pawmatch.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final CuentaRepository cuentaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProtectoraRepository protectoraRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest req) {

        if (cuentaRepository.existsByCorreo(req.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }

        //Crear Cuenta (identidad)
        Cuenta cuenta = new Cuenta();
        cuenta.setCorreo(req.getCorreo());
        cuenta.setContrasenaHash(passwordEncoder.encode(req.getContrasena()));
        cuenta.setRol(req.getRol());

        Integer idUsuario = null;
        Integer idProtectora = null;

        //Crear entidad según rol
        if (req.getRol() == Rol.USER) {

            Usuario u = new Usuario();
            u.setCorreo(req.getCorreo());
            u.setNombre(req.getNombre());
            u = usuarioRepository.save(u);

            cuenta.setUsuario(u);
            idUsuario = u.getIdUsuario();

        } else if (req.getRol() == Rol.PROTECTORA) {

            Protectora p = new Protectora();
            p.setCorreo(req.getCorreo());
            p.setNombre(req.getNombre());
            p = protectoraRepository.save(p);

            cuenta.setProtectora(p);
            idProtectora = p.getIdProtectora();

        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rol no válido");
        }

        //Guardar cuenta
        cuenta = cuentaRepository.save(cuenta);

        // 4) JWT
        String token = jwtService.generarToken(
                cuenta.getIdCuenta(),
                cuenta.getCorreo(),
                cuenta.getRol().name(),
                idUsuario,
                idProtectora
        );

        return new AuthResponse(token, cuenta.getRol(), cuenta.getIdCuenta(), idUsuario, idProtectora);
    }

    public AuthResponse login(LoginRequest req) {

        Cuenta cuenta = cuentaRepository.findByCorreo(req.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));

        if (!passwordEncoder.matches(req.getContrasena(), cuenta.getContrasenaHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }

        Integer idUsuario = (cuenta.getUsuario() != null) ? cuenta.getUsuario().getIdUsuario() : null;
        Integer idProtectora = (cuenta.getProtectora() != null) ? cuenta.getProtectora().getIdProtectora() : null;

        String token = jwtService.generarToken(
                cuenta.getIdCuenta(),
                cuenta.getCorreo(),
                cuenta.getRol().name(),
                idUsuario,
                idProtectora
        );

        return new AuthResponse(token, cuenta.getRol(), cuenta.getIdCuenta(), idUsuario, idProtectora);
    }
}
