package com.example.hotel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service public class ReservationService {
 private final ReservationRepository repo;
 private final ClientRepository clients;
 private final ChambreRepository chambres;
 public ReservationService(ReservationRepository repo,ClientRepository clients,ChambreRepository chambres){this.repo=repo;this.clients=clients;this.chambres=chambres;}
 public List<Reservation> all(){return repo.findAll();}
 public Reservation get(long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @Transactional public Reservation save(Reservation input){
  if(input.id!=null)get(input.id);
  if(input.client!=null && input.client.id!=null)input.client=clients.getReferenceById(input.client.id);
  if(input.chambre!=null && input.chambre.id!=null)input.chambre=chambres.getReferenceById(input.chambre.id);
  return repo.save(input);
 }
 @Transactional public void delete(long id){repo.delete(get(id));}
}

