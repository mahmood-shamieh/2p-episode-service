package agency.twoPdigital.vodepisode.episode.infrastructure.repo;

import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaSpringRepo extends JpaRepository<MediaEntity,Long> {
    List<MediaEntity> findByEpisodeId(Long episodeId);

}
