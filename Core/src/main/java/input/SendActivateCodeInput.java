package input;

import model.User;

public interface SendActivateCodeInput {
    User sendCode(String email);
}
