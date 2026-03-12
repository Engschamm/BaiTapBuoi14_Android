package org.coolstytes.mvplogindemo;

import android.os.Handler;
import android.os.Looper;

public class LoginPresenter {

    // Khai báo interface View để Presenter có thể giao tiếp ngược lại với Activity
    private LoginView loginView;

    // Khi khởi tạo Presenter, bắt buộc phải truyền View vào
    public LoginPresenter(LoginView loginView) {
        this.loginView = loginView;
    }

    // Hàm xử lý logic đăng nhập
    public void handleLogin(String username, String password) {
        // 1. Kiểm tra rỗng
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            loginView.onLoginError("Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        // 2. Ra lệnh cho View hiện Loading
        loginView.showLoading();

        // 3. Giả lập gọi API mất thời gian (dùng Handler delay 2 giây)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Sau 2 giây, ra lệnh cho View ẩn loading
                loginView.hideLoading();

                // 4. Kiểm tra logic đúng/sai
                User user = new User(username, password);
                if (user.getUsername().equals("admin") && user.getPassword().equals("123456")) {
                    loginView.onLoginSuccess("Đăng nhập thành công!");
                } else {
                    loginView.onLoginError("Sai tài khoản hoặc mật khẩu!");
                }
            }
        }, 2000); // Trì hoãn 2000 mili-giây (2 giây)
    }
}