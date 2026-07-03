package com.radian1001.projects.Lovable_clone.mapper;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    ProfileResponse toProfileResponseFromUserEntity(User user);
}
