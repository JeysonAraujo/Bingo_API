package br.ufms.cpcx.api.bingo.controllers;

import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/")
public class RootController {
    @GetMapping("/")
    public RepresentationModel root() {
        var rootResource = new RepresentationModel();
        var pageable = PageRequest.of(0, 10);
        rootResource.add( linkTo(methodOn(RootController.class).root()).withSelfRel());
        rootResource.add( linkTo(methodOn(BingoController.class).getAllBingo(pageable)).withRel("bingo"));
        //rootResource.add( linkTo(methodOn(RoundController.class).getAllRound(pageable)).withRel("rounds"));

        return rootResource;
    }
}
