package net.daum.android.cafe.extension;

import B.e;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class d extends h {
    public static final int $stable;
    public final int b;

    public d(int v) {
        super(Z0.acc_comment, null);
        this.b = v;
    }

    public final int component1() {
        return this.b;
    }

    public final d copy(int v) {
        return new d(v);
    }

    public static d copy$default(d d0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.b;
        }
        return d0.copy(v);
    }

    @Override  // net.daum.android.cafe.extension.h
    public String description(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(Z0.acc_comment_count_info, new Object[]{String.valueOf(this.b)});
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? this.b == ((d)object0).b : false;
    }

    public final int getCommentCount() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PostComment(commentCount=");
        return e.l(this.b, ")", stringBuilder0);
    }
}

