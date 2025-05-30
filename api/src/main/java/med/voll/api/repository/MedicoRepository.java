package med.voll.api.repository;

import med.voll.api.domain.medico.Medico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
                                                       //tipo da entidade
public interface MedicoRepository extends JpaRepository<Medico, Long> {
                                                               //tipo do atributo da chave primária da entidade
    Page<Medico> findAllByAtivoTrue(Pageable paginacao);

}
