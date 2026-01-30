package src.servicio;

import src.modelo.Usuario;
import java.util.ArrayList;

public class AuthService {
    public static ArrayList<Usuario> usuarios = new ArrayList<>();

    static {
        usuarios.add(new Usuario("Admin General", "admin", "1234", "ADMIN"));
        usuarios.add(new Usuario("Carlos Supervisor", "super1", "1234", "SUPERVISOR"));
        usuarios.add(new Usuario("Jenny Ventas", "ventas1", "1234", "VENTAS"));
    }

    public static Usuario login(String user, String pass) {
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(user) && u.getPassword().equals(pass)) {
                return u;
            }
        }
        return null;
    }
}

