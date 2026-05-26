package com.example.prototype;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class PrototypeRegistry<T extends Prototype<T>> {

    private final Map<String, T> prototypes = new HashMap<>();

    public void register(String key, T prototype) {
        prototypes.put(key, prototype);
    }

    public boolean unregister(String key) {
        return prototypes.remove(key) != null;
    }

    public T get(String key) {
        T prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Protótipo não encontrado: " + key);
        }
        return prototype.cloneDeep();
    }

    public boolean contains(String key) {
        return prototypes.containsKey(key);
    }

    public Set<String> keys() {
        return new HashMap<>(prototypes).keySet();
    }

    public int size() {
        return prototypes.size();
    }
}
