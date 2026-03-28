package cinema.cine.controller;

import cinema.cine.domain.dto.UserDTO;
import cinema.cine.domain.entity.User;
import cinema.cine.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cadastro")
public class UserController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserController(UserRepository userRepository, JwtEncoder encoder, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @PostMapping
    public ResponseEntity<Void> newuser (@RequestBody UserDTO dto){
        var user = userRepository.findBynome(dto.nome());

        if (user.isPresent()){
            throw new RuntimeException(" usuario ja esta cadastrado ");
        }

        User postNew = new User();
        postNew.setNome(dto.nome());
        postNew.setSenha(bCryptPasswordEncoder.encode(dto.senha()));
        userRepository.save(postNew);

        return ResponseEntity.ok().build();
    }
}
