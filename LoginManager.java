package core; // core package'ında yer alıyor

import exception.LoginFailedException;

public class LoginManager {

    public void login(String username, String password)
            throws LoginFailedException { // Bu metod, login başarısız olursa exception fırlatır

        if (!username.equals("admin") || !password.equals("1234")) {
            // Eğer kullanıcı adı "admin"  veya şifre "1234" değilse
            throw new LoginFailedException("username or password is incorrect");
            // Özel exception fırlatıyoruz, mesaj ile birlikte
        }
        // Eğer giriş doğruysa hiçbir şey yapmaz (login başarılı)
    }
}

