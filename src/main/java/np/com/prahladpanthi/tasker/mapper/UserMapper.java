package np.com.prahladpanthi.tasker.mapper;

import np.com.prahladpanthi.tasker.dto.UserDto;
import np.com.prahladpanthi.tasker.entity.UserEntity;
import np.com.prahladpanthi.tasker.mapper.base.GenericBaseMapper;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserMapper extends GenericBaseMapper<UserEntity, UserDto> {


    public UserMapper(ModelMapper modelMapper) {
        super(modelMapper, UserEntity.class, UserDto.class);
    }
}
