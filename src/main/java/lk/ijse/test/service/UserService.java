package lk.ijse.test.service;

import lk.ijse.test.dto.UserDTO;

import java.util.List;

public interface UserService {
    void saveUser(UserDTO userDTO);
    List<UserDTO> getUser();
    void updateUser(UserDTO userDTO);

    

}
