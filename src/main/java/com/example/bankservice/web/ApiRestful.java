package com.example.bankservice.web;

import com.example.bankservice.dto.RequestDtoCompte;
import com.example.bankservice.dto.ResponseDtoCompte;
import com.example.bankservice.entitie.Compte;
import com.example.bankservice.service.CompteService;
import com.example.bankservice.service.CompteServiceImpl;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@OpenAPIDefinition(
        info = @Info(
                title = "Gestion des comptes bancaires.",
                description = "Cette api offre toutes les methodes pour gerer les comptes.",
                version = "1.0.0"
        ),
        servers = @Server(
                url = "http://localhost:8081"
        )
)

@RestController
@RequestMapping("/v1/comptes")
public class ApiRestful {

    private CompteServiceImpl compteService;

    public ApiRestful(CompteServiceImpl compteService) {
        this.compteService = compteService;
    }

    @Operation(
            summary = "Ajouter un compte",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestDtoCompte.class)

                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200" , description = "bien enregistrer",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponseDtoCompte.class)
                    )
                    ),
                    @ApiResponse(responseCode = "400" , description = "erreur client"),
                    @ApiResponse(responseCode = "500" , description = "erreur serveur"),

            }

    )

    @PostMapping
    public ResponseEntity<ResponseDtoCompte> saveCompte(@RequestBody RequestDtoCompte requestDtoCompte) {

        ResponseDtoCompte responseDtoCompte = compteService.Add_Compte(requestDtoCompte);
        return  ResponseEntity.ok(responseDtoCompte);

    }

    @Operation(
            summary = " récuperer liste des compte",

            responses = {
                    @ApiResponse(responseCode = "200", description = "bien enregiter",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = ResponseDtoCompte.class ))
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @GetMapping
    public ResponseEntity<List<ResponseDtoCompte>> findAllCompte() {
        List<ResponseDtoCompte> responseDtoComptes = compteService.GetAllComptes();
        return ResponseEntity.ok(responseDtoComptes);
    }

    @Operation(
            summary = " récupérer compte par Id",
            parameters = @Parameter(name = "id", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien récuperer",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseDtoCompte.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDtoCompte>  findCompteById(@PathVariable Integer id) {
        ResponseDtoCompte responseDtoCompte = compteService.GetCompteById(id);
        return  ResponseEntity.ok(responseDtoCompte);
    }

    @Operation(
            summary = " Modifier un compte",
            parameters = @Parameter(name = "id", required = true),
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestDtoCompte.class )
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseDtoCompte.class )
                            )
                    ),

                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDtoCompte>  updateCompte(@PathVariable Integer id, @RequestBody RequestDtoCompte requestDtoCompte) {
        ResponseDtoCompte responseDtoCompte = compteService.UpdateCompte(id, requestDtoCompte);
        return  ResponseEntity.ok(responseDtoCompte);
    }

    @Operation(
            summary = " supprimer compte par Id",
            parameters = @Parameter(name = "id", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien supprimer"),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDtoCompte> deleteCompte(@PathVariable Integer id) {
        compteService.DeleteCompteById(id);
        return  ResponseEntity.ok().build();
    }

    @Operation(
            summary = " cette methode pour créditer un compte",
            parameters = {
                    @Parameter(name = "id",required = true),
                    @Parameter(name = "e", required = true)
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = " Solde bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseDtoCompte.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @PatchMapping("/crediter/{id}/{e}")
    public ResponseEntity<ResponseDtoCompte> crediterCompte(@PathVariable Integer id, @PathVariable Double e){
        ResponseDtoCompte responseCompteDto = compteService.Crediter(id, e);
        return  ResponseEntity.ok(responseCompteDto);
    }

    @Operation(
            summary = " cette methode pour debiter un compte",
            parameters = {
                    @Parameter(name = "id",required = true),
                    @Parameter(name = "e", required = true)
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = " Solde bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseDtoCompte.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @PatchMapping("/debiter/{id}/{e}")
    public ResponseEntity<ResponseDtoCompte> debiterCompte(@PathVariable Integer id, @PathVariable Double e){
        ResponseDtoCompte responseCompteDto = compteService.Debiter(id, e);
        return  ResponseEntity.ok(responseCompteDto);
    }

}
