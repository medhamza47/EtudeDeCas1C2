package com.example.hotel;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.*;
import java.util.List;
@Controller public class GraphController {
 private final ReservationService service;
 public GraphController(ReservationService service){this.service=service;}
 @QueryMapping public List<Reservation> reservations(){return service.all();}
 @QueryMapping public Reservation reservation(@Argument long id){return service.get(id);}
 @MutationMapping public Reservation saveReservation(@Argument ReservationInput input){
  Reservation r=input.toEntity();return service.save(r);
 }
 @MutationMapping public boolean deleteReservation(@Argument long id){service.delete(id);return true;}
 public record Ref(Long id){}
 public record ReservationInput(Long id,Ref client,Ref chambre,java.time.LocalDate dateDebut,java.time.LocalDate dateFin,String preferences){
  Reservation toEntity(){Reservation r=new Reservation();r.id=id;r.dateDebut=dateDebut;r.dateFin=dateFin;r.preferences=preferences;
   if(client!=null){r.client=new Client();r.client.id=client.id();}
   if(chambre!=null){r.chambre=new Chambre();r.chambre.id=chambre.id();}return r;}
 }
}

