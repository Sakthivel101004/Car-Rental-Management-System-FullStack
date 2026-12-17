package carrentalpackage.CarRental.Service;

import carrentalpackage.CarRental.DTO.AdminDTO;
import carrentalpackage.CarRental.Entity.AdminEntity;
import carrentalpackage.CarRental.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    public String adminlogin(AdminDTO adminDTO) {
        AdminEntity adminEntity = new AdminEntity(adminDTO.getId(),adminDTO.getRole(),adminDTO.getPassword());
        adminRepository.save(adminEntity);
        return "data inserted"; 
    }

    public List<AdminDTO> displayAllAdmin() {
        List<AdminEntity>adata= adminRepository.findAll();

            List<AdminDTO> data=new ArrayList<AdminDTO>();

            for(AdminEntity all:adata){
                AdminDTO adminDTO=new AdminDTO();
                adminDTO.setSerialno(all.getSerialno());
                adminDTO.setId(all.getId());
                adminDTO.setRole(all.getRole());
                adminDTO.setPassword("Nil");
                data.add(adminDTO);


            }
            return data;
    }

    public List<AdminDTO> displaybyid(int id){
      Optional<AdminEntity> iddata =adminRepository.findById(id);
        List<AdminDTO> data=new ArrayList<AdminDTO>();
        if(iddata.isPresent()){
            AdminEntity adminEntity=iddata.get();
            AdminDTO adminDTO=new AdminDTO(adminEntity.getSerialno(),adminEntity.getId(),adminEntity.getRole(),null);
            data.add(adminDTO);
            return data;
        }
        else{
            AdminDTO adminDTO=new AdminDTO(0,null,null,null);
            data.add(adminDTO);
            return data;
        }

    }

    public String allowlogin(String id,String password){
        Optional<AdminEntity>data =adminRepository.findByIdAndPassword(id,password);
        if(data.isPresent()){
            return "login successfully";
        }
        return "login failed";

    }
}
