package Service;

import java.util.ArrayList;
import Model.usuario;

public class UsuarioService {

    private ArrayList<usuario> usuarios =
            new ArrayList<>();

    public void adicionarUsuario(usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarUsuarios() {

        for (usuario u : usuarios) {
            System.out.println(u);
            System.out.println("----------------");
        }
    }

    public ArrayList<usuario> getUsuarios() {
        return usuarios;
    }
}
