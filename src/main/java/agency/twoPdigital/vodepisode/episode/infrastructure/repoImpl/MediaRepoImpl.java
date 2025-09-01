package agency.twoPdigital.vodepisode.episode.infrastructure.repoImpl;


import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.domain.repo.MediaRepo;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.repo.EpisodeSpringRepo;
import agency.twoPdigital.vodepisode.episode.infrastructure.repo.MediaSpringRepo;
import agency.twoPdigital.vodepisode.episode.utls.MapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class MediaRepoImpl implements MediaRepo {
    @Autowired
    public MediaRepoImpl(
            MediaSpringRepo mediaSpringRepo
            , EpisodeSpringRepo episodeSpringRepo
            , MapperService mapperService) {
        this.mapperService = mapperService;
        this.mediaSpringRepo = mediaSpringRepo;
        this.episodeSpringRepo = episodeSpringRepo;
    }

    private final MediaSpringRepo mediaSpringRepo;
    private final EpisodeSpringRepo episodeSpringRepo;
    private final MapperService mapperService;

    @Override
    public MediaEntity createMedia(Long episodeId,MediaModel mediaModel) throws CreateFailureException, NotFoundException {
        EpisodeEntity foundedEpisodeEntity = episodeSpringRepo.findById(episodeId).orElseThrow(NotFoundException::new);
        MediaEntity entity = mapperService.toMediaEntity(mediaModel);
        entity.setEpisode(foundedEpisodeEntity);
        MediaEntity addedEntity;
        try {
            addedEntity = mediaSpringRepo.save(entity);
        } catch (Exception e) {
            throw new CreateFailureException();
        }
        return addedEntity;
    }

    @Override
    public MediaEntity updateMedia(Long id, MediaModel mediaModel) throws NotFoundException, EditFailureException {
        MediaEntity foundedMedia = mediaSpringRepo.findById(id).orElseThrow(NotFoundException::new);
        LocalDateTime createAt = foundedMedia.getCreatedAt();
        mediaModel.setId(foundedMedia.getId());
        MediaEntity editedEntity = mapperService.toMediaEntity(mediaModel);
        editedEntity.setEpisode(foundedMedia.getEpisode());
        try {
            editedEntity = mediaSpringRepo.save(editedEntity);
            editedEntity.setCreatedAt(createAt);
        } catch (Exception e) {
            throw new EditFailureException();
        }
        return editedEntity;
    }

    @Override
    public Boolean deleteMedia(Long id) throws NotFoundException, DeleteFailureException {
        MediaEntity foundedEntity = mediaSpringRepo.findById(id).orElseThrow(NotFoundException::new);
        mediaSpringRepo.delete(foundedEntity);
        if (mediaSpringRepo.existsById(id)) {
            throw new DeleteFailureException();
        }
        return true;
    }

    @Override
    public MediaEntity getMediaDetails(Long id) throws NotFoundException {
        return mediaSpringRepo.findById(id).orElseThrow(NotFoundException::new);
    }

    @Override
    public List<MediaEntity> getMediaDetailsByEpisodeId(Long episodeId) throws NotFoundException {
        return mediaSpringRepo.findByEpisodeId(episodeId);
    }
}
