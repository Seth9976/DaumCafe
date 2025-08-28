package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeGuidance;

public final class b implements l {
    public static final int $stable;
    public final OcafeGuidance a;

    public b(OcafeGuidance ocafeGuidance0) {
        A.checkNotNullParameter(ocafeGuidance0, "feedNotice");
        super();
        this.a = ocafeGuidance0;
    }

    public final OcafeGuidance component1() {
        return this.a;
    }

    public final b copy(OcafeGuidance ocafeGuidance0) {
        A.checkNotNullParameter(ocafeGuidance0, "feedNotice");
        return new b(ocafeGuidance0);
    }

    public static b copy$default(b b0, OcafeGuidance ocafeGuidance0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeGuidance0 = b0.a;
        }
        return b0.copy(ocafeGuidance0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? A.areEqual(this.a, ((b)object0).a) : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final OcafeGuidance getFeedNotice() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Guidance(feedNotice=" + this.a + ")";
    }
}

