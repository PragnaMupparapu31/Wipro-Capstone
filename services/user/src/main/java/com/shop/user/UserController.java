package com.shop.user;
import java.util.*;import com.fasterxml.jackson.databind.*;import com.fasterxml.jackson.core.type.TypeReference;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/users") public class UserController{
 private final UserRepository repo;private final ObjectMapper json;public UserController(UserRepository r,ObjectMapper j){repo=r;json=j;}
 @GetMapping public List<Map<String,Object>> list(@RequestParam(required=false)String owner){return (owner==null?repo.findAll():repo.findByOwner(owner)).stream().map(this::body).toList();}
 @GetMapping("/{id}")public Map<String,Object> one(@PathVariable Long id){return body(repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found")));}
 @PostMapping public ResponseEntity<Map<String,Object>> create(@RequestBody Map<String,Object> input){String owner=String.valueOf(input.getOrDefault("owner",input.getOrDefault("email","")));String status=String.valueOf(input.getOrDefault("status","CREATED"));try{var r=repo.save(new UserRecord(owner,status,json.writeValueAsString(input)));return ResponseEntity.status(201).body(body(r));}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid JSON");}}
 @PutMapping("/{id}")public Map<String,Object> update(@PathVariable Long id,@RequestBody Map<String,Object> input){var r=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));r.owner=String.valueOf(input.getOrDefault("owner",r.owner));r.status=String.valueOf(input.getOrDefault("status",r.status));try{r.document=json.writeValueAsString(input);return body(repo.save(r));}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid JSON");}}
 @DeleteMapping("/{id}")@ResponseStatus(HttpStatus.NO_CONTENT)public void delete(@PathVariable Long id){repo.delete(repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found")));}
 private Map<String,Object> body(UserRecord r){try{Map<String,Object> m=json.readValue(r.document,new TypeReference<>(){});m.put("id",r.id);m.put("status",r.status);m.put("createdAt",r.createdAt.toString());return m;}catch(Exception e){return Map.of("id",r.id,"status",r.status);}}
}

