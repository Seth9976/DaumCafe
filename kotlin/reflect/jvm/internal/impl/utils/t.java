package kotlin.reflect.jvm.internal.impl.utils;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.s;

public final class t extends AbstractSet {
    public static final r Companion;
    public Object b;
    public int c;

    static {
        t.Companion = new r(null);
    }

    public t(s s0) {
        super();
    }

    @Override
    public boolean add(Object object0) {
        LinkedHashSet linkedHashSet0;
        switch(this.size()) {
            case 0: {
                this.b = object0;
                break;
            }
            case 1: {
                if(A.areEqual(this.b, object0)) {
                    return false;
                }
                this.b = new Object[]{this.b, object0};
                break;
            }
            default: {
                if(this.size() < 5) {
                    Object object1 = this.b;
                    A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
                    if(b0.contains(((Object[])object1), object0)) {
                        return false;
                    }
                    if(this.size() == 4) {
                        linkedHashSet0 = T0.linkedSetOf(Arrays.copyOf(((Object[])object1), ((Object[])object1).length));
                        linkedHashSet0.add(object0);
                    }
                    else {
                        linkedHashSet0 = Arrays.copyOf(((Object[])object1), this.size() + 1);
                        A.checkNotNullExpressionValue(linkedHashSet0, "copyOf(this, newSize)");
                        linkedHashSet0[linkedHashSet0.length - 1] = object0;
                    }
                    this.b = linkedHashSet0;
                }
                else {
                    Object object2 = this.b;
                    A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
                    if(!M.asMutableSet(object2).add(object0)) {
                        return false;
                    }
                }
            }
        }
        this.setSize(this.size() + 1);
        return true;
    }

    @Override
    public void clear() {
        this.b = null;
        this.setSize(0);
    }

    @Override
    public boolean contains(Object object0) {
        switch(this.size()) {
            case 0: {
                return false;
            }
            case 1: {
                return A.areEqual(this.b, object0);
            }
            default: {
                if(this.size() < 5) {
                    Object object1 = this.b;
                    A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
                    return b0.contains(((Object[])object1), object0);
                }
                Object object2 = this.b;
                A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
                return ((Set)object2).contains(object0);
            }
        }
    }

    public static final t create() {
        return t.Companion.create();
    }

    public int getSize() {
        return this.c;
    }

    @Override
    public Iterator iterator() {
        switch(this.size()) {
            case 0: {
                return Collections.emptySet().iterator();
            }
            case 1: {
                return new kotlin.reflect.jvm.internal.impl.utils.s(this.b);
            }
            default: {
                if(this.size() < 5) {
                    Object object0 = this.b;
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
                    return new q(((Object[])object0));
                }
                Object object1 = this.b;
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
                return M.asMutableSet(object1).iterator();
            }
        }
    }

    public void setSize(int v) {
        this.c = v;
    }

    @Override
    public final int size() {
        return this.getSize();
    }
}

