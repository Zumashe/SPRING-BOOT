
package tz.org.tirdo.zulfa1.Service;

import tz.org.tirdo.zulfa1.Dto.MenuDto;
import tz.org.tirdo.zulfa1.Model.Menu;
import tz.org.tirdo.zulfa1.Util.DataResponse;

import java.util.List;

public interface MenuService {
    DataResponse<Menu> findMenuById(Long id);
    DataResponse<Menu> createMenu(MenuDto menuDto);

    DataResponse<List<Menu>> findAllMenus();

    DataResponse<Menu> updateMenu(Long id, MenuDto menuDto);

    DataResponse<Menu> deleteMenu(Long id); //


}
