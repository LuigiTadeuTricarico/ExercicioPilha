package model;

public class Aluno extends Pessoa {

    private String curso;

    public Aluno(int id, String nome, String curso) {
        super(id, nome);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
               " Nome: " + getNome() +
               " Curso: " + curso;
    }
}