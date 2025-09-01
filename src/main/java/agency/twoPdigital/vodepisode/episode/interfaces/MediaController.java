package agency.twoPdigital.vodepisode.episode.interfaces;

import agency.twoPdigital.vodepisode.episode.application.MediaService;
import agency.twoPdigital.vodepisode.episode.domain.model.ApiResponse;
import agency.twoPdigital.vodepisode.episode.domain.model.MediaModel;
import agency.twoPdigital.vodepisode.episode.exception.CreateFailureException;
import agency.twoPdigital.vodepisode.episode.exception.DeleteFailureException;
import agency.twoPdigital.vodepisode.episode.exception.EditFailureException;
import agency.twoPdigital.vodepisode.episode.exception.NotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/media")
@AllArgsConstructor
@Tag(name = "Media API", description = "Manage media (create, update, delete, fetch)")
public class MediaController {

    private final MediaService mediaService;

    @Operation(summary = "Create media for an episode", description = "Adds a new media item to the specified episode")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Media created",
            content = @Content(schema = @Schema(implementation = MediaModel.class)))
    @PostMapping("/create/{episodeId}")
    public ResponseEntity<ApiResponse<MediaModel>> addMedia(
            @PathVariable(name = "episodeId") Long episodeId,
            @RequestBody @Valid MediaModel mediaModel) throws CreateFailureException, NotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<MediaModel>builder()
                        .statusCode(HttpStatus.CREATED.value())
                        .message("Created Successfully")
                        .body(mediaService.createMedia(episodeId, mediaModel))
                        .build()
        );
    }

    @Operation(summary = "Update media", description = "Updates details of an existing media by ID")
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<MediaModel>> editMedia(
            @PathVariable(name = "id") Long id,
            @RequestBody @Valid MediaModel mediaModel
    ) throws NotFoundException, EditFailureException {
        return ResponseEntity.ok(ApiResponse.<MediaModel>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Edited Successfully")
                .body(mediaService.updateMedia(id, mediaModel))
                .build());
    }

    @Operation(summary = "Delete media", description = "Deletes a media item by ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteMedia(
            @PathVariable(name = "id") Long id) throws DeleteFailureException, NotFoundException {
        return ResponseEntity.ok(ApiResponse.<Boolean>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Deleted Successfully")
                .body(mediaService.deleteMedia(id))
                .build());
    }

    @Operation(summary = "Get media details", description = "Fetch details of a media item by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MediaModel>> getMediaDetails(
            @PathVariable(name = "id") Long id) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<MediaModel>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Media details")
                .body(mediaService.getMediaDetails(id))
                .build());
    }

    @Operation(summary = "Get media by episode", description = "Fetch all media items for a specific episode")
    @GetMapping("/season/{episodeId}")
    public ResponseEntity<ApiResponse<List<MediaModel>>> getMediaDetailsByEpisode(
            @PathVariable(name = "episodeId") Long episodeId) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<List<MediaModel>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Media details")
                .body(mediaService.getMediaDetailsByEpisodeId(episodeId))
                .build());
    }
}
