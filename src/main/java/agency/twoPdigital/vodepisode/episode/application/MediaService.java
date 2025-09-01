package agency.twoPdigital.vodepisode.episode.application;

import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.domain.repo.MediaRepo;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;
import agency.twoPdigital.vodepisode.episode.utls.MapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MediaService {
    @Autowired
    public MediaService(
            MediaRepo mediaRepo
            , MapperService mapperService) {
        this.mediaRepo = mediaRepo;
        this.mapperService = mapperService;
    }

    private final MediaRepo mediaRepo;
    private final MapperService mapperService;

    public MediaModel createMedia(Long episodeId, MediaModel mediaModel) throws CreateFailureException, NotFoundException {
        mediaModel.setId(null);
        MediaEntity addedEntity = mediaRepo.createMedia(episodeId, mediaModel);
        if (addedEntity.getEpisode() != null && addedEntity.getEpisode().getMediaList() != null) {
            addedEntity.getEpisode().setMediaList(null);
        }
        return mapperService.toMediaModel(addedEntity);
    }

    public MediaModel updateMedia(Long id, MediaModel mediaModel) throws NotFoundException, EditFailureException {
        mediaModel.setEpisode(null);
        MediaEntity editedEntity = mediaRepo.updateMedia(id, mediaModel);
        if (editedEntity.getEpisode() != null && editedEntity.getEpisode().getMediaList() != null) {
            editedEntity.getEpisode().setMediaList(null);
        }
        return mapperService.toMediaModel(editedEntity);
    }

    public Boolean deleteMedia(Long id) throws DeleteFailureException, NotFoundException {
        return mediaRepo.deleteMedia(id);
    }

    public MediaModel getMediaDetails(Long id) throws NotFoundException {
        MediaEntity foundedMedia = mediaRepo.getMediaDetails(id);
        if (foundedMedia.getEpisode() != null && foundedMedia.getEpisode().getMediaList() != null) {
            foundedMedia.getEpisode().setMediaList(null);
        }
        return mapperService.toMediaModel(foundedMedia);
    }
    public List<MediaModel> getMediaDetailsByEpisodeId(Long episodeId) throws NotFoundException {
        List<MediaEntity> foundedMedia = mediaRepo.getMediaDetailsByEpisodeId(episodeId);
        foundedMedia.forEach(media->{
            if (media.getEpisode() != null && media.getEpisode().getMediaList() != null) {
                media.getEpisode().setMediaList(null);
            }
        });

        return foundedMedia.stream().map(mapperService::toMediaModel).toList();
    }

}
