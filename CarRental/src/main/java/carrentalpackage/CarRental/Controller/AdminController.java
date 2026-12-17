package carrentalpackage.CarRental.Controller;

import carrentalpackage.CarRental.DTO.AdminDTO;
import carrentalpackage.CarRental.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @PostMapping("/reg")
    public String Admindata(@RequestBody AdminDTO adminDTO) {

        return adminService.adminlogin(adminDTO);
    }
    @GetMapping("/displayadmin")
    public List<AdminDTO> displayAll(){
        return adminService.displayAllAdmin();
    }
    @GetMapping("/databyid/{id}")
    public List<AdminDTO> displaybyid(@PathVariable(name="id") int id){
        return adminService.displaybyid(id);

    }


    @PostMapping("/login")
    public String login(@RequestBody AdminDTO adminDTO){

        return adminService.allowlogin(adminDTO.getId(),adminDTO.getPassword());
    }
}
