package output;

import model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UserOutPut {
    Boolean save(User user);
    Boolean existsByEmail(String email);

    User findById(Long id);
    Boolean existsById(Long id);

    User findByEmail(String email);

    //job
    User findExpiredPendingUsers(LocalDateTime currentTime);



}
