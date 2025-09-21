package com.example.crud_webrest.repository;

import com.example.crud_webrest.model.Fornecedor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public class FornecedorRepository {
    
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String KEY_PREFIX = "fornecedor:";
    private static final String ALL_KEYS = "fornecedores:all";
    
    public FornecedorRepository(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    public Fornecedor save(Fornecedor fornecedor) {
        if (fornecedor.getId() == null) {
            fornecedor.setId(String.valueOf(System.currentTimeMillis()));
        }
        
        String key = KEY_PREFIX + fornecedor.getId();
        redisTemplate.opsForValue().set(key, fornecedor);
        redisTemplate.opsForSet().add(ALL_KEYS, fornecedor.getId());
        
        return fornecedor;
    }
    
    public Optional<Fornecedor> findById(String id) {
        String key = KEY_PREFIX + id;
        Fornecedor fornecedor = (Fornecedor) redisTemplate.opsForValue().get(key);
        return Optional.ofNullable(fornecedor);
    }
    
    public List<Fornecedor> findAll() {
        Set<Object> ids = redisTemplate.opsForSet().members(ALL_KEYS);
        if (ids == null) return new ArrayList<>();
        
        List<Fornecedor> result = new ArrayList<>();
        for (Object id : ids) {
            findById((String) id).ifPresent(result::add);
        }
        return result;
    }
    
    public void deleteById(String id) {
        String key = KEY_PREFIX + id;
        redisTemplate.delete(key);
        redisTemplate.opsForSet().remove(ALL_KEYS, id);
    }
    
    public boolean existsById(String id) {
        String key = KEY_PREFIX + id;
        return redisTemplate.hasKey(key);
    }
}
