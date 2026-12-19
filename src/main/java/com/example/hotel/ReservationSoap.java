package com.example.hotel;
import org.springframework.ws.server.endpoint.annotation.*;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.time.LocalDate;
@Endpoint public class ReservationSoap {
 private static final String NS="http://example.com/hotel";
 private final ReservationService service;
 public ReservationSoap(ReservationService service){this.service=service;}
 private String value(Element e,String name){
  NodeList nodes=e.getElementsByTagNameNS(NS,name);
  return nodes.getLength()==0?"":nodes.item(0).getTextContent();
 }
 private Element response(String name,String value) throws Exception {
  Document d=DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
  Element root=d.createElementNS(NS,"h:"+name);d.appendChild(root);
  Element result=d.createElementNS(NS,"h:result");result.setTextContent(value);root.appendChild(result);return root;
 }
 @PayloadRoot(namespace=NS,localPart="getReservationRequest") @ResponsePayload
 public Element get(@RequestPayload Element e) throws Exception {
  Reservation r=service.get(Long.parseLong(value(e,"id")));return response("getReservationResponse",String.valueOf(r.id));
 }
 @PayloadRoot(namespace=NS,localPart="saveReservationRequest") @ResponsePayload
 public Element save(@RequestPayload Element e) throws Exception {
  Reservation r=new Reservation();String id=value(e,"id");if(!id.isEmpty())r.id=Long.valueOf(id);
  String start=value(e,"dateDebut"),end=value(e,"dateFin");
  if(!start.isEmpty())r.dateDebut=LocalDate.parse(start);if(!end.isEmpty())r.dateFin=LocalDate.parse(end);
  r.preferences=value(e,"preferences");return response("saveReservationResponse",String.valueOf(service.save(r).id));
 }
 @PayloadRoot(namespace=NS,localPart="deleteReservationRequest") @ResponsePayload
 public Element delete(@RequestPayload Element e) throws Exception {
  service.delete(Long.parseLong(value(e,"id")));return response("deleteReservationResponse","true");
 }
}

