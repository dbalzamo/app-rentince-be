package app.rentice.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name ="sal")
@Data
public class SAL {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idSAL;

        @Column(name = "project_name")
        private String project_name;

        @Column(name = "accounting_period")
        private String accounting_period;

        @Column(name = "wornout_days")
        private int wornout_days;

        @Column(name = "applied_rate")
        private Long applied_rate ;

        @Column(name = "total_sal")
        private Long totalSAL;

        @ManyToOne
        @JoinColumn(name = "contract", referencedColumnName = "idContract")
        Contract contract;

        @OneToMany(mappedBy = "sal")
        @JsonIgnore
        List<Activity> activityList;

}
