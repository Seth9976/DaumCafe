package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class h implements n {
    public static final int $stable;
    public final String a;

    public h(String s) {
        A.checkNotNullParameter(s, "noticePostId");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final h copy(String s) {
        A.checkNotNullParameter(s, "noticePostId");
        return new h(s);
    }

    public static h copy$default(h h0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = h0.a;
        }
        return h0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? A.areEqual(this.a, ((h)object0).a) : false;
    }

    public final String getNoticePostId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Notice(noticePostId="), this.a, ")");
    }
}

