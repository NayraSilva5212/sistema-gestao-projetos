package Model;

public class usuario {

    private String nome;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;
    private EnumPerfil perfil;

    public usuario(String nome, String cpf, String email,
                   String cargo, String login,
                   String senha, EnumPerfil perfil) {

        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.setSenha(senha);
        this.perfil = perfil;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getCargo() {
        return cargo;
    }

    public String getLogin() {
        return login;
    }

    public EnumPerfil getPerfil() {
        return perfil;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
               "\nCPF: " + cpf +
               "\nEmail: " + email +
               "\nCargo: " + cargo +
               "\nPerfil: " + perfil;
    }

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
}