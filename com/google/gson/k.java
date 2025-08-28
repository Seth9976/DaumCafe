package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class k extends i {
    public final LinkedTreeMap b;

    public k() {
        super();
        this.b = new LinkedTreeMap(false);
    }

    public void add(String s, i i0) {
        if(i0 == null) {
            i0 = j.INSTANCE;
        }
        this.b.put(s, i0);
    }

    public void addProperty(String s, Boolean boolean0) {
        j j0 = boolean0 == null ? j.INSTANCE : new m(boolean0);
        this.add(s, j0);
    }

    public void addProperty(String s, Character character0) {
        j j0 = character0 == null ? j.INSTANCE : new m(character0);
        this.add(s, j0);
    }

    public void addProperty(String s, Number number0) {
        j j0 = number0 == null ? j.INSTANCE : new m(number0);
        this.add(s, j0);
    }

    public void addProperty(String s, String s1) {
        j j0 = s1 == null ? j.INSTANCE : new m(s1);
        this.add(s, j0);
    }

    public Map asMap() {
        return this.b;
    }

    @Override  // com.google.gson.i
    public i deepCopy() {
        return this.deepCopy();
    }

    public k deepCopy() {
        k k0 = new k();
        for(Object object0: this.b.entrySet()) {
            k0.add(((String)((Map.Entry)object0).getKey()), ((i)((Map.Entry)object0).getValue()).deepCopy());
        }
        return k0;
    }

    public Set entrySet() {
        return this.b.entrySet();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof k && ((k)object0).b.equals(this.b);
    }

    public i get(String s) {
        return (i)this.b.get(s);
    }

    public f getAsJsonArray(String s) {
        return (f)this.b.get(s);
    }

    public k getAsJsonObject(String s) {
        return (k)this.b.get(s);
    }

    public m getAsJsonPrimitive(String s) {
        return (m)this.b.get(s);
    }

    public boolean has(String s) {
        return this.b.containsKey(s);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public boolean isEmpty() {
        return this.b.size() == 0;
    }

    public Set keySet() {
        return this.b.keySet();
    }

    public i remove(String s) {
        return (i)this.b.remove(s);
    }

    public int size() {
        return this.b.size();
    }
}

