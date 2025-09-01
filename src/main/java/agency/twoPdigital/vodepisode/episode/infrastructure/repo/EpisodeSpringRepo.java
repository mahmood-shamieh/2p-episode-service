package agency.twoPdigital.vodepisode.episode.infrastructure.repo;

import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EpisodeSpringRepo extends JpaRepository<EpisodeEntity,Long> {
    List<EpisodeEntity> findBySeasonId(Long seasonId);
    @Query(
            value = "SELECT DISTINCT e.* " +
                    "FROM episodes e " +
                    "LEFT JOIN media m ON e.id = m.episode_id " +
                    "WHERE e.season_id = :seasonId " +
                    "AND m.activated = true",
            nativeQuery = true
    )
    List<EpisodeEntity> findBySeasonIdAndActivatedTrue(@Param("seasonId")Long seasonId);
}
