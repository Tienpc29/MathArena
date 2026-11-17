package vn.ptit.matharena.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapService implements ApplicationRunner {
    @Override public void run(ApplicationArguments args) {
        // TODO(TV1): tạo Admin bằng cấu hình môi trường khi được yêu cầu.
        // TODO(TV4): khởi tạo ngân hàng câu hỏi một lần, không tạo tài khoản/trận giả.
        // TODO(TV2 + TV4): phục hồi trạng thái gián đoạn trước khi nhận người chơi.
        // Bản khung chưa tạo hoặc thay đổi dữ liệu nghiệp vụ khi khởi động.
    }
}
