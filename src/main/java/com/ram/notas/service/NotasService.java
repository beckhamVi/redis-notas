package com.ram.notas.service;

import com.ram.notas.model.Notas;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class NotasService {
    /*
    private final RedisTemplate<String, Object> redisTemplate;

    public NotasService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Value("${app.notas-key}")
    private String notasKey;

    public void addNotas(Notas notas) {
        Long id = redisTemplate.opsForValue().increment("notas:counter");

        notas.setId(id);

        String key = notasKey + ":" + id;
        redisTemplate.opsForHash().putAll(key, Map.of(
                "id", String.valueOf(id),
                "course", notas.getCourse(),
                "grade", String.valueOf(notas.getGrade())
        ));
    }

    public List<Notas> getAllNotas() {
        Long total = redisTemplate.opsForValue().increment("notas:counter", 0);
        List<Notas> lista = new ArrayList<>();

        for (long i = 1; i <= total; i++) {
            Map<Object, Object> data = redisTemplate.opsForHash().entries(notasKey + ":" + i);
            if (!data.isEmpty()) {
                Notas nota = new Notas();
                nota.setId(Long.parseLong(data.get("id").toString()));
                nota.setCourse(data.get("course").toString());
                nota.setGrade(Integer.parseInt(data.get("grade").toString()));
                lista.add(nota);
            }
        }
        return lista;
    } */

    private final RedisTemplate<String, Object> redisTemplate;

    public NotasService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Value("game:notas")
    private String notasKey;

    public void addNota(Notas notas){
        Long id = redisTemplate.opsForValue().increment("notas:counter");
        notas.setId(id);

        String key = notasKey + ":" + id;
        redisTemplate.opsForHash().putAll(key, Map.of(
                "id", String.valueOf(id),
                "course", notas.getCourse(),
                "grade", String.valueOf(notas.getGrade())
        ));
    }


    public List<Notas> getAll(){
        Object raw = redisTemplate.opsForValue().get("notas:counter");
        long total = raw == null ? 0 : Long.parseLong(raw.toString());
        List<Notas> lista = new ArrayList<>();

        for (long i = 1; i <= total; i++){
            Map<Object, Object> data = redisTemplate.opsForHash().entries(notasKey + ":" + i);
            if (!data.isEmpty()){
                Notas nota = new Notas();
                nota.setId(Long.parseLong(data.get("id").toString()));
                nota.setCourse(data.get("course").toString());
                nota.setGrade(Integer.parseInt(data.get("grade").toString()));
                lista.add(nota);
            }
        }
        return lista;
    }
}
