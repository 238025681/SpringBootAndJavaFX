package bg.elkabel.low.services;

import org.springframework.stereotype.Service;

import bg.elkabel.low.models.AdminsDTO;
import bg.elkabel.low.repository.UserRepository;

@Service
public class UserServices {
    
    private final  UserRepository repository;

    UserServices(UserRepository repository) {
        this.repository = repository;
    }

    public Boolean exist(AdminsDTO adminsDTO) {

        return repository.existsByNameAndPassword(adminsDTO.getUsername(), adminsDTO.getPassword());
    }

}
