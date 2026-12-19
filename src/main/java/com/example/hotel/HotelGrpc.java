package com.example.hotel;
import com.example.hotel.grpc.*;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.time.LocalDate;
@GrpcService public class HotelGrpc extends HotelServiceGrpc.HotelServiceImplBase {
 private final ReservationService service;
 public HotelGrpc(ReservationService service){this.service=service;}
 private ReservationMessage map(Reservation r){
  return ReservationMessage.newBuilder().setId(r.id).setClientId(r.client==null?0:r.client.id).setChambreId(r.chambre==null?0:r.chambre.id)
   .setDateDebut(r.dateDebut==null?"":r.dateDebut.toString()).setDateFin(r.dateFin==null?"":r.dateFin.toString()).setPreferences(r.preferences==null?"":r.preferences).build();
 }
 public void get(Id r,StreamObserver<ReservationMessage> o){try{o.onNext(map(service.get(r.getId())));o.onCompleted();}catch(Exception e){o.onError(io.grpc.Status.NOT_FOUND.asRuntimeException());}}
 public void list(Empty r,StreamObserver<ReservationList> o){ReservationList.Builder b=ReservationList.newBuilder();service.all().forEach(x->b.addReservations(map(x)));o.onNext(b.build());o.onCompleted();}
 public void save(ReservationMessage r,StreamObserver<ReservationMessage> o){try{
  Reservation x=new Reservation();if(r.getId()>0)x.id=r.getId();
  if(r.getClientId()>0){x.client=new Client();x.client.id=r.getClientId();}
  if(r.getChambreId()>0){x.chambre=new Chambre();x.chambre.id=r.getChambreId();}
  if(!r.getDateDebut().isEmpty())x.dateDebut=LocalDate.parse(r.getDateDebut());
  if(!r.getDateFin().isEmpty())x.dateFin=LocalDate.parse(r.getDateFin());
  x.preferences=r.getPreferences();o.onNext(map(service.save(x)));o.onCompleted();
 }catch(Exception e){o.onError(io.grpc.Status.INVALID_ARGUMENT.asRuntimeException());}}
 public void delete(Id r,StreamObserver<Empty> o){try{service.delete(r.getId());o.onNext(Empty.getDefaultInstance());o.onCompleted();}catch(Exception e){o.onError(io.grpc.Status.NOT_FOUND.asRuntimeException());}}
}

