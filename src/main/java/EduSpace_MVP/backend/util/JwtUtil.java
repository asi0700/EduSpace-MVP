package EduSpace_MVP.backend.util;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private String secret = "yuor-super-secret-key-32chars-minimum";

    public  String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)                 // 2. Кладем имя пользователя
                .setIssuedAt(new Date())              // 3. Добавляем дату создания
                .setExpiration(new Date(              // 4. Добавляем срок годности
                        System.currentTimeMillis() + 86400000)) // +24 часа
                .signWith(                           // 5. ПОДПИСЫВАЕМ секретным ключом
                        Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();

    }

    public String extractUsername(String token){

    }

    public boolean validationToken(String token) {
        try {
            extractUsername(token);
                return true;
        } catch (Exception e) {
            return false;
        }
    }
}
