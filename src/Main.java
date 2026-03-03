import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição do curso");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JS");
        curso2.setDescricao("Descrição do curso JS");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();

        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("Descrição mentoria Java");
        mentoria.setData(LocalDate.now());

//        System.out.println(curso1);
//        System.out.println(curso2);
//        System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Devoloper");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devArthur = new Dev();
        devArthur.setNome("Arthur");
        devArthur.increverBootcamp(bootcamp);
        System.out.println("Conteúdos incritos: " + devArthur.getConteudosIncritos());
        devArthur.progredir();
        System.out.println("Conteúdos incritos: " + devArthur.getConteudosIncritos());
        System.out.println("Conteúdos Concluidos: " + devArthur.getConteudosConcluidos());
        System.out.println("XP: " + devArthur.calcularTotalXp());

        Dev devPaloma = new Dev();
        devPaloma.setNome("Paloma");
        devPaloma.increverBootcamp(bootcamp);
        System.out.println("Conteúdos incritos: " + devPaloma.getConteudosIncritos());
        devPaloma.progredir();
        System.out.println("Conteúdos incritos: " + devPaloma.getConteudosIncritos());
        System.out.println("Conteúdos Concluidos: " + devPaloma.getConteudosConcluidos());
        System.out.println("XP: " + devPaloma.calcularTotalXp());
    }
}
