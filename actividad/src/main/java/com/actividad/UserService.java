import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private List<User> usuarios = new ArrayList<>();

    public UserService() {
        // Añadiendo 3 usuarios por defecto
        usuarios.add(new User(1L, "Juan", "Pérez", "juan@example.com"));
        usuarios.add(new User(2L, "Ana", "Gómez", "ana@example.com"));
        usuarios.add(new User(3L, "Luis", "Martínez", "luis@example.com"));
    }

    public UserDTO createUser(User user) {
        usuarios.add(user);
        return new UserDTO(user.getNombre(), user.getApellido());
    }

    public List<User> getAllUsers() {
        return usuarios;
    }

    public User getUserById(Long id) {
        return usuarios.stream()
                       .filter(u -> u.getId().equals(id))
                       .findFirst()
                       .orElse(null);
    }
}


