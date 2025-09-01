package agency.twoPdigital.vodepisode.episode.application;

import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.domain.repo.EpisodeRepo;
import agency.twoPdigital.vodepisode.episode.domain.repo.MediaRepo;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;
import agency.twoPdigital.vodepisode.episode.utls.MapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class EpisodeService {
    @Autowired
    public EpisodeService(
            EpisodeRepo episodeRepo
            , MediaService mediaService
            , MapperService mapperService) {
        this.episodeRepo = episodeRepo;
        this.mediaService = mediaService;
        this.mapperService = mapperService;
    }

    public final EpisodeRepo episodeRepo;
    public final MediaService mediaService;
    public final MapperService mapperService;

    public EpisodeModel createEpisode(EpisodeModel episodeModel) throws CreateFailureException, NotFoundException {
        episodeModel.setId(null);
        EpisodeEntity addedEntity = episodeRepo.createEpisodeWithMedia(episodeModel);
        if(addedEntity.getMediaList() != null) {
            addedEntity.getMediaList().forEach(media -> media.setEpisode(null));
        }
        return mapperService.toEpisodeModel(addedEntity);
    }

    public EpisodeModel editEpisodeDetails(Long id, EpisodeModel episodeModel) throws NotFoundException, EditFailureException {
        episodeModel.setId(null);
        episodeModel.setMediaList(null);
        return mapperService.toEpisodeModel(episodeRepo.updateEpisode(id, episodeModel));
    }

    public boolean deleteEpisode(Long id) throws DeleteFailureException, NotFoundException {
        return episodeRepo.deleteEpisode(id);
    }

    public List<EpisodeModel> getEpisodeBySeasonId(Long seasonId) throws NotFoundException {
        List<EpisodeEntity> episodeEntities = episodeRepo.getEpisodeBySeasonId(seasonId);
        if(episodeEntities != null) {
            episodeEntities.forEach(episode -> episode.getMediaList().forEach(media -> media.setEpisode(null)));
        } else{
            throw new NotFoundException();
        }
        return episodeEntities.stream().map(mapperService::toEpisodeModel).toList();
    }
    public List<EpisodeModel> getEpisodeBySeasonIdForView(Long seasonId) throws NotFoundException {
        List<EpisodeEntity> episodeEntities = episodeRepo.getEpisodeBySeasonIdViewAction(seasonId);
        if(episodeEntities != null) {
            episodeEntities.forEach(episode -> episode.getMediaList().forEach(media -> media.setEpisode(null)));
        } else{
            throw new NotFoundException();
        }
        return episodeEntities.stream().map(mapperService::toEpisodeModel).toList();
    }

    public EpisodeModel getEpisodeDetails(Long id) throws NotFoundException {
        EpisodeEntity episodeEntity = episodeRepo.getEpisodeDetails(id);
        episodeEntity.getMediaList().forEach(media -> media.setEpisode(null));
        return mapperService.toEpisodeModel(episodeEntity);
    }
}
