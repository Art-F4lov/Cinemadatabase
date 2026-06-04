package com.Senai.Filmes.Service;

import com.Senai.Filmes.DTO.Request.CadastroRequest;
import com.Senai.Filmes.DTO.Response.AuthResponse;
import com.Senai.Filmes.Model.Enums.Cargo;
import com.Senai.Filmes.Model.Usuario;
import com.Senai.Filmes.Repository.UsuarioRepository;
import com.Senai.Filmes.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl userDetailsServiceImpl;

    //Cadastrar (novo Usuario)
    public AuthResponse cadastrarUsuraio(CadastroRequest request){
        if (usuarioRepository.existsByEmail(request.email())){
            throw new IllegalArgumentException("O email já está cadastrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setCargo(Cargo.USUARIO);

        usuarioRepository.save(usuario);

        UserDetails userDetails = userDetailsServiceImpl.loadUsername(request.email());

        String token = jwtUtil.gerarToken(userDetails);

        return new AuthResponse(token, usuario.getNome(), usuario.getCargo().name());
    }
    //Login
}
