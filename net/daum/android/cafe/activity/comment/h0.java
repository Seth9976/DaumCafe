package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comments;

public final class h0 extends k0 {
    public static final int $stable = 8;
    public final Comments a;

    public h0(Comments comments0) {
        A.checkNotNullParameter(comments0, "comments");
        super(null);
        this.a = comments0;
    }

    public final Comments component1() {
        return this.a;
    }

    public final h0 copy(Comments comments0) {
        A.checkNotNullParameter(comments0, "comments");
        return new h0(comments0);
    }

    public static h0 copy$default(h0 h00, Comments comments0, int v, Object object0) {
        if((v & 1) != 0) {
            comments0 = h00.a;
        }
        return h00.copy(comments0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h0 ? A.areEqual(this.a, ((h0)object0).a) : false;
    }

    public final Comments getComments() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "ShowWriteForm(comments=" + this.a + ")";
    }
}

