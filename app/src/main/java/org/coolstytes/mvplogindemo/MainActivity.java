package org.coolstytes.mvplogindemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// BẮT BUỘC implements LoginView
public class MainActivity extends AppCompatActivity implements LoginView {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private ProgressBar progressBar;

    // Khai báo Presenter
    private LoginPresenter loginPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);

        // Khởi tạo Presenter, truyền 'this' (chính là Activity này) vào
        loginPresenter = new LoginPresenter(this);

        // Bắt sự kiện Click
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = etUsername.getText().toString();
                String pass = etPassword.getText().toString();

                // GIAO VIỆC CHO PRESENTER XỬ LÝ (Activity không tự kiểm tra if-else ở đây nữa)
                loginPresenter.handleLogin(user, pass);
            }
        });
    }

    // ==========================================================
    // CÁC HÀM DƯỚI ĐÂY DO LOGIN-VIEW BẮT BUỘC ACTIVITY PHẢI CÓ
    // ==========================================================

    @Override
    public void showLoading() {
        // Lệnh từ Presenter: Hiện loading, khóa nút bấm lại
        progressBar.setVisibility(View.VISIBLE);
        btnLogin.setEnabled(false);
    }

    @Override
    public void hideLoading() {
        // Lệnh từ Presenter: Ẩn loading, mở khóa nút bấm
        progressBar.setVisibility(View.GONE);
        btnLogin.setEnabled(true);
    }

    @Override
    public void onLoginSuccess(String message) {
        // Lệnh từ Presenter: Đăng nhập đúng rồi, hiện thông báo xanh hoặc chuyển màn hình
        Toast.makeText(this, "✅ " + message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLoginError(String message) {
        // Lệnh từ Presenter: Sai rồi, hiện thông báo đỏ
        Toast.makeText(this, "❌ " + message, Toast.LENGTH_SHORT).show();
    }
}