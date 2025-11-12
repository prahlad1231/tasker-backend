package np.com.prahladpanthi.tasker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "task")
@Data
public class TaskEntity extends BaseEntity {

    private String title;

    private String description;

    private Date deadline;

    private List<String> labels;
}
