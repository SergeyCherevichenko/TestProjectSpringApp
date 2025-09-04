package uz.cherevichenkosn.cafeordersystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.cherevichenkosn.cafeordersystem.entity.Client;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByName(String name);
    Optional<Client> findByPhoneNumber(String phoneNumber);
    Optional<Client> findByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsByEmail(String email);


    // сортировки:
    List<Client> findAllByOrderByNameAsc();
    List<Client> findAllByOrderByIdAsc();
}




