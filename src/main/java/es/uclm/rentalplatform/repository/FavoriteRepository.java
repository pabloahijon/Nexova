package es.uclm.rentalplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.uclm.rentalplatform.domain.Favorite;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    List<Favorite> findByUserEmail(String email);

    Optional<Favorite> findByUserEmailAndPropertyId(String email, Long propertyId);

    boolean existsByUserEmailAndPropertyId(String email, Long propertyId);
}
