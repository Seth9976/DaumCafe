package com.google.common.collect;

import com.google.common.base.j0;
import java.util.List;

final class Lists.StringAsImmutableList extends ImmutableList {
    private final String string;

    public Lists.StringAsImmutableList(String s) {
        super();
        this.string = s;
    }

    public Character get(int v) {
        j0.checkElementIndex(v, this.size());
        return Character.valueOf(this.string.charAt(v));
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableList
    public int indexOf(Object object0) {
        return object0 instanceof Character ? this.string.indexOf(((Character)object0).charValue()) : -1;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableList
    public int lastIndexOf(Object object0) {
        return object0 instanceof Character ? this.string.lastIndexOf(((Character)object0).charValue()) : -1;
    }

    @Override
    public int size() {
        return this.string.length();
    }

    @Override  // com.google.common.collect.ImmutableList
    public ImmutableList subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return p3.charactersOf(this.string.substring(v, v1));
    }

    @Override  // com.google.common.collect.ImmutableList
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }
}

