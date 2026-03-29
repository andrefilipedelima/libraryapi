package io.github.andrefilipedelima.libraryapi.repository;

import io.github.andrefilipedelima.libraryapi.model.Autor;
import io.github.andrefilipedelima.libraryapi.model.GeneroLivro;
import io.github.andrefilipedelima.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository livroRepository;

    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarTest() {
        Livro livro = new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Outro Livro");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 10));

        Autor autor = autorRepository.findById(UUID.fromString("15fa28d8-488b-4cce-b52b-bbfeb1e08a8a")).orElse(null);

        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void salvarAutorELivroTest() {
        Autor autor = new Autor();
        autor.setNome("Mary");
        autor.setNacionalidade("Americana");
        autor.setDataNascimento(LocalDate.of(1988, 5, 10));
        autorRepository.save(autor);

        Livro livro = new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Other Book");
        livro.setDataPublicacao(LocalDate.of(2010, 1, 10));
        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void salvarCascadeTest() {
        Autor autor = new Autor();
        autor.setNome("George");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1987, 2, 26));

        Livro livro = new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Outro Livro");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 10));
        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void atualizarAutorDoLivro() {
        UUID id = UUID.fromString("3cab4bae-d347-4363-96fa-13cb393f1eab");
        Livro livroParaAtualizar = livroRepository.findById(id).orElse(null);

        UUID idAutor = UUID.fromString("0a83e615-09a1-4ba0-9270-b13c405d0e24");
        Autor novoAutor = autorRepository.findById(idAutor).orElse(null);

        livroParaAtualizar.setAutor(novoAutor);

        livroRepository.save(livroParaAtualizar);
    }

    @Test
    void deletarPorId() {
        UUID id = UUID.fromString("3cab4bae-d347-4363-96fa-13cb393f1eab");
        livroRepository.deleteById(id);
    }

    @Test
    //@Transactional // trazer dados do autor quando usa FetchType.LAZY
    void buscarLivroTest() {
        UUID id = UUID.fromString("e5cc71a2-3ce7-422e-986b-832d70c4be18");
        Livro livro =livroRepository.findById(id).orElse(null);

        System.out.println("Livro:");
        System.out.println(livro.getTitulo());
        System.out.println("Autor:");
        System.out.println(livro.getAutor().getNome());
    }

    @Test
    void pesquisaPorTituloTest() {
        List<Livro> lista = livroRepository.findByTitulo("O Roubo da casa assombrada");
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisaPorISBNTest() {
        Livro livro = livroRepository.findByIsbn("90887-84874");
        System.out.println(livro);
    }

    @Test
    void pesquisaPorTituloAndPrecoTest() {
        var preco = BigDecimal.valueOf(100.00);
        var tituloPesquisa = "Outro Livro";

        List<Livro> lista = livroRepository.findByTituloAndPreco(tituloPesquisa, preco);
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisaPorTituloOrISBNTest() {
        var isbn = "90887-84875";
        var tituloPesquisa = "Outro Livro";

        List<Livro> lista = livroRepository.findByTituloOrIsbnOrderByTitulo(tituloPesquisa, isbn);
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorIntervaloDataPublicacaoTest() {
        var inicio = LocalDate.of(1980, 1, 9);
        var fim = LocalDate.of(1980, 2, 10);

        List<Livro> lista = livroRepository.findByDataPublicacaoBetween(inicio, fim);
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorTituloLike() {
        var titulo = "ou";

        List<Livro> lista = livroRepository.findByTituloContainingIgnoreCase(titulo);
        lista.forEach(System.out::println);
    }

    @Test
    void listarLivrosComQueryJPQL() {
        List<Livro> lista = livroRepository.listarTodosOrdenadoPorTituloAndPreco();
        lista.forEach(System.out::println);
    }

    @Test
    void listarAutoresDosLivros() {
        List<Autor> lista = livroRepository.listarAutoresDosLivros();
        lista.forEach(System.out::println);
    }

    @Test
    void listarTitulosNaoRepetidosDosLivros() {
        List<String> lista = livroRepository.listarNomesDiferentesLivros();
        lista.forEach(System.out::println);
    }

    @Test
    void listarGenerosDeLivrosAutoresBrasileiros() {
        List<String> lista = livroRepository.listarGenerosAutoresBrasileiros();
        lista.forEach(System.out::println);
    }

}