public class Main {
    public static void main(String[] args) {
        System.out.println("=== TechFlow Solutions - Sistema de Gestão de Tarefas ===\n");

        // 1. Criando tarefas com diferentes níveis de prioridade
        Tarefa tarefa1 = new Tarefa(1, "Configurar Servidor de Produção", "Alta");
        Tarefa tarefa2 = new Tarefa(2, "Atualizar Documentação de Rede", "Média");
        Tarefa tarefa3 = new Tarefa(3, "Limpeza de Logs Antigos", "Baixa");

        // 2. Exibindo as tarefas criadas (Estado Inicial)
        System.out.println("Tarefas Pendentes:");
        System.out.println(tarefa1);
        System.out.println(tarefa2);
        System.out.println(tarefa3);

        // 3. Simulando o fluxo de trabalho (Concluindo uma tarefa)
        System.out.println("\n--- Atualizando Status ---");
        tarefa1.concluir();
        System.out.println("Tarefa concluída com sucesso: " + tarefa1.getDescricao());

        // 4. Exibindo o estado final do sistema
        System.out.println("\nEstado Atual do Painel:");
        System.out.println(tarefa1);
        System.out.println(tarefa2);
        System.out.println(tarefa3);
    }
}