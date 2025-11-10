package br.com.fiap.medicconnect.dao;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class InMemoryDao<T> {
    protected final Map<Long, T> store = new ConcurrentHashMap<>();
    protected final AtomicLong seq = new AtomicLong(0);

    public List<T> findAll(){ return new ArrayList<>(store.values()); }
    public Optional<T> findById(Long id){ return Optional.ofNullable(store.get(id)); }
    public Long nextId(){ return seq.incrementAndGet(); }
    public void put(Long id, T value){ store.put(id, value); }
    public boolean delete(Long id){ return store.remove(id) != null; }
}
