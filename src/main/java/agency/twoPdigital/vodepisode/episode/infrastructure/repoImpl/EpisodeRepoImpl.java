package agency.twoPdigital.vodepisode.episode.infrastructure.repoImpl;

import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.domain.repo.EpisodeRepo;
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
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
public class EpisodeRepoImpl implements EpisodeRepo {
    @Autowired
    public EpisodeRepoImpl(
            EpisodeSpringRepo episodeSpringRepo
            , MapperService mapperService
    ,MediaSpringRepo mediaSpringRepo) {
        this.episodeSpringRepo = episodeSpringRepo;
        this.mapperService = mapperService;
        this.mediaSpringRepo = mediaSpringRepo;
    }

    private final EpisodeSpringRepo episodeSpringRepo;
    private final MediaSpringRepo mediaSpringRepo;
    private final MapperService mapperService;

    @Override
    public EpisodeEntity createEpisode(EpisodeModel episodeModel) throws CreateFailureException {
        EpisodeEntity entity = mapperService.toEpisodeEntity(episodeModel);
        EpisodeEntity addedEntity;
        try {
            addedEntity = episodeSpringRepo.save(entity);
        } catch (Exception e) {
            throw new CreateFailureException();
        }
        return addedEntity;
    }



    @Override
    public EpisodeEntity updateEpisode(Long id, EpisodeModel episodeModel) throws NotFoundException, EditFailureException {
        EpisodeEntity foundedEntity = episodeSpringRepo.findById(id).orElseThrow(NotFoundException::new);
        LocalDateTime createdAt = foundedEntity.getCreatedAt();
        episodeModel.setId(id);
        EpisodeEntity editedEntity;
        try {
            editedEntity = episodeSpringRepo.save(mapperService.toEpisodeEntity(episodeModel));
            editedEntity.setCreatedAt(createdAt);
        } catch (Exception e) {
            throw new EditFailureException();
        }
        return editedEntity;
    }

    @Override
    public Boolean deleteEpisode(Long id) throws NotFoundException, DeleteFailureException {
        EpisodeEntity foundedEntity = episodeSpringRepo.findById(id).orElseThrow(NotFoundException::new);
        episodeSpringRepo.delete(foundedEntity);
        if (episodeSpringRepo.existsById(id)) {
            throw new DeleteFailureException();
        }
        return true;
    }

    @Override
    public EpisodeEntity getEpisodeDetails(Long id) throws NotFoundException {
        return episodeSpringRepo.findById(id).orElseThrow(NotFoundException::new);
    }

    @Override
    public List<EpisodeEntity> getEpisodeBySeasonId(Long seasonId) {
        return episodeSpringRepo.findBySeasonId(seasonId);
    }

    @Override
    public List<EpisodeEntity> getEpisodeBySeasonIdViewAction(Long seasonId) {
        return episodeSpringRepo.findBySeasonIdAndActivatedTrue(seasonId);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public EpisodeEntity createEpisodeWithMedia(EpisodeModel episodeModel) throws NotFoundException {
        List<MediaModel> tempMedia = new ArrayList<>(episodeModel.getMediaList());
        episodeModel.setMediaList(null);
        EpisodeEntity addedEntity = episodeSpringRepo.save(mapperService.toEpisodeEntity(episodeModel));
        tempMedia.forEach(mediaModel-> {
            MediaEntity mediaEntity = mapperService.toMediaEntity(mediaModel);
            mediaEntity.setEpisode(addedEntity);
            mediaSpringRepo.save(mediaEntity);
        });
        List<MediaEntity> mediaEntityList = mediaSpringRepo.findByEpisodeId(addedEntity.getId());
        addedEntity.setMediaList(mediaEntityList);
        return addedEntity;
    }
}
