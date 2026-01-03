package io.github.andrefilipedelima.libraryapi.repository;

import io.github.andrefilipedelima.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTests {

    @Autowired
    AutorRepository repository;

    @Test
    public void salvarTest() {
        Autor autor = new Autor();
        autor.setNome("Maria");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1958, 8, 27));

        var autorSalvo = repository.save(autor);

        System.out.println("Autor Salvo: " +  autorSalvo.toString());
    }

    @Test
    public void atualizarTest() {
       var id = UUID.fromString("2e411530-dc2c-482a-bead-0bb6229e74f3");

       Optional<Autor> possivelAutor = repository.findById(id);

       if(possivelAutor.isPresent()){
           Autor autorEncontrado = possivelAutor.get();

           System.out.println("Dados do Autor:");
           System.out.println(autorEncontrado);

           autorEncontrado.setNome("Jose");

           repository.save(autorEncontrado);
       }

    }

    @Test
    public void listarTest() {
        List<Autor> lista = repository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countTest() {
        System.out.println("Contagem de autores: " + repository.count());
    }

    @Test
    public void deletePorIdTest() {
        var id = UUID.fromString("560afc09-6076-4260-a227-c80a55a43ebc");

        Optional<Autor> possivelAutor = repository.findById(id);

        if(possivelAutor.isPresent()){
            repository.deleteById(id);
            System.out.println("Autor excluído.");
        } else {
            System.out.println("Autor não encontrado.");
        }
    }

    @Test
    public void deleteTest() {
        var id = UUID.fromString("9cc6329d-4ab0-4d71-9264-66b2966ef514");

        Optional<Autor> possivelAutor = repository.findById(id);

        if(possivelAutor.isPresent()){
            Autor autor = repository.getReferenceById(id);
            repository.delete(autor);
            System.out.println("Autor excluído.");
        } else {
            System.out.println("Autor não encontrado.");
        }
    }
}
