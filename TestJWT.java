import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Base64;

public class TestJWT {
    public static void main(String[] args) {
        try {
            String jwtSecret = "c2VjcmV0LWtleS1mb3Itand0LXNwcmluZy1ib290LXNlY3VyaXR5LTEyMzQ1Ng==";
            byte[] keyBytes = Base64.getDecoder().decode(jwtSecret);
            Key key = Keys.hmacShaKeyFor(keyBytes);
            System.out.println("Key algorithm: " + key.getAlgorithm());
            String token = Jwts.builder()
                .setSubject("test")
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
            System.out.println("Token generated successfully: " + token);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
