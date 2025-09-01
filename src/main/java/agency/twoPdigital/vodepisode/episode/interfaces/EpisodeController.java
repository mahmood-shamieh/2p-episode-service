package agency.twoPdigital.vodepisode.episode.interfaces;

import agency.twoPdigital.vodepisode.episode.application.EpisodeService;
import agency.twoPdigital.vodepisode.episode.domain.model.ApiResponse;
import agency.twoPdigital.vodepisode.episode.domain.model.EpisodeModel;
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
@RequestMapping("/episodes")
@AllArgsConstructor
@Tag(name = "Episodes API", description = "Manage episodes (create, update, delete, fetch)")
public class EpisodeController {

    private final EpisodeService episodeService;

    @Operation(summary = "Create a new episode", description = "Creates a new episode for a season")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Episode created",
            content = @Content(schema = @Schema(implementation = EpisodeModel.class)))
    @PostMapping(value = "/create")
    public ResponseEntity<ApiResponse<EpisodeModel>> addEpisode(
            @RequestBody @Valid EpisodeModel episodeModel) throws CreateFailureException, NotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<EpisodeModel>builder()
                        .statusCode(HttpStatus.CREATED.value())
                        .message("Created Successfully")
                        .body(episodeService.createEpisode(episodeModel))
                        .build()
        );
    }

    @Operation(summary = "Update an episode", description = "Updates details of an existing episode by ID")
    @PutMapping(value = "/update/{id}")
    public ResponseEntity<ApiResponse<EpisodeModel>> editEpisode(
            @PathVariable(name = "id") Long id,
            @RequestBody @Valid EpisodeModel episodeModel
    ) throws NotFoundException, EditFailureException {
        return ResponseEntity.ok(ApiResponse.<EpisodeModel>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Edited Successfully")
                .body(episodeService.editEpisodeDetails(id, episodeModel))
                .build());
    }

    @Operation(summary = "Delete an episode", description = "Deletes an episode by ID")
    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteEpisode(
            @PathVariable(name = "id") Long id) throws DeleteFailureException, NotFoundException {
        return ResponseEntity.ok(ApiResponse.<Boolean>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Deleted Successfully")
                .body(episodeService.deleteEpisode(id))
                .build());
    }

    @Operation(summary = "Get episodes by season ID", description = "Fetches all episodes for a given season")
    @GetMapping("/season/{seasonId}")
    public ResponseEntity<ApiResponse<List<EpisodeModel>>> getEpisodeBySeasonId(
            @PathVariable(name = "seasonId") Long seasonId) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<List<EpisodeModel>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Episodes for this season")
                .body(episodeService.getEpisodeBySeasonId(seasonId))
                .build());
    }

    @Operation(summary = "Get episodes by season ID (ViewAction)", description = "Fetches all episodes for a season for UI view")
    @GetMapping("/view/season/{seasonId}")
    public ResponseEntity<ApiResponse<List<EpisodeModel>>> getEpisodeBySeasonIdForView(
            @PathVariable(name = "seasonId") Long seasonId) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<List<EpisodeModel>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Episodes for this season (ViewAction)")
                .body(episodeService.getEpisodeBySeasonIdForView(seasonId))
                .build());
    }

    @Operation(summary = "Get episode details", description = "Fetches detailed information about an episode by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EpisodeModel>> getEpisodeDetails(
            @PathVariable(name = "id") Long id) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<EpisodeModel>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Episode Details")
                .body(episodeService.getEpisodeDetails(id))
                .build());
    }
}
