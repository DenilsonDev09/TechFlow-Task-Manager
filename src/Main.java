public class Main {
    public static void main(String[] args) {

        Tarefa tarefa = new Tarefa(1, "Entregar Carga no Setor A");
        System.out.println("Antes: " + tarefa);

        tarefa.concluir();
        System.out.println("Depois: " + tarefa);

    }
}