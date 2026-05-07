import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TarefaTest {
    @Test
    public void verificaSeTarefaIniciaPendente(){
        Tarefa tarefa = new Tarefa(1, "Carga Frágil", "Alta");
        tarefa.concluir();

        assertEquals("Alta", tarefa.getPrioridade());
        assertTrue(tarefa.isConcluida());
    }

    @Test
    public void verificaConclusaoDeTarrefa(){
        Tarefa tarefa = new Tarefa(2, "Entrega Padrão", "Baixa");
        tarefa.concluir();

        assertTrue(tarefa.isConcluida());
    }
}
