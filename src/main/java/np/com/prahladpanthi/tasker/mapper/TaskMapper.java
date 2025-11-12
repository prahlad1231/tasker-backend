package np.com.prahladpanthi.tasker.mapper;

import np.com.prahladpanthi.tasker.dto.TaskDto;
import np.com.prahladpanthi.tasker.entity.TaskEntity;
import np.com.prahladpanthi.tasker.mapper.base.GenericBaseMapper;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TaskMapper extends GenericBaseMapper<TaskEntity, TaskDto> {

    public TaskMapper(ModelMapper modelMapper) {
        super(modelMapper, TaskEntity.class, TaskDto.class);
    }
}
