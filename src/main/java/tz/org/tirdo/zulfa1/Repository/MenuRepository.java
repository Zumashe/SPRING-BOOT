

package tz.org.tirdo.zulfa1.Repository;

import org.springframework.stereotype.Repository;
import tz.org.tirdo.zulfa1.Model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    Menu findByItemName(String itemName);

}
