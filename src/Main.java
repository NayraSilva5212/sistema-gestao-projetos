import Model.*;
import Service.*;

public class Main {

    public static void main(String[] args) {

        UsuarioService usuarioService =
                new UsuarioService();

        usuario gerente = new usuario(
                "Nayra Silva",
                "12345678900",
                "nayra@email.com",
                "Gerente de Projetos",
                "nayra",
                "123",
                EnumPerfil.GERENTE
        );

        usuarioService.adicionarUsuario(gerente);

        usuarioService.listarUsuarios();
    }
}