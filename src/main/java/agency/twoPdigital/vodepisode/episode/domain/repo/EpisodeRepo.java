package agency.twoPdigital.vodepisode.episode.domain.repo;

import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;

import java.util.List;


public interface EpisodeRepo {
    EpisodeEntity createEpisode(EpisodeModel episodeModel) throws CreateFailureException;


    EpisodeEntity updateEpisode(Long id, EpisodeModel episodeModel) throws NotFoundException, EditFailureException;

    Boolean deleteEpisode(Long id) throws NotFoundException, DeleteFailureException;


    EpisodeEntity getEpisodeDetails(Long id) throws NotFoundException;

    List<EpisodeEntity> getEpisodeBySeasonId(Long seasonId) ;
    List<EpisodeEntity> getEpisodeBySeasonIdViewAction(Long seasonId) ;

    EpisodeEntity createEpisodeWithMedia(EpisodeModel episodeModel) throws NotFoundException;
}
