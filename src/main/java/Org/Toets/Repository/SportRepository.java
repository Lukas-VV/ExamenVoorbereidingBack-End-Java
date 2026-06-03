package Org.Toets.Repository;

import Org.Toets.Model.Sport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SportRepository extends JpaRepository <Sport,Long>{

    List<Sport> findSportBySportPrice(int sportPrice);

    List<Sport> findSportBySportName(String sportName);
}
