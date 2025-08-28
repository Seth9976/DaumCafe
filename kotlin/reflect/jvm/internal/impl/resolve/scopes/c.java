package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;
import z8.a;

public final class c implements o {
    public static final b Companion;
    public final String a;
    public final o[] b;

    static {
        c.Companion = new b(null);
    }

    public c(String s, o[] arr_o, s s1) {
        super();
        this.a = s;
        this.b = arr_o;
    }

    public static final o[] access$getScopes$p(c c0) {
        return c0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        return q.flatMapClassifierNamesOrNull(b0.asIterable(this.b));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        o[] arr_o = this.b;
        h h0 = null;
        for(int v = 0; v < arr_o.length; ++v) {
            h h1 = arr_o[v].getContributedClassifier(i0, b0);
            if(h1 != null) {
                if(!(h1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.i) || !((kotlin.reflect.jvm.internal.impl.descriptors.i)h1).isExpect()) {
                    return h1;
                }
                if(h0 == null) {
                    h0 = h1;
                }
            }
        }
        return h0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        o[] arr_o = this.b;
        switch(arr_o.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return arr_o[0].getContributedDescriptors(i0, l0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_o.length; ++v) {
                    collection0 = a.concat(collection0, arr_o[v].getContributedDescriptors(i0, l0));
                }
                return collection0 == null ? T0.emptySet() : collection0;
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        o[] arr_o = this.b;
        switch(arr_o.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return arr_o[0].getContributedFunctions(i0, b0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_o.length; ++v) {
                    collection0 = a.concat(collection0, arr_o[v].getContributedFunctions(i0, b0));
                }
                return collection0 == null ? T0.emptySet() : collection0;
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        o[] arr_o = this.b;
        switch(arr_o.length) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return arr_o[0].getContributedVariables(i0, b0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_o.length; ++v) {
                    collection0 = a.concat(collection0, arr_o[v].getContributedVariables(i0, b0));
                }
                return collection0 == null ? T0.emptySet() : collection0;
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        Set set0 = new LinkedHashSet();
        o[] arr_o = this.b;
        for(int v = 0; v < arr_o.length; ++v) {
            n0.addAll(set0, arr_o[v].getFunctionNames());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        Set set0 = new LinkedHashSet();
        o[] arr_o = this.b;
        for(int v = 0; v < arr_o.length; ++v) {
            n0.addAll(set0, arr_o[v].getVariableNames());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        o[] arr_o = this.b;
        for(int v = 0; v < arr_o.length; ++v) {
            arr_o[v].recordLookup(i0, b0);
        }
    }

    @Override
    public String toString() {
        return this.a;
    }
}

