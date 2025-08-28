package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;

public final class d implements l {
    public static final int $stable;
    public final OcafeLabel a;

    public d(OcafeLabel ocafeLabel0) {
        A.checkNotNullParameter(ocafeLabel0, "label");
        super();
        this.a = ocafeLabel0;
    }

    public final OcafeLabel component1() {
        return this.a;
    }

    public final d copy(OcafeLabel ocafeLabel0) {
        A.checkNotNullParameter(ocafeLabel0, "label");
        return new d(ocafeLabel0);
    }

    public static d copy$default(d d0, OcafeLabel ocafeLabel0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeLabel0 = d0.a;
        }
        return d0.copy(ocafeLabel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final OcafeLabel getLabel() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Label(label=" + this.a + ")";
    }
}

