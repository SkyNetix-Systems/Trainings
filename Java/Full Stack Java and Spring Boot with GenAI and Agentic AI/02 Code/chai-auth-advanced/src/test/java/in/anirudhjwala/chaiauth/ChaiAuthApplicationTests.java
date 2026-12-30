package in.anirudhjwala.chaiauth;

import in.anirudhjwala.chaiauth.entities.User;
import in.anirudhjwala.chaiauth.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ChaiAuthApplicationTests {
    @Autowired
    private JwtService jwtService;

    @Test
    void testJwtToken() {
        User user = new User(1L, "anirudh@email.com", "12345", "Anirudh");

        String token = jwtService.generateAccessToken(user);

        System.out.println("Token :: " + token);

        Long userId = jwtService.getUserIdFromToken(token);

        System.out.println("User ID :: " + userId);
    }

}
