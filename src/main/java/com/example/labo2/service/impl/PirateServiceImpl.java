package com.example.labo2.service.impl;

import com.example.labo2.domain.entity.Pirate;
import com.example.labo2.repository.PirateRepository;
import com.example.labo2.service.PirateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateService {

    private final PirateRepository pirateRepository;

    @Override
    public void createPirate(Pirate pirate) {
        pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }

    @Override
    public Pirate getPirateById(UUID id) {
        return pirateRepository.getPiratesById(id);
    }

    @Override
    public void updatePirate(UUID id, Pirate pirate) {
        Pirate existPirate = pirateRepository.getPiratesById(id);
        existPirate.setName(pirate.getName());
        existPirate.setBounty(pirate.getBounty());
        existPirate.setCrew(pirate.getCrew());
        existPirate.setIsAlive(pirate.getIsAlive());
        pirateRepository.save(existPirate);
    }

    @Override
    public Pirate deletePirate(UUID id) {
        Pirate existPirate = pirateRepository.getPiratesById(id);
        pirateRepository.deleteById(id);
        return existPirate;
    }
}
