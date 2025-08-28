package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import g8.b;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class a implements o {
    public a() {
        super();
    }

    public abstract o a();

    public final o getActualScope() {
        if(this.a() instanceof a) {
            o o0 = this.a();
            A.checkNotNull(o0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
            return ((a)o0).getActualScope();
        }
        return this.a();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        return this.a().getClassifierNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.a().getContributedClassifier(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return this.a().getContributedDescriptors(i0, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.a().getContributedFunctions(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.a().getContributedVariables(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        return this.a().getFunctionNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        return this.a().getVariableNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.a().recordLookup(i0, b0);
    }
}

