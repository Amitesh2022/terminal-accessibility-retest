package demo.desk;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;
@Service
public class DeskService {
 private final DeskRepository repo;
 public DeskService(DeskRepository repo) { this.repo=repo; }
 public List<DeskRecord> list(String q) {
  String query=q.strip().toLowerCase(Locale.ROOT);
  return repo.all().stream().filter(d->String.join(" ",d.title(),d.owner(),d.category(),d.stage(),d.context(),d.notes()).toLowerCase(Locale.ROOT).contains(query)).toList();
 }
 public DeskRecord save(String id,DeskRecord.Input v) {
  if (!Set.of("Audio guidance","Tactile controls","Screen legibility").contains(v.category()) || !Set.of("Reported","Retesting","Verified").contains(v.stage()))
   throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Pick an available barrier type and stage.");
  if (!v.context().strip().matches("TERM-[A-Z]{2}-[0-9]{2}")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Use a reference like TERM-SC-18.");
  if (v.stage().equals("Verified") && v.notes().strip().length()<24)
   throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Record the repeated steps and observed result before verifying.");
  var input=new DeskRecord.Input(v.title().strip(),v.owner().strip(),v.category(),v.stage(),v.context().strip(),v.due(),v.notes().strip(),v.amount());
  if(id==null){id=UUID.randomUUID().toString();repo.insert(id,input);}
  else if(!repo.update(id,input)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"This record was not found.");
  return new DeskRecord(id,input.title(),input.owner(),input.category(),input.stage(),input.context(),input.due(),input.notes(),input.amount());
 }
}
