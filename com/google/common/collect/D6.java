package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public final class d6 extends n1 implements Set {
    public final transient ImmutableList b;
    public final transient CartesianList c;

    public d6(ImmutableList immutableList0, CartesianList cartesianList0) {
        super();
        this.b = immutableList0;
        this.c = cartesianList0;
    }

    @Override  // com.google.common.collect.n1
    public boolean contains(Object object0) {
        if(!(object0 instanceof List)) {
            return false;
        }
        ImmutableList immutableList0 = this.b;
        if(((List)object0).size() != immutableList0.size()) {
            return false;
        }
        int v = 0;
        for(Object object1: ((List)object0)) {
            if(!((ImmutableSet)immutableList0.get(v)).contains(object1)) {
                return false;
            }
            ++v;
        }
        return true;
    }

    @Override  // com.google.common.collect.n1
    public final Object delegate() {
        return this.c;
    }

    @Override  // com.google.common.collect.n1
    public final Collection delegate() {
        return this.c;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d6 ? this.b.equals(((d6)object0).b) : super.equals(object0);
    }

    @Override
    public int hashCode() {
        int v = 1;
        int v1 = this.size() - 1;
        for(int v2 = 0; true; ++v2) {
            ImmutableList immutableList0 = this.b;
            if(v2 >= immutableList0.size()) {
                break;
            }
            v1 *= 0x1F;
        }
        for(Object object0: immutableList0) {
            v = ((Set)object0).hashCode() * (this.size() / ((Set)object0).size()) + v * 0x1F;
        }
        return v + v1;
    }
}

