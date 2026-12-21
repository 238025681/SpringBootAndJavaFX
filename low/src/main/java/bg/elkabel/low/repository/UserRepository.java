package bg.elkabel.low.repository;

import bg.elkabel.low.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Admin, Long> {
    Admin findByName(String name);

    Admin findByNameAndPassword(String name, String password);

    Boolean existsByNameAndPassword(String name, String password);

}
