import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TarefaTest {
    @Test
    public void verificaSeTarefaIniciaPendente(){
        Tarefa tarefa = new Tarefa(1, "Testar Sistema");
        tarefa.concluir();

        assertTrue(tarefa.isConcluida());
    }

    @Test
    public void verificaConclusaoDeTarrefa(){
        Tarefa tarefa = new Tarefa(2, "Finalizar entregue");
        tarefa.concluir();

        assertTrue(tarefa.isConcluida());
    }
}
