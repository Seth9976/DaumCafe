package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public abstract class q1 extends n1 implements List {
    @Override
    public void add(int v, Object object0) {
        Collections.emptyList().add(v, object0);
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        return Collections.emptyList().addAll(v, collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 == this || Collections.emptyList().equals(object0);
    }

    @Override
    public Object get(int v) {
        return Collections.emptyList().get(v);
    }

    @Override
    public int hashCode() {
        return Collections.emptyList().hashCode();
    }

    @Override
    public int indexOf(Object object0) {
        return Collections.emptyList().indexOf(object0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        return Collections.emptyList().lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return Collections.emptyList().listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return Collections.emptyList().listIterator(v);
    }

    @Override
    public Object remove(int v) {
        return Collections.emptyList().remove(v);
    }

    @Override
    public Object set(int v, Object object0) {
        return Collections.emptyList().set(v, object0);
    }

    @Override
    public List subList(int v, int v1) {
        return Collections.emptyList().subList(v, v1);
    }
}

