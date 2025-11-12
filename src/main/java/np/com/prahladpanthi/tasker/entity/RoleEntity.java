package np.com.prahladpanthi.tasker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "role")
@Data
public class RoleEntity extends BaseEntity {

    private String name;
}
