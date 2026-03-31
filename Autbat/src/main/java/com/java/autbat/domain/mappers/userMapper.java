package com.java.autbat.domain.mappers;

import com.java.autbat.domain.models.Usermodel;
import com.java.autbat.infra.entities.userEntitys;

public interface userMapper {
    public static userEntitys toEntity(Usermodel usermodel) {
        if (usermodel == null) return null;
        userEntitys e = new userEntitys();
        if (usermodel.getId() != null) {
            e.setId(usermodel.getId());
        }
        e.setEmail(usermodel.getEmail());
        e.setPassword(usermodel.getPassword());

        return e;

    }
    public static Usermodel toModel(userEntitys entity) {
        if (entity == null) return null;
        Usermodel m = new Usermodel();
        m.setId(entity.getId());
        m.setEmail(entity.getEmail());
        m.setPassword(entity.getPassword());
        return m;
    }
    public static void updateEntityFromModel(userEntitys entity, Usermodel model) {
        if (entity == null || model == null) return;
        if (model.getId() != null) {
            entity.setId(model.getId());
        }
        entity.setEmail(model.getEmail());
        entity.setPassword(model.getPassword());
    }
}
