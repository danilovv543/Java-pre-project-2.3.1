package web.service.user;

import web.model.User;

import java.util.List;

public interface UserService {
    public List<User> getAllUsers();
    public User getUserById(int id);
    public void save(User user);
    public void update(User updated);
    public void delete(int id);
}
