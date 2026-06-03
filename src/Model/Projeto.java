package Model;

public class Projeto {

    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataFim;
    private String status;
    private usuario gerente;

    public Projeto(String nome, String descricao,
                    String dataInicio, String dataFim,
                    String status, usuario gerente) {

        this.nome = nome;
        this.descricao = descricao;
        this.setDataInicio(dataInicio);
        this.setDataFim(dataFim);
        this.status = status;
        this.gerente = gerente;
    }

    @Override
    public String toString() {
        return "Projeto: " + nome +
               "\nDescrição: " + descricao +
               "\nStatus: " + status +
               "\nGerente: " + gerente.getNome();
    }

	public String getDataFim() {
		return dataFim;
	}

	public void setDataFim(String dataFim) {
		this.dataFim = dataFim;
	}

	public String getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(String dataInicio) {
		this.dataInicio = dataInicio;
	}
}