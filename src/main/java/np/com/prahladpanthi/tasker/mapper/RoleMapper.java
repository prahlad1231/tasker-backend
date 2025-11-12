package np.com.prahladpanthi.tasker.mapper;

import np.com.prahladpanthi.tasker.dto.RoleDto;
import np.com.prahladpanthi.tasker.entity.RoleEntity;
import np.com.prahladpanthi.tasker.mapper.base.GenericBaseMapper;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoleMapper extends GenericBaseMapper<RoleEntity, RoleDto> {
    public RoleMapper(ModelMapper modelMapper) {
        super(modelMapper, RoleEntity.class, RoleDto.class);
    }
}
