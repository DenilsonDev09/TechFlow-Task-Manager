public class Tarefa {

    //Atributos privados para proteger os dados.
    private int id;
    private String descricao;
    private boolean concluida;
    private  String prioridade;

    //Construtor usado para criar a tarefa com ID e Descrição
    public Tarefa(int id, String descricao, String prioridade){
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.concluida = false;
    }

    //Métodos Getter e Setter para acessar e modeficar os dados
    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida(){
        return concluida;
    }

    public String getPrioridade(){
        return prioridade;
    }

    //Método para marcar a tarefa como feita.
    public void concluir(){
        this.concluida = true;
    }

    //Método para exibir a tarefa formatada no terminal
    @Override
    public String toString(){
        String status = concluida ? "[Concluída]" : "[Pendente]";
        return  id + " - " + descricao + " (" + prioridade + ") " + status;
    }
}
