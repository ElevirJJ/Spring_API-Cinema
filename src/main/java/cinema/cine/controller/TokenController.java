package cinema.cine.controller;

import cinema.cine.domain.dto.UseResponse;
import cinema.cine.domain.dto.UserDTO;
import cinema.cine.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/login")
public class TokenController {

    private final JwtEncoder jwtEncoder;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public TokenController(JwtEncoder encoder, UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.jwtEncoder = encoder;
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @PostMapping
    public ResponseEntity<UseResponse> login(@RequestBody UserDTO dto){
           var logiUser = userRepository.findBynome(dto.nome());

           if (logiUser.isEmpty() || !logiUser.get().existiLogin(dto, bCryptPasswordEncoder )){
               throw new RuntimeException(" usuario não existir, ou senha errada ");
           }

           var now = Instant.now();
           var expiration = 500L;

           var claisn = JwtClaimsSet.builder()
                   .issuer("project")
                   .subject(logiUser.get().getNome())
                   .expiresAt(now.plusSeconds(expiration))
                   .issuedAt(now)
                   .build();

           var jtwvalues = jwtEncoder.encode(JwtEncoderParameters.from(claisn)).getTokenValue();

           return ResponseEntity.ok(new UseResponse(jtwvalues, expiration));
    }
}
