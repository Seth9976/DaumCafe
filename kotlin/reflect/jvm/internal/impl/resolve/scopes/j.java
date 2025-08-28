package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.resolve.u;

public final class j extends kotlin.reflect.jvm.internal.impl.resolve.j {
    public final ArrayList a;
    public final GivenFunctionsMemberScope b;

    public j(ArrayList arrayList0, GivenFunctionsMemberScope givenFunctionsMemberScope0) {
        this.a = arrayList0;
        this.b = givenFunctionsMemberScope0;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void addFakeOverride(c c0) {
        A.checkNotNullParameter(c0, "fakeOverride");
        u.resolveUnknownVisibilityForMember(c0, null);
        this.a.add(c0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.j
    public final void conflict(c c0, c c1) {
        A.checkNotNullParameter(c0, "fromSuper");
        A.checkNotNullParameter(c1, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.b.a + ": " + c0 + " vs " + c1).toString());
    }
}

