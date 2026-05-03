package br.ufms.cpcx.api.bingo.services;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CodeGeneratorService {

    public String generatePackCode() {
        return "PACK-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
    }

    public String generateCardCode() {
        return "CARD-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
    }
}
