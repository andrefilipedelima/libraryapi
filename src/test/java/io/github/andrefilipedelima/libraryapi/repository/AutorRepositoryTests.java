package io.github.andrefilipedelima.libraryapi.repository;

import io.github.andrefilipedelima.libraryapi.model.Autor;
import io.github.andrefilipedelima.libraryapi.model.GeneroLivro;
import io.github.andrefilipedelima.libraryapi.model.Livro;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTests {

    @Autowired
    AutorRepository autorRepository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    public void salvarTest() {
        Autor autor = new Autor();
        autor.setNome("Maria");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1958, 8, 27));

        var autorSalvo = autorRepository.save(autor);

        System.out.println("Autor Salvo: " +  autorSalvo.toString());
    }

    @Test
    public void atualizarTest() {
       var id = UUID.fromString("2e411530-dc2c-482a-bead-0bb6229e74f3");

       Optional<Autor> possivelAutor = autorRepository.findById(id);

       if(possivelAutor.isPresent()){
           Autor autorEncontrado = possivelAutor.get();

           System.out.println("Dados do Autor:");
           System.out.println(autorEncontrado);

           autorEncontrado.setNome("Jose");

           autorRepository.save(autorEncontrado);
       }

    }

    @Test
    public void listarTest() {
        List<Autor> lista = autorRepository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countTest() {
        System.out.println("Contagem de autores: " + autorRepository.count());
    }

    @Test
    public void deletePorIdTest() {
        var id = UUID.fromString("560afc09-6076-4260-a227-c80a55a43ebc");

        Optional<Autor> possivelAutor = autorRepository.findById(id);

        if(possivelAutor.isPresent()){
            autorRepository.deleteById(id);
            System.out.println("Autor excluído.");
        } else {
            System.out.println("Autor não encontrado.");
        }
    }

    @Test
    public void deleteTest() {
        var id = UUID.fromString("9cc6329d-4ab0-4d71-9264-66b2966ef514");

        Optional<Autor> possivelAutor = autorRepository.findById(id);

        if(possivelAutor.isPresent()){
            Autor autor = autorRepository.getReferenceById(id);
            autorRepository.delete(autor);
            System.out.println("Autor excluído.");
        } else {
            System.out.println("Autor não encontrado.");
        }
    }

    @Test
    void salvarAutorComLivrosTest() {
        Autor autor = new Autor();
        autor.setNome("Antony");
        autor.setNacionalidade("Americano");
        autor.setDataNascimento(LocalDate.of(1978, 8, 5));

        Livro livro = new Livro();
        livro.setIsbn("956687-84874");
        livro.setPreco(BigDecimal.valueOf(78.59));
        livro.setGenero(GeneroLivro.MISTERIO);
        livro.setTitulo("O Roubo da casa assombrada");
        livro.setDataPublicacao(LocalDate.of(2004, 3, 19));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setIsbn("455687-84874");
        livro2.setPreco(BigDecimal.valueOf(104.50));
        livro2.setGenero(GeneroLivro.FANTASIA);
        livro2.setTitulo("Em busca do macaco de ouro");
        livro2.setDataPublicacao(LocalDate.of(2006, 3, 20));
        livro2.setAutor(autor);

        autor.setLivros(new ArrayList<>());
        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        autorRepository.save(autor);
        livroRepository.saveAll(autor.getLivros());

    }

    @Test
    void listarLivrosPorAutor() {
        var id = UUID.fromString("9085b960-0edf-4059-b97f-a8c346e82e0d");
        var autor = autorRepository.findById(id).get();

        // buscar os livros do autor
        List<Livro> livrosLista = livroRepository.findByAutor(autor);
        autor.setLivros(livrosLista);

        autor.getLivros().forEach(System.out::println);
    }
}
