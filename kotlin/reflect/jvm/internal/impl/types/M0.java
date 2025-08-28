package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.util.g;
import kotlin.reflect.jvm.internal.impl.util.h;
import kotlin.reflect.jvm.internal.impl.util.z;
import kotlin.reflect.jvm.internal.impl.utils.a;

public final class m0 extends h {
    public static final l0 Companion;
    public static final m0 c;

    static {
        m0.Companion = new l0(null);
        m0.c = new m0(h0.emptyList());
    }

    public m0(List list0) {
        super();
        for(Object object0: list0) {
            i0 i00 = (i0)object0;
            d d0 = i00.getKey();
            A.checkNotNullParameter(d0, "tClass");
            A.checkNotNullParameter(i00, "value");
            int v = m0.Companion.getId(d0);
            switch(this.b.getSize()) {
                case 0: {
                    this.b = new z(i00, v);
                    continue;
                }
                case 1: {
                    kotlin.reflect.jvm.internal.impl.util.d d1 = this.b;
                    A.checkNotNull(d1, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    z z0 = (z)d1;
                    if(z0.getIndex() == v) {
                        this.b = new z(i00, v);
                        continue;
                    }
                    else {
                        g g0 = new g();
                        this.b = g0;
                        g0.set(z0.getIndex(), z0.getValue());
                    }
                }
            }
            this.b.set(v, i00);
        }
    }

    public m0(List list0, s s0) {
        this(list0);
    }

    public static final m0 access$getEmpty$cp() {
        return m0.c;
    }

    public final m0 add(m0 m00) {
        i0 i02;
        A.checkNotNullParameter(m00, "other");
        if(this.isEmpty() && m00.isEmpty()) {
            return this;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: l0.access$getIndices(m0.Companion)) {
            int v = ((Number)object0).intValue();
            i0 i00 = (i0)this.b.get(v);
            i0 i01 = (i0)m00.b.get(v);
            if(i00 != null) {
                i02 = i00.add(i01);
            }
            else if(i01 == null) {
                i02 = null;
            }
            else {
                i02 = i01.add(null);
            }
            a.addIfNotNull(arrayList0, i02);
        }
        return m0.Companion.create(arrayList0);
    }

    public final boolean contains(i0 i00) {
        A.checkNotNullParameter(i00, "attribute");
        d d0 = i00.getKey();
        int v = m0.Companion.getId(d0);
        return this.b.get(v) != null;
    }

    public final m0 intersect(m0 m00) {
        i0 i02;
        A.checkNotNullParameter(m00, "other");
        if(this.isEmpty() && m00.isEmpty()) {
            return this;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: l0.access$getIndices(m0.Companion)) {
            int v = ((Number)object0).intValue();
            i0 i00 = (i0)this.b.get(v);
            i0 i01 = (i0)m00.b.get(v);
            if(i00 != null) {
                i02 = i00.intersect(i01);
            }
            else if(i01 == null) {
                i02 = null;
            }
            else {
                i02 = i01.intersect(null);
            }
            a.addIfNotNull(arrayList0, i02);
        }
        return m0.Companion.create(arrayList0);
    }

    public final m0 plus(i0 i00) {
        A.checkNotNullParameter(i00, "attribute");
        if(this.contains(i00)) {
            return this;
        }
        if(this.isEmpty()) {
            return new m0(f0.listOf(i00));
        }
        List list0 = s0.plus(s0.toList(this), i00);
        return m0.Companion.create(list0);
    }

    public final m0 remove(i0 i00) {
        A.checkNotNullParameter(i00, "attribute");
        if(this.isEmpty()) {
            return this;
        }
        kotlin.reflect.jvm.internal.impl.util.d d0 = this.b;
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: d0) {
            if(!A.areEqual(((i0)object0), i00)) {
                arrayList0.add(object0);
            }
        }
        return arrayList0.size() == this.b.getSize() ? this : m0.Companion.create(arrayList0);
    }
}

