
package com.cine.cineluciernaga.serviceimpl;

import com.cine.cineluciernaga.domain.Usuario;
import com.cine.cineluciernaga.repository.UsuarioRepository;
import com.cine.cineluciernaga.service.UsuarioService;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario getUsuario(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public Usuario getUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElse(null);
    }

    @Override
    public void save(Usuario usuario) {

        // Verificar que el correo no esté registrado
        Usuario usuarioExistente =
                usuarioRepository.findByEmail(usuario.getEmail()).orElse(null);

        if (usuarioExistente != null
                && !usuarioExistente.getId().equals(usuario.getId())) {

            throw new IllegalArgumentException(
                    "Este correo electrónico ya está registrado.");
        }

        // Si se está editando un usuario
        if (usuario.getId() != null) {

            Usuario usuarioAnterior = getUsuario(usuario.getId());

            if (usuarioAnterior == null) {
                throw new IllegalArgumentException(
                        "El usuario no existe.");
            }

            // Si no escribió una contraseña nueva, conservar la anterior
            if (usuario.getPassword() == null
                    || usuario.getPassword().isEmpty()) {

                usuario.setPassword(usuarioAnterior.getPassword());

            } else {

                usuario.setPassword(
                        passwordEncoder.encode(usuario.getPassword()));
            }

        } else {

            // Para un usuario nuevo, la contraseña es obligatoria
            if (usuario.getPassword() == null
                    || usuario.getPassword().isEmpty()) {

                throw new IllegalArgumentException(
                        "Debes ingresar una contraseña.");
            }

            usuario.setPassword(
                    passwordEncoder.encode(usuario.getPassword()));
        }

        usuarioRepository.save(usuario);
    }

    @Override
    public void delete(Long id) {

        Usuario usuario = getUsuario(id);

        if (usuario != null) {
            usuario.setActivo(false);
            usuarioRepository.save(usuario);
        }
    }
}
