package net.daum.android.cafe.external.tiara;

import J8.h;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.t0;

@g
public final class x {
    public static final int $stable;
    public static final w Companion;
    public final List a;
    public final f b;
    public static final l[] c;

    static {
        x.Companion = new w(null);
        x.$stable = 8;
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(3);
        x.c = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, g0), null};
    }

    public x(int v, List list0, f f0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, v.INSTANCE.getDescriptor());
        }
        super();
        this.a = list0;
        this.b = f0;
    }

    public x(List list0, f f0) {
        A.checkNotNullParameter(list0, "recList");
        A.checkNotNullParameter(f0, "inputTxt");
        super();
        this.a = list0;
        this.b = f0;
    }

    public static final l[] access$get$childSerializers$cp() {
        return x.c;
    }

    public final List component1() {
        return this.a;
    }

    public final f component2() {
        return this.b;
    }

    public final x copy(List list0, f f0) {
        A.checkNotNullParameter(list0, "recList");
        A.checkNotNullParameter(f0, "inputTxt");
        return new x(list0, f0);
    }

    public static x copy$default(x x0, List list0, f f0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = x0.a;
        }
        if((v & 2) != 0) {
            f0 = x0.b;
        }
        return x0.copy(list0, f0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        return A.areEqual(this.a, ((x)object0).a) ? A.areEqual(this.b, ((x)object0).b) : false;
    }

    public final f getInputTxt() {
        return this.b;
    }

    public static void getInputTxt$annotations() {
    }

    public final List getRecList() {
        return this.a;
    }

    public static void getRecList$annotations() {
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ToSomePlaceInfo(recList=" + this.a + ", inputTxt=" + this.b + ")";
    }

    public static final void write$Self$app_prodRelease(x x0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)x.c[0].getValue()), x0.a);
        h0.encodeSerializableElement(r0, 1, d.INSTANCE, x0.b);
    }
}

