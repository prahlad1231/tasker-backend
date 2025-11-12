package np.com.prahladpanthi.tasker.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class TaskDto extends BaseDto {

    private String title;

    private String description;

    private Date deadline;

    private List<String> labels;
}
