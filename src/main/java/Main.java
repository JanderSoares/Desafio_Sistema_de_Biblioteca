import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println();
        Usuario user1=new Usuario(1L, "Jander Soares", "jander.jandersoares@gmail.com", "Aluno");
        System.out.println(user1.toString());
        Usuario user2=new Usuario(2L, "Vanusa Gomes", "vanusagomes@gmail.com", "Professor");
        System.out.println(user2.toString());
        System.out.println();

        Autor a1=new Autor(1L, "Autor 1", "Brasileiro");
        System.out.println(a1.toString());
        Autor a2=new Autor(2L, "Autor 2", "Argentino");
        System.out.println(a2.toString());
        System.out.println();

        Livro l1=new Livro(1L, "Título 1", "a1a1a1a1a1a1a1a1", 1997, 10, a1);
        System.out.println(l1.toString());
        Livro l2=new Livro(2L, "Título 2", "b2b2b2b2b2b2b2b2", 1987, 10, a2);
        System.out.println(l2.toString());
        System.out.println();

        Emprestimo e1=new Emprestimo(1L, user1, l1, LocalDate.now(), LocalDate.now().plusDays(user1.duracao()));
        System.out.println(e1.toString());
        System.out.println(l1);
        System.out.println();
        Emprestimo e2=new Emprestimo(2L, user2, l2, LocalDate.now(), LocalDate.now().plusDays(user2.duracao()));
        System.out.println(e2);
        System.out.println(l2);
        System.out.println();
        Emprestimo e3=new Emprestimo(3L, user1, l2, LocalDate.now(), LocalDate.now().plusDays(user1.duracao()));
        System.out.println(e3);
        System.out.println(l2);
    }
}
