package web.DAO.userDao;

import web.model.User;

import java.util.ArrayList;
import java.util.List;



public class UserDaoImpl implements UserDao{
    private static int USER_ID;

    private List<User> users;

    public UserDaoImpl() {
        users = new ArrayList<>();

        users.add(new User(++USER_ID, "Tom", 22, "big_boom00@autlook.com"));
        users.add(new User(++USER_ID, "Valery", 35, "atomn26@mail.ru"));
        users.add(new User(++USER_ID, "Damn", 19, "i_am_the_best@gmail.com"));
        users.add(new User(++USER_ID, "Victor", 24, "victor2003@gmail.com"));
    }

    @Override
    public List<User> getAllUsers() {
        return users;
    }

    @Override
    public User getUserById(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findAny()
                .orElse(null);
    }

    @Override
    public void save(User user) {
        user.setId(++USER_ID);
        users.add(user);
    }

    @Override
    public void update(User updated) {
        User userToBeUpdated = getUserById(updated.getId());
        userToBeUpdated.setName(updated.getName());
        userToBeUpdated.setAge(updated.getAge());
        userToBeUpdated.setEmail(updated.getEmail());
    }

    @Override
    public void delete(int id) {
        users.removeIf(u -> u.getId() == id);
    }
}
