package Teste;

import Dominio.Aluno;
import Dominio.Local;
import Dominio.Professor;
import Dominio.Seminario;

public class Testeexercicio {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Matheus", 24);
        Aluno aluno2 = new Aluno("Carlos", 45);
        Local local = new Local("Floramar");
        Professor professor = new Professor("Minato", "Sensei");
        Aluno[] alunosParaSeminario = {aluno1, aluno2};
        Seminario seminario = new Seminario("Invadir vila", local, alunosParaSeminario);
        Seminario[] seminariosDisponiveis = {seminario};

        professor.setSeminarios(seminariosDisponiveis);

        professor.imprime();

    }
}