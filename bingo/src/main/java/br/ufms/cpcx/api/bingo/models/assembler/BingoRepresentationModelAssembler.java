package br.ufms.cpcx.api.bingo.models.assembler;

import br.ufms.cpcx.api.bingo.controllers.BingoController;
import br.ufms.cpcx.api.bingo.controllers.RoundController;
import br.ufms.cpcx.api.bingo.models.BingoModel;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.SimpleRepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class BingoRepresentationModelAssembler implements SimpleRepresentationModelAssembler<BingoModel>{

    @Override
    public void addLinks(EntityModel<BingoModel> resource) {
        Long id = resource.getContent().getId();
        resource.add(linkTo(methodOn(BingoController.class).getBingoById(id)).withSelfRel());
    }

    @Override
    public void addLinks(CollectionModel<EntityModel<BingoModel>> resources) {
        var pageable = PageRequest.of(0, 10);
        resources.add(linkTo(methodOn(BingoController.class).getAllBingo(pageable)).withSelfRel());
    }
}
