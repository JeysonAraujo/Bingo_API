package br.ufms.cpcx.api.bingo.models.assembler;

import br.ufms.cpcx.api.bingo.controllers.BingoController;
import br.ufms.cpcx.api.bingo.controllers.RoundController;
import br.ufms.cpcx.api.bingo.models.RoundModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class RoundRepresentationModelAssembler implements RepresentationModelAssembler<RoundModel, EntityModel<RoundModel>> {


    @Override
    public EntityModel<RoundModel> toModel(RoundModel round) {
        var id = round.getId();


        EntityModel<RoundModel> model = EntityModel.of(round);


// self
        model.add(linkTo(methodOn(RoundController.class).roundFindById(id)).withSelfRel());


// links to start/finish if applicable
        model.add(linkTo(methodOn(RoundController.class).startRound(id)).withRel("start"));
        model.add(linkTo(methodOn(RoundController.class).finishRound(id)).withRel("finish"));


// link to parent bingo if present
        try {
            if (round.getBingo() != null && round.getBingo().getId() != null) {
                Long bingoId = round.getBingo().getId();
                model.add(linkTo(methodOn(BingoController.class).getBingoById(bingoId)).withRel("bingo"));
            }
        } catch (Exception ignored) {
// defensive: don't fail link building if structure differs
        }


        return model;
    }
}
