package com.java.autbat.domain.services;

import com.java.autbat.domain.mappers.userMapper;
import com.java.autbat.domain.models.Usermodel;
import com.java.autbat.infra.entities.userEntitys;
import com.java.autbat.infra.repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class userservice {
    @Autowired
    private Userrepository userrepository;

    public String CreateUsers(Usermodel usermodel) {
        if (usermodel == null ) {
            return "invalid user" ;
        }
        userEntitys UserEntity = userMapper.toEntity(usermodel);

        userEntitys saved = userrepository.save(UserEntity);

        usermodel.setId(saved.getId());

        return "user created with id" +  saved.getId();
    }

    public Iterable<Usermodel> getAllUsers() {
        List<userEntitys> entities = userrepository.findAll();
        List<Usermodel> result = new ArrayList<>();

        for (userEntitys e : entities) {
            result.add(userMapper.toModel(e));
        }   

        return result;
    }


    public Usermodel GetByemail(String email) {
        Optional<userEntitys> opt = userrepository.findByEmail((email));
        if (opt.isEmpty()) return null;
        // usa o mapper para converter entity -> model
        return userMapper.toModel(opt.get());
    }

    public boolean DeleteUser(Long id) {
        if (!userrepository.existsById(id)) return false;
        userrepository.deleteById(id);
        return true;
    }

    public Usermodel UpdateUser(Usermodel userModel) {
        if (userModel == null || userModel.getId() == null) return null;
        Optional<userEntitys> opt = userrepository.findById(userModel.getId());
        if (opt.isEmpty()) return null;
        userEntitys entity = opt.get();

        // usa o mapper para aplicar as alterações no entity sem perder o id
        userMapper.updateEntityFromModel(entity, userModel);

        userEntitys saved = userrepository.save(entity);
        return userMapper.toModel(saved);
    }

    public Iterable<Usermodel> GetAllUsers() {
        return null;
    }
}
