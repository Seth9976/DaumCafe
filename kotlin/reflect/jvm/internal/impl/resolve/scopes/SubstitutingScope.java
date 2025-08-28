package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.a;
import g8.b;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.r0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.e;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.O0;

public final class SubstitutingScope implements o {
    public final o a;
    public final O0 b;
    public HashMap c;
    public final l d;

    public SubstitutingScope(o o0, O0 o00) {
        A.checkNotNullParameter(o0, "workerScope");
        A.checkNotNullParameter(o00, "givenSubstitutor");
        super();
        this.a = o0;
        n.lazy(new a() {
            final O0 $givenSubstitutor;

            {
                this.$givenSubstitutor = o00;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final O0 invoke() {
                return this.$givenSubstitutor.getSubstitution().buildSubstitutor();
            }
        });
        K0 k00 = o00.getSubstitution();
        A.checkNotNullExpressionValue(k00, "givenSubstitutor.substitution");
        this.b = e.wrapWithCapturingSubstitution$default(k00, false, 1, null).buildSubstitutor();
        this.d = n.lazy(new a() {
            {
                SubstitutingScope.this = substitutingScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                Collection collection0 = r.getContributedDescriptors$default(SubstitutingScope.access$getWorkerScope$p(SubstitutingScope.this), null, null, 3, null);
                return SubstitutingScope.access$substitute(SubstitutingScope.this, collection0);
            }
        });
    }

    public final Collection a(Collection collection0) {
        if(this.b.isEmpty()) {
            return collection0;
        }
        if(collection0.isEmpty()) {
            return collection0;
        }
        Collection collection1 = kotlin.reflect.jvm.internal.impl.utils.a.newLinkedHashSetWithExpectedSize(collection0.size());
        for(Object object0: collection0) {
            ((AbstractCollection)collection1).add(this.b(((m)object0)));
        }
        return collection1;
    }

    public static final o access$getWorkerScope$p(SubstitutingScope substitutingScope0) {
        return substitutingScope0.a;
    }

    public static final Collection access$substitute(SubstitutingScope substitutingScope0, Collection collection0) {
        return substitutingScope0.a(collection0);
    }

    public final m b(m m0) {
        O0 o00 = this.b;
        if(o00.isEmpty()) {
            return m0;
        }
        if(this.c == null) {
            this.c = new HashMap();
        }
        HashMap hashMap0 = this.c;
        A.checkNotNull(hashMap0);
        Object object0 = hashMap0.get(m0);
        if(object0 == null) {
            if(!(m0 instanceof r0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + m0).toString());
            }
            object0 = ((r0)m0).substitute(o00);
            if(object0 == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + m0 + " substitution fails");
            }
            hashMap0.put(m0, object0);
        }
        A.checkNotNull(((m)object0), "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return (m)object0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        return this.a.getClassifierNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        h h0 = this.a.getContributedClassifier(i0, b0);
        return h0 == null ? null : ((h)this.b(h0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, U7.l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return (Collection)this.d.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.a(this.a.getContributedFunctions(i0, b0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.a(this.a.getContributedVariables(i0, b0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        return this.a.getFunctionNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        return this.a.getVariableNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, b b0) {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.m.recordLookup(this, i0, b0);
    }
}

