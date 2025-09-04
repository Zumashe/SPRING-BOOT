package tz.org.tirdo.zulfa1.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tz.org.tirdo.zulfa1.Dto.MenuDto;
import tz.org.tirdo.zulfa1.Model.Menu;
import tz.org.tirdo.zulfa1.Repository.MenuRepository;
import tz.org.tirdo.zulfa1.Util.DataResponse;
import tz.org.tirdo.zulfa1.Util.ResponseCode;

import java.util.List;
import java.util.Optional;

@Service
public class MenuServiceImpl implements MenuService {

    private static final Logger logger = LoggerFactory.getLogger(MenuServiceImpl.class);

    @Resource
    MenuRepository menuRepository;

    @Resource
    ObjectMapper objectMapper;

    @Override
    public DataResponse<Menu> createMenu(MenuDto menuDto) {
        DataResponse<Menu> dataResponse = new DataResponse<>();
        try {
            // Check if menu item with same name exists
//            logger.error(objectMapper.writeValueAsString(MenuDto));
            Menu existingMenu =null;
            if (existingMenu != null) {
                throw new Exception("Item name already exists");
            }

            if (menuDto.getItemName() == null || menuDto.getItemName().isEmpty()) {
                throw new Exception("Item name is required");
            }

            if (menuDto.getDescription() == null || menuDto.getDescription().isEmpty()) {
                throw new Exception("Description is required");
            }

            if (menuDto.getCategory() == null || menuDto.getCategory().isEmpty()) {
                throw new Exception("Category is required");
            }

            Menu menu = new Menu();
            menu.setItemName(menuDto.getItemName());
            menu.setDescription(menuDto.getDescription());
            menu.setPrice(menuDto.getPrice());
            menu.setCategory(menuDto.getCategory());
            menu.setAvailable(menuDto.isAvailable());


            menu = menuRepository.save(menu);

            dataResponse.setCode(ResponseCode.SUCCESS);
            dataResponse.setData(menu);
            dataResponse.setMessage("Menu created successfully");
            dataResponse.setStatus("SUCCESS");

        } catch (Exception e) {
            dataResponse.setCode(ResponseCode.ERROR);
            dataResponse.setData(null);
            dataResponse.setMessage(e.getMessage());
            dataResponse.setStatus("ERROR");
            logger.error("Error creating menu: {}", e.getMessage());
        }
        return dataResponse;
    }

    @Override
    public DataResponse<List<Menu>> findAllMenus() {
        DataResponse<List<Menu>> dataResponse = new DataResponse<>();
        try {
            List<Menu> menus = menuRepository.findAll();
            dataResponse.setCode(ResponseCode.SUCCESS);
            dataResponse.setData(menus);
            dataResponse.setMessage("Menus retrieved successfully");
            dataResponse.setStatus("SUCCESS");
        } catch (Exception e) {
            dataResponse.setCode(ResponseCode.ERROR);
            dataResponse.setData(null);
            dataResponse.setMessage(e.getMessage());
            dataResponse.setStatus("ERROR");
            logger.error("Error retrieving menus: {}", e.getMessage());
        }
        return dataResponse;
    }

    @Override
    public DataResponse<Menu> updateMenu(Long id, MenuDto menuDto) {
        DataResponse<Menu> dataResponse = new DataResponse<>();
        try {
            Menu existingMenu = menuRepository.findById(id).orElse(null);
            if (existingMenu == null) {
                throw new Exception("Menu item not found");
            }

            // Check if new item_name conflicts with another menu item
            Menu menuWithSameName =null; // menuRepository.findByItemName(menuDto.getItemName());
            if (menuWithSameName != null && !existingMenu.getItemName().equalsIgnoreCase(menuDto.getItemName())) {
                throw new Exception("Item name already exists");
            }

            if (menuDto.getItemName() == null || menuDto.getItemName().isEmpty()) {
                throw new Exception("Item name is required");
            }

            if (menuDto.getDescription() == null || menuDto.getDescription().isEmpty()) {
                throw new Exception("Description is required");
            }

            if (menuDto.getCategory() == null || menuDto.getCategory().isEmpty()) {
                throw new Exception("Category is required");
            }

            existingMenu.setItemName(menuDto.getItemName());
            existingMenu.setDescription(menuDto.getDescription());
            existingMenu.setPrice(menuDto.getPrice());
            existingMenu.setCategory(menuDto.getCategory());
            existingMenu.setAvailable(menuDto.isAvailable());


            existingMenu = menuRepository.save(existingMenu);

            dataResponse.setCode(ResponseCode.SUCCESS);
            dataResponse.setData(existingMenu);
            dataResponse.setMessage("Menu updated successfully");
            dataResponse.setStatus("SUCCESS");

        } catch (Exception e) {
            dataResponse.setCode(ResponseCode.ERROR);
            dataResponse.setData(null);
            dataResponse.setMessage(e.getMessage());
            dataResponse.setStatus("ERROR");
            logger.error("Error updating menu: {}", e.getMessage());
        }
        return dataResponse;
    }




    @Override
    public DataResponse<Menu> deleteMenu(Long id) {
        DataResponse<Menu> dataResponse = new DataResponse<>();
        try {
            Menu menu = menuRepository.findById(id).orElse(null);
            if (menu == null) {
                throw new Exception("Menu item not found");
            }

            menuRepository.deleteById(id);

            dataResponse.setCode(ResponseCode.SUCCESS);
            dataResponse.setMessage("Menu deleted successfully");
            dataResponse.setStatus("SUCCESS");
            dataResponse.setData(menu);

        } catch (Exception e) {
            dataResponse.setCode(ResponseCode.ERROR);
            dataResponse.setMessage(e.getMessage());
            dataResponse.setStatus("ERROR");
            dataResponse.setData(null);
            logger.error("Error deleting menu: {}", e.getMessage());
        }
        return dataResponse;
    }

//
//    @Override
//  public DataResponse<Menu> findMenuById(Long id) {
//        return null;
//    }

    @Override
    public DataResponse<Menu> findMenuById(Long id) {
        DataResponse<Menu> dataResponse = new DataResponse<>();
        try {
            Optional<Menu> menu = menuRepository.findById(id);
            if (menu.isEmpty()) {
                throw new Exception("Menu item not found");
            }

            dataResponse.setCode(ResponseCode.SUCCESS);
            dataResponse.setData(menu.get());
            dataResponse.setMessage("Menu retrieved successfully");
            dataResponse.setStatus("SUCCESS");

        } catch (Exception e) {
            dataResponse.setCode(ResponseCode.ERROR);
            dataResponse.setData(null);
            dataResponse.setMessage(e.getMessage());
            dataResponse.setStatus("ERROR");
            logger.error("Error retrieving menu: {}", e.getMessage());
        }
        return dataResponse;
    }
}
