package ar.org.proyungas.infrastructure.input.evaluation.getbycriteria;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ar.org.proyungas.application.evaluation.get.bycriteria.TechnicalEvaluationByCriteriaFinder;
import ar.org.proyungas.application.evaluation.get.bycriteria.TechnicalEvaluationByCriteriaFinderQuery;
import ar.org.proyungas.shared.infrastructure.utils.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.Explode;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/technical-evaluation")
@AllArgsConstructor
public class TechnicalEvaluationByCriteriaGetAdapter {

	private final TechnicalEvaluationByCriteriaFinder finder;
	private final TechnicalEvaluationByCriteriaGetMapper mapper;

	@Operation(summary = "List Technical Evaluation", tags = "Technical Evaluation")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Data sent ok"),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content),
			@ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
			@ApiResponse(responseCode = "403", description = "Forbidden", content = @Content),
			@ApiResponse(responseCode = "500", description = "Internal Error", content = @Content),
			@ApiResponse(responseCode = "503", description = "Service unavailable", content = @Content) })
	@GetMapping("/filter")
	public ResponseEntity<PageResult<TechnicalEvaluationByCriteriaGetResponse>> perform(
			@RequestParam(name = "size", required = false, defaultValue = "10") int size,
			@RequestParam(name = "page", required = false, defaultValue = "1") int page,
			@Parameter(explode = Explode.TRUE, in = ParameterIn.QUERY, name = "queryParams", schema = @Schema(type = "object"), examples = {
					@ExampleObject(name = "technician equals operation", value = "{\"technician\":\"equals:12-34567876-9\"}"),
					@ExampleObject(name = "result equals operation", value = "{\"result\":\"equals:EN PROCESO\"}")
					 }, description = "Enabled filters: actionNumber, propertyOwner, derivativeStatus, applicant") @RequestParam Map<String, String> filters) {

		log.info("Calling GET /technical-evaluation/filter/ with page {}, size {} and filters {}", page, size, filters);

		TechnicalEvaluationByCriteriaFinderQuery query = buildQuery(page, size, filters);

		return ResponseEntity.ok(mapper.toResponse(finder.perform(query)));
	}

	private TechnicalEvaluationByCriteriaFinderQuery buildQuery(Integer page, Integer size, Map<String, String> filters) {
		return TechnicalEvaluationByCriteriaFinderQuery.builder().size(size).page(page).filters(filters).build();
	}
}
