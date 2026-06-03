package Model;

import java.util.ArrayList;

public class Equipe {

    private String nome;
    private String descricao;

    private ArrayList<usuario> membros =
            new ArrayList<>();

    public Equipe(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public void adicionarMembro(usuario usuario) {
        membros.add(usuario);
    }

    @Override
    public String toString() {

        String texto = "Equipe: " + nome +
                        "\nDescrição: " + descricao;

        texto += "\nMembros:";

        for (usuario u : membros) {
            texto += "\n- " + u.getNome();
        }

        return texto;
    }
}
