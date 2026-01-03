package io.github.andrefilipedelima.libraryapi.repository;

import io.github.andrefilipedelima.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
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
       var id = UUID.fromString("560afc09-6076-4260-a227-c80a55a43ebc");

       Optional<Autor> possivelAutor = repository.findById(id);

       if(possivelAutor.isPresent()){
           Autor autorEncontrado = possivelAutor.get();

           System.out.println("Dados do Autor:");
           System.out.println(autorEncontrado);

           autorEncontrado.setNome("Jose");

           repository.save(autorEncontrado);
       }

    }
}
