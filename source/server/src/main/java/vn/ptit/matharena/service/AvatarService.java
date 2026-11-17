package vn.ptit.matharena.service;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.imageio.*;
import javax.imageio.stream.ImageInputStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.ptit.matharena.dto.ApiException;
import vn.ptit.matharena.repository.UserRepository;
import vn.ptit.matharena.dto.ApiException;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
@Service
public class AvatarService {
    private final Path directory;
    private final AccountService accounts;
    private final UserRepository users;

    public AvatarService(@Value("${arena.avatar-directory:./uploads/avatars}") String directory, AccountService accounts, UserRepository users) {
        this.directory=Path.of(directory).toAbsolutePath().normalize(); this.accounts=accounts; this.users=users;
    }
    // TODO(TV1): triển khai upload.
    public synchronized Map<String,Object> upload(long userId,MultipartFile file) {
        throw new ApiException(501, "Chưa triển khai: AvatarService.upload (TV1).");
    }

    // TODO(TV1): triển khai image.
    public Resource image(String filename) {
        throw new ApiException(501, "Chưa triển khai: AvatarService.image (TV1).");
    }

}
