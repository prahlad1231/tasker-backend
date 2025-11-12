package np.com.prahladpanthi.tasker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "user")
@Data
public class UserEntity extends BaseEntity {

    private String username;

    private String email;

    private String password;

    @OneToOne
    private RoleEntity roleEntity;
}
