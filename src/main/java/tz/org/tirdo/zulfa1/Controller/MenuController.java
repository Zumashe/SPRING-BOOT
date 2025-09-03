//package tz.org.tirdo.zulfa1.Controller;
//
//public class MenuController {
//}
package tz.org.tirdo.zulfa1.Controller;

import jakarta.annotation.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import tz.org.tirdo.zulfa1.Dto.MenuDto;
import tz.org.tirdo.zulfa1.Model.Menu;
import tz.org.tirdo.zulfa1.Service.MenuService;
import tz.org.tirdo.zulfa1.Util.DataResponse;
import java.util.List;

@RestController
@RequestMapping("/api/v1/menus")
public class MenuController {

    @Resource
    MenuService menuService;

    //  Get all menu items
    @GetMapping("/findAllMenus")
    public DataResponse<List<Menu>> findAllMenus() {
        return menuService.findAllMenus();
    }

    // Create a new menu item
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public DataResponse<Menu> createMenu(@RequestBody MenuDto menuDto) {
        return menuService.createMenu(menuDto);
    }

    // Update a menu item by ID
    @PutMapping(
            value = "/update/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public DataResponse<Menu> updateMenu(@PathVariable Long id, @RequestBody MenuDto menuDto) {
        return menuService.updateMenu(id, menuDto);
    }

    //  Delete a menu item by ID
    @DeleteMapping(value = "/delete/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public DataResponse<Menu> deleteMenu(@PathVariable Long id) {
        return menuService.deleteMenu(id);
    }
}
