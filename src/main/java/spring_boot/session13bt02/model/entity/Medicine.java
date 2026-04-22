package spring_boot.session13bt02.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicines")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id")
    private Long id;
    @Column(name = "medicine_name", length = 100)
    private String name;
    @Column(name = "medicine_unit")
    private String unit;
}
