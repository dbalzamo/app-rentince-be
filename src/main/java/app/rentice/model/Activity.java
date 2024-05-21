package app.rentice.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "activity")
@Data
public class Activity{

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long idActivity;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "cost")
    private String cost;

    @ManyToOne
    @JoinColumn(name = "id_sal",referencedColumnName = "id_sal")
    private SAL sal;
}
