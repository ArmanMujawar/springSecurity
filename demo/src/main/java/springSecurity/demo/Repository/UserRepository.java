package springSecurity.demo.Repository;

import org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import springSecurity.demo.Entity.User;
import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

}