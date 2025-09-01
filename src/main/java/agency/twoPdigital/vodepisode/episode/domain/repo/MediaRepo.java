package agency.twoPdigital.vodepisode.episode.domain.repo;

import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;

import java.util.List;

public interface MediaRepo {
    MediaEntity createMedia(Long episodeId,MediaModel MediaModel) throws CreateFailureException, NotFoundException;


    MediaEntity updateMedia(Long id, MediaModel mediaModel) throws NotFoundException, EditFailureException;

    Boolean deleteMedia(Long id) throws NotFoundException, DeleteFailureException;

    MediaEntity getMediaDetails(Long id) throws NotFoundException;
    List<MediaEntity> getMediaDetailsByEpisodeId(Long episodeId ) throws NotFoundException;


}
