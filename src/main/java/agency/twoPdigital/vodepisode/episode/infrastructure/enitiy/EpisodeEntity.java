package agency.twoPdigital.vodepisode.episode.infrastructure.enitiy;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "episodes")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString


public class EpisodeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int episodeNumber;
    private String title;
    private String description;
    private Long seasonId;

    @OneToMany(mappedBy = "episode", cascade = CascadeType.REMOVE,fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<MediaEntity> mediaList;

    private Boolean activated = false;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
