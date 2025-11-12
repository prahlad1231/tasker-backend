package np.com.prahladpanthi.tasker.mapper.base;

import java.util.List;

public interface IGenericBaseMapper<T, DTO> {

    DTO mapToDto(T entity);

    List<DTO> mapToDto(List<T> entityList);

    T mapToEntity(DTO dto);

    List<T> mapToEntity(List<DTO> dtoList);
}
