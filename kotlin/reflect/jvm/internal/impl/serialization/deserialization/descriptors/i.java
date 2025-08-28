package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import U7.l;
import g8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.p;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.q;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.storage.z;

public abstract class i extends p {
    public final q a;
    public final h b;
    public final y c;
    public final z d;
    public static final kotlin.reflect.z[] e;

    static {
        i.e = new kotlin.reflect.z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(i.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(i.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};
    }

    public i(q q0, List list0, List list1, List list2, a a0) {
        A.checkNotNullParameter(q0, "c");
        A.checkNotNullParameter(list0, "functionList");
        A.checkNotNullParameter(list1, "propertyList");
        A.checkNotNullParameter(list2, "typeAliasList");
        A.checkNotNullParameter(a0, "classNames");
        super();
        this.a = q0;
        DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0 = ((o)q0.getComponents().getConfiguration()).getPreserveDeclarationsOrdering() ? new DeserializedMemberScope.NoReorderImplementation(this, list0, list1, list2) : new DeserializedMemberScope.OptimizedImplementation(this, list0, list1, list2);
        this.b = deserializedMemberScope$NoReorderImplementation0;
        this.c = ((v)q0.getStorageManager()).createLazyValue(new DeserializedMemberScope.classNames.2(a0));
        this.d = ((v)q0.getStorageManager()).createNullableLazyValue(new DeserializedMemberScope.classifierNamesLazy.2(this));
    }

    public abstract void a(ArrayList arg1, l arg2);

    public final Collection b(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0, NoLookupLocation noLookupLocation0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        A.checkNotNullParameter(noLookupLocation0, "location");
        ArrayList arrayList0 = new ArrayList(0);
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h h0 = kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion;
        if(i0.acceptsKinds(h0.getSINGLETON_CLASSIFIERS_MASK())) {
            this.a(arrayList0, l0);
        }
        h h1 = this.b;
        h1.addFunctionsAndPropertiesTo(arrayList0, i0, l0, noLookupLocation0);
        if(i0.acceptsKinds(h0.getCLASSIFIERS_MASK())) {
            for(Object object0: this.getClassNames$deserialization()) {
                kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)object0;
                if(((Boolean)l0.invoke(i1)).booleanValue()) {
                    c c0 = this.e(i1);
                    kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, this.a.getComponents().deserializeClass(c0));
                }
            }
        }
        if(i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getTYPE_ALIASES_MASK())) {
            for(Object object1: h1.getTypeAliasNames()) {
                kotlin.reflect.jvm.internal.impl.name.i i2 = (kotlin.reflect.jvm.internal.impl.name.i)object1;
                if(((Boolean)l0.invoke(i2)).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, h1.getTypeAliasByName(i2));
                }
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);
    }

    public void c(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "functions");
    }

    public void d(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "descriptors");
    }

    public abstract c e(kotlin.reflect.jvm.internal.impl.name.i arg1);

    public abstract Set f();

    public abstract Set g();

    public final Set getClassNames$deserialization() {
        return (Set)D.getValue(this.c, this, i.e[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        return (Set)D.getValue(this.d, this, i.e[1]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public kotlin.reflect.jvm.internal.impl.descriptors.h getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        if(this.i(i0)) {
            c c0 = this.e(i0);
            return this.a.getComponents().deserializeClass(c0);
        }
        h h0 = this.b;
        return h0.getTypeAliasNames().contains(i0) ? h0.getTypeAliasByName(i0) : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.b.getContributedFunctions(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.b.getContributedVariables(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getFunctionNames() {
        return this.b.getFunctionNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getVariableNames() {
        return this.b.getVariableNames();
    }

    public abstract Set h();

    public boolean i(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return this.getClassNames$deserialization().contains(i0);
    }

    public boolean j(m0 m00) {
        A.checkNotNullParameter(m00, "function");
        return true;
    }
}

