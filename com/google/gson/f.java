package com.google.gson;

import com.google.gson.internal.E;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class f extends i implements Iterable {
    public final ArrayList b;

    public f() {
        super();
        this.b = new ArrayList();
    }

    public f(int v) {
        super();
        this.b = new ArrayList(v);
    }

    public final i a() {
        ArrayList arrayList0 = this.b;
        int v = arrayList0.size();
        if(v != 1) {
            throw new IllegalStateException("Array must have size 1, but has size " + v);
        }
        return (i)arrayList0.get(0);
    }

    public void add(i i0) {
        if(i0 == null) {
            i0 = j.INSTANCE;
        }
        this.b.add(i0);
    }

    public void add(Boolean boolean0) {
        j j0 = boolean0 == null ? j.INSTANCE : new m(boolean0);
        this.b.add(j0);
    }

    public void add(Character character0) {
        j j0 = character0 == null ? j.INSTANCE : new m(character0);
        this.b.add(j0);
    }

    public void add(Number number0) {
        j j0 = number0 == null ? j.INSTANCE : new m(number0);
        this.b.add(j0);
    }

    public void add(String s) {
        j j0 = s == null ? j.INSTANCE : new m(s);
        this.b.add(j0);
    }

    public void addAll(f f0) {
        this.b.addAll(f0.b);
    }

    public List asList() {
        return new E(this.b);
    }

    public boolean contains(i i0) {
        return this.b.contains(i0);
    }

    public f deepCopy() {
        ArrayList arrayList0 = this.b;
        if(!arrayList0.isEmpty()) {
            f f0 = new f(arrayList0.size());
            for(Object object0: arrayList0) {
                f0.add(((i)object0).deepCopy());
            }
            return f0;
        }
        return new f();
    }

    @Override  // com.google.gson.i
    public i deepCopy() {
        return this.deepCopy();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof f && ((f)object0).b.equals(this.b);
    }

    public i get(int v) {
        return (i)this.b.get(v);
    }

    @Override  // com.google.gson.i
    public BigDecimal getAsBigDecimal() {
        return this.a().getAsBigDecimal();
    }

    @Override  // com.google.gson.i
    public BigInteger getAsBigInteger() {
        return this.a().getAsBigInteger();
    }

    @Override  // com.google.gson.i
    public boolean getAsBoolean() {
        return this.a().getAsBoolean();
    }

    @Override  // com.google.gson.i
    public byte getAsByte() {
        return this.a().getAsByte();
    }

    @Override  // com.google.gson.i
    @Deprecated
    public char getAsCharacter() {
        return this.a().getAsCharacter();
    }

    @Override  // com.google.gson.i
    public double getAsDouble() {
        return this.a().getAsDouble();
    }

    @Override  // com.google.gson.i
    public float getAsFloat() {
        return this.a().getAsFloat();
    }

    @Override  // com.google.gson.i
    public int getAsInt() {
        return this.a().getAsInt();
    }

    @Override  // com.google.gson.i
    public long getAsLong() {
        return this.a().getAsLong();
    }

    @Override  // com.google.gson.i
    public Number getAsNumber() {
        return this.a().getAsNumber();
    }

    @Override  // com.google.gson.i
    public short getAsShort() {
        return this.a().getAsShort();
    }

    @Override  // com.google.gson.i
    public String getAsString() {
        return this.a().getAsString();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.b.iterator();
    }

    public i remove(int v) {
        return (i)this.b.remove(v);
    }

    public boolean remove(i i0) {
        return this.b.remove(i0);
    }

    public i set(int v, i i0) {
        if(i0 == null) {
            i0 = j.INSTANCE;
        }
        return (i)this.b.set(v, i0);
    }

    public int size() {
        return this.b.size();
    }
}

