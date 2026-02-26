package ma.mvc.controllers;

import ma.mvc.dto.RendezVousDTO;
import ma.service.RendezvousService;

import java.util.List;

public class RendezvousController {

    private final RendezvousService service;

    public RendezvousController() {
        this.service = new RendezvousService();
    }

    public List<RendezVousDTO> getAllRdv() {
        return service.getAllRdv();
    }
    public List<RendezVousDTO> getAllRdvCan() {
        return service.getAllRdvcan();
    }

    public RendezVousDTO getRdvById(Long id) {
        return service.getRdvById(id);
    }


    public boolean addRdv(RendezVousDTO dto) {
        return service.addRdv(dto);
    }


    public boolean updateRdv(RendezVousDTO dto) {
        return service.updateRdv(dto);
    }


    public boolean cancelRdv(Long id) {
        return service.cancelRdv(id);
    }


    public boolean isJourSature(RendezVousDTO dto) {return service.isJourSature(dto);}

    public boolean isJourDisponible(RendezVousDTO dto) {return service.isJourDisponible(dto);}
}

