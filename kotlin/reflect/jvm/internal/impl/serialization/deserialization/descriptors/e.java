package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.H;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.resolve.j;
import kotlin.reflect.jvm.internal.impl.resolve.u;

public final class e extends j {
    public final ArrayList a;

    public e(ArrayList arrayList0) {
        this.a = arrayList0;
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
        if(c1 instanceof F) {
            ((F)c1).putInUserDataMap(H.INSTANCE, c0);
        }
    }
}

