package vn.ptit.matharena.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import vn.ptit.matharena.game.QuestionGenerator;

@Component
public class BootstrapService implements ApplicationRunner {
    private final PersistenceService store;

    public BootstrapService(PersistenceService store) {
        this.store = store;
    }

    @Override public void run(ApplicationArguments args) {
        // TODO(TV1): tạo Admin bằng cấu hình môi trường khi được yêu cầu.
        // TV2 + TV4: đối soát trận gián đoạn trước khi nhận người chơi.
        store.recoverInterrupted();
        // TV4: khởi tạo ngân hàng câu hỏi một lần (chỉ khi bảng cau_hoi đang rỗng).
        store.seedQuestions(QuestionGenerator.generate());
        // Không tạo tài khoản hoặc trận giả khi khởi động.
    }
}