package org.coolstytes.mvplogindemo;

public interface LoginView {
    void showLoading();                  // Lệnh hiện thanh xoay xoay
    void hideLoading();                  // Lệnh ẩn thanh xoay xoay
    void onLoginSuccess(String message); // Lệnh báo thành công
    void onLoginError(String message);   // Lệnh báo thất bại
}