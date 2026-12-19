package com.example.hotel;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/reservations")
public class ReservationController {
 private final ReservationService service;
 public ReservationController(ReservationService service){this.service=service;}
 @GetMapping public List<Reservation> all(){return service.all();}
 @GetMapping("/{id}") public Reservation get(@PathVariable long id){return service.get(id);}
 @PostMapping public Reservation create(@RequestBody Reservation r){r.id=null;return service.save(r);}
 @PutMapping("/{id}") public Reservation update(@PathVariable long id,@RequestBody Reservation r){r.id=id;return service.save(r);}
 @DeleteMapping("/{id}") public void delete(@PathVariable long id){service.delete(id);}
}

