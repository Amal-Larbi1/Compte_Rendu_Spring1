package service;

import entity.Chambre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import repository.ChambreRepository;
import java.util.List;

@Service
public class ChambreServiceImpl implements  IChambreService{
    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public List<Chambre> retriveAllchambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retriveChambre(Long ChambreID) {
        return chambreRepository.findById(ChambreID).get();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);

    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }
}
