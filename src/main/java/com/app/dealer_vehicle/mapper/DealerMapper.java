package com.app.dealer_vehicle.mapper;

import com.app.dealer_vehicle.dto.DealerWithUserDTO;
import com.app.dealer_vehicle.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DealerMapper {


    @Mapping(source = "dealerProfile", target = "dealerProfile")
    @Mapping(source = ".", target = "user") // the dot is a placeholder for the current object (user)
    DealerWithUserDTO toDealerWithUserDTO(User user);
}
