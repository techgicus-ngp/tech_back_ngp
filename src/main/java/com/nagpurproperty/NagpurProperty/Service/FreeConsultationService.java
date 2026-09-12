package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.Entity.FreeConsultation;
import com.nagpurproperty.NagpurProperty.Repository.FreeConsultationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FreeConsultationService {

    @Autowired
    private FreeConsultationRepository repository;

    public FreeConsultation create(FreeConsultation consultation) {
        return repository.save(consultation);
    }

    public List<FreeConsultation> getAll() {
        return repository.findAll();
    }

    public Optional<FreeConsultation> getById(Long id) {
        return repository.findById(id);
    }

    public FreeConsultation update(Long id, FreeConsultation updatedData) {

        FreeConsultation consultation = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setFullName(updatedData.getFullName());
        consultation.setPhoneNumber(updatedData.getPhoneNumber());
        consultation.setPreferredAreaOrProject(updatedData.getPreferredAreaOrProject());
        consultation.setBestTimeToCall(updatedData.getBestTimeToCall());

        return repository.save(consultation);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}