package agency.twoPdigital.vodepisode.episode.utls;

import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.EpisodeEntity;
import agency.twoPdigital.vodepisode.episode.infrastructure.enitiy.MediaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MapperService {
    MapperService INSTANCE = Mappers.getMapper(MapperService.class);


    @Mapping(target = "mediaList", ignore = true)
    EpisodeEntity toEpisodeEntity(EpisodeModel model);

    EpisodeModel toEpisodeModel(EpisodeEntity entity);

    List<EpisodeModel> toEpisodeModelList(List<EpisodeEntity> entities);

    List<EpisodeEntity> toEpisodeEntityList(List<EpisodeModel> models);


    MediaEntity toMediaEntity(MediaModel model);

    MediaModel toMediaModel(MediaEntity entity);

    List<MediaModel> toMediaModelList(List<MediaEntity> entities);

    List<MediaEntity> toMediaEntityList(List<MediaModel> models);


}
