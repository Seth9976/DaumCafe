package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import U7.l;
import g8.b;
import i8.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.q;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class JvmPackageScope implements o {
    public final g a;
    public final LazyJavaPackageFragment b;
    public final LazyJavaPackageScope c;
    public final y d;
    public static final z[] e;

    static {
        JvmPackageScope.e = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    }

    public JvmPackageScope(g g0, u u0, LazyJavaPackageFragment lazyJavaPackageFragment0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(u0, "jPackage");
        A.checkNotNullParameter(lazyJavaPackageFragment0, "packageFragment");
        super();
        this.a = g0;
        this.b = lazyJavaPackageFragment0;
        this.c = new LazyJavaPackageScope(g0, u0, lazyJavaPackageFragment0);
        this.d = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                JvmPackageScope.this = jvmPackageScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o[] invoke() {
                Iterable iterable0 = JvmPackageScope.access$getPackageFragment$p(JvmPackageScope.this).getBinaryClasses$descriptors_jvm().values();
                JvmPackageScope jvmPackageScope0 = JvmPackageScope.this;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    o o0 = JvmPackageScope.access$getC$p(jvmPackageScope0).getComponents().getDeserializedDescriptorResolver().createKotlinPackagePartScope(JvmPackageScope.access$getPackageFragment$p(jvmPackageScope0), ((T)object0));
                    if(o0 != null) {
                        arrayList0.add(o0);
                    }
                }
                return (o[])z8.a.listOfNonEmptyScopes(arrayList0).toArray(new o[0]);
            }
        });
    }

    public final o[] a() {
        return (o[])D.getValue(this.d, this, JvmPackageScope.e[0]);
    }

    public static final g access$getC$p(JvmPackageScope jvmPackageScope0) {
        return jvmPackageScope0.a;
    }

    public static final LazyJavaPackageFragment access$getPackageFragment$p(JvmPackageScope jvmPackageScope0) {
        return jvmPackageScope0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        Set set0 = q.flatMapClassifierNamesOrNull(b0.asIterable(this.a()));
        if(set0 != null) {
            set0.addAll(this.c.getClassifierNames());
            return set0;
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        h h0 = this.c.getContributedClassifier(i0, b0);
        if(h0 != null) {
            return h0;
        }
        o[] arr_o = this.a();
        h h1 = null;
        for(int v = 0; v < arr_o.length; ++v) {
            h h2 = arr_o[v].getContributedClassifier(i0, b0);
            if(h2 != null) {
                if(!(h2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.i) || !((kotlin.reflect.jvm.internal.impl.descriptors.i)h2).isExpect()) {
                    return h2;
                }
                if(h1 == null) {
                    h1 = h2;
                }
            }
        }
        return h1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        o[] arr_o = this.a();
        Collection collection0 = this.c.getContributedDescriptors(i0, l0);
        for(int v = 0; v < arr_o.length; ++v) {
            collection0 = z8.a.concat(collection0, arr_o[v].getContributedDescriptors(i0, l0));
        }
        return collection0 == null ? T0.emptySet() : collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        o[] arr_o = this.a();
        Collection collection0 = this.c.getContributedFunctions(i0, b0);
        for(int v = 0; v < arr_o.length; ++v) {
            collection0 = z8.a.concat(collection0, arr_o[v].getContributedFunctions(i0, b0));
        }
        return collection0 == null ? T0.emptySet() : collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        o[] arr_o = this.a();
        Collection collection0 = this.c.getContributedVariables(i0, b0);
        for(int v = 0; v < arr_o.length; ++v) {
            collection0 = z8.a.concat(collection0, arr_o[v].getContributedVariables(i0, b0));
        }
        return collection0 == null ? T0.emptySet() : collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        o[] arr_o = this.a();
        Set set0 = new LinkedHashSet();
        for(int v = 0; v < arr_o.length; ++v) {
            n0.addAll(set0, arr_o[v].getFunctionNames());
        }
        set0.addAll(this.c.getFunctionNames());
        return set0;
    }

    public final LazyJavaPackageScope getJavaScope$descriptors_jvm() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        o[] arr_o = this.a();
        Set set0 = new LinkedHashSet();
        for(int v = 0; v < arr_o.length; ++v) {
            n0.addAll(set0, arr_o[v].getVariableNames());
        }
        set0.addAll(this.c.getVariableNames());
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        f8.a.record(this.a.getComponents().getLookupTracker(), b0, this.b, i0);
    }

    @Override
    public String toString() {
        return "scope for " + this.b;
    }
}

