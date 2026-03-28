package model.ADTs;

import model.exceptions.AdtException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ADTDictionary <T1,T2> implements ADTDictionaryInterface<T1,T2>
{
    private Map<T1,T2> map;
    public ADTDictionary() {
        this.map = new HashMap<>();
    }

    @Override
    public void add(T1 key, T2 val) throws AdtException {
        try{
            this.map.put(key, val);
        } catch (Exception e){
            throw new AdtException("cannot add null values to dictionary!");
        }
    }

    @Override
    public T2 remove(T1 key) throws AdtException {
        try{
            return this.map.remove(key);
        } catch (Exception e){
            throw new AdtException("The key does not exist!");
        }
    }

    @Override
    public void update(T1 key, T2 val) throws AdtException{
        try{
            this.map.replace(key, val);
        } catch (Exception e){
            throw new AdtException("The key does not exist!");
        }
    }

    @Override
    public T2 lookup(T1 key) throws AdtException {
        try{
            return this.map.get(key);
        } catch (Exception e){
            throw new AdtException("The key does not exist!");
        }
    }
    @Override
    public Map<T1, T2> getContent() {
        return this.map;
    }

    @Override
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override
    public boolean isDefined(T1 key) {
        return map.containsKey(key);
    }

    @Override
    public Collection<T2> values() {
        return this.map.values();
    }

    @Override
    public String toString() {
        return map.toString();
    }
    @Override
    public ADTDictionaryInterface<T1,T2> deepCopy(){
        ADTDictionaryInterface<T1,T2> dict=new ADTDictionary<>();
        for(T1 key: this.map.keySet()){
            try {
                dict.add(key, this.map.get(key));
            } catch (AdtException e){
                e.printStackTrace();
            }
        }
        return dict;
    }
    @Override
    public Collection<T2> valuesAsCollection() {
        return this.map.values();
    }

    @Override
    public Collection<T1> keysAsCollection() {
        return this.map.keySet();
    }
}
