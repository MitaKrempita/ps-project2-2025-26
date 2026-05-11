package org.raf.service.impl;

import org.raf.model.Languages;
import org.raf.repository.LanguagesRepository;
import org.raf.service.LanguagesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LanguagesServiceImpl implements LanguagesService{

    private final LanguagesRepository languagesRepository;

    public LanguagesServiceImpl(LanguagesRepository languagesRepository) {
        this.languagesRepository = languagesRepository;
    }

    public List<Languages> getAllLanguages(){
        return languagesRepository.findAll();
    }
}
