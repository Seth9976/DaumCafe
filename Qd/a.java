package qd;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class a {
    public static final int $stable = 8;
    public final OtablePostComment a;

    public a() {
        this(null, 1, null);
    }

    public a(OtablePostComment otablePostComment0) {
        super();
        this.a = otablePostComment0;
    }

    public a(OtablePostComment otablePostComment0, int v, s s0) {
        if((v & 1) != 0) {
            otablePostComment0 = null;
        }
        this(otablePostComment0);
    }

    public final OtablePostComment component1() {
        return this.a;
    }

    public final a copy(OtablePostComment otablePostComment0) {
        return new a(otablePostComment0);
    }

    public static a copy$default(a a0, OtablePostComment otablePostComment0, int v, Object object0) {
        if((v & 1) != 0) {
            otablePostComment0 = a0.a;
        }
        return a0.copy(otablePostComment0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    public final OtablePostComment getParentComment() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OpenCommentWriterEvent(parentComment=" + this.a + ")";
    }
}

