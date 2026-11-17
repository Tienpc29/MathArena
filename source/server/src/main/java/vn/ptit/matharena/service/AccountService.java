package vn.ptit.matharena.service;
import java.time.Instant;
import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.ptit.matharena.dto.*;
import vn.ptit.matharena.entity.User;
import vn.ptit.matharena.repository.UserRepository;
import vn.ptit.matharena.security.JwtService;
import vn.ptit.matharena.dto.ApiException;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
@Service
public class AccountService {
    private final UserRepository users;
    private final PasswordEncoder passwords;
    private final JwtService tokens;

    public AccountService(UserRepository users, PasswordEncoder passwords, JwtService tokens) {
        this.users=users; this.passwords=passwords; this.tokens=tokens;
    }
    // TODO(TV1): triển khai register.
    public Map<String,Object> register(String username,String email,String password,String displayName) {
        throw new ApiException(501, "Chưa triển khai: AccountService.register (TV1).");
    }

    // TODO(TV1): triển khai login.
    public Map<String,Object> login(String username,String password) {
        throw new ApiException(501, "Chưa triển khai: AccountService.login (TV1).");
    }

    // TODO(TV1): triển khai rename.
    public Map<String,Object> rename(long id,String name) {
        throw new ApiException(501, "Chưa triển khai: AccountService.rename (TV1).");
    }

    // TODO(TV1): triển khai setAvatar.
    public Map<String,Object> setAvatar(long id,String url) {
        throw new ApiException(501, "Chưa triển khai: AccountService.setAvatar (TV1).");
    }

    // TODO(TV1): triển khai changePassword.
    public void changePassword(long id,String current,String next,String confirmation) {
        throw new ApiException(501, "Chưa triển khai: AccountService.changePassword (TV1).");
    }

}
