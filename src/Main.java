import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        float notaGeral;
        int i = 0, aux, idade, x = 0;
        String turma, nome, alunoRemovido;
        Scanner scan = new Scanner(System.in);
        List<Aluno> listaDeAlunos = new ArrayList<>(List.of(
                new Aluno("Pedro", 19, "4D", 2.0),
                new Aluno("Victor", 19, "2A", 9.5),
                new Aluno("Otavio", 18, "3C", 8.9),
                new Aluno("Maria Alice", 19, "4D", 8.5),
                new Aluno("Sarah", 20, "3C", 5.4)
        ));

    do {
            System.out.println("---------Menu---------\n1 - Adicionar novo aluno \n2 - Remover aluno"
                                + "\n3- Listar todos os alunos \n4 - Listar alunos e seus status");
            i = scan.nextInt();
            scan.nextLine();

            switch (i) {
                case 1:
                    System.out.print("Digite a quantidade de alunos que você deseja adicionar: ");
                    aux = scan.nextInt();
                    scan.nextLine();
                    for (i = 0; i < aux; i++) {
                        System.out.print("\nNome: ");
                        nome = scan.nextLine();

                        System.out.print("Idade: ");
                        idade = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Turma: ");
                        turma = scan.nextLine();

                        System.out.print("Nota: ");
                        notaGeral = scan.nextFloat();

                        listaDeAlunos.add(new Aluno(nome, idade, turma, notaGeral));
                    }
                    break;
                case 2:
                    System.out.println("Digite o nome completo de qual aluno você deseja remover: ");
                    alunoRemovido = scan.nextLine();
                    for (Aluno aluno : listaDeAlunos) {
                        if (aluno.getNome().equals(alunoRemovido)) {
                            listaDeAlunos.remove(aluno);
                            System.out.println("Aluno removido com sucesso!");
                            break;
                        }
                    }
                case 3:
                    System.out.println("Lista:");
                    for (Aluno aluno : listaDeAlunos) {
                        System.out.println(aluno);
                    }
                    break;
                case 4:
                    System.out.println("Digite de qual turma você deseja saber: ");
                    turma = scan.nextLine();
                    for (Aluno aluno : listaDeAlunos) {
                        if (aluno.getTurma().equals(turma)) {
                            if (aluno.getNotaGeral() < 6.0) {
                                System.out.println(aluno + " reprovado");
                            } else {
                                System.out.println(aluno + " aprovado");
                            }
                        }
                    }
                    break;
                }
        System.out.println("Digite 0 para continuar:");
            x = scan.nextInt();
            scan.nextLine();
        } while (x == 0);
    }
}