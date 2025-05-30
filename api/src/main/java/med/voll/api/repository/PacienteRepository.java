package med.voll.api.repository;

import med.voll.api.domain.paciente.Paciente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

                                                         //tipo da entidade
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
                                                                    //tipo do atributo da chave primária da entidade
         Page<Paciente> findAllByAtivoTrue(Pageable paginacao);
}
