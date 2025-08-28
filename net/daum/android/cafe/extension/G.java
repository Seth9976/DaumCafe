package net.daum.android.cafe.extension;

import Tb.l;
import android.content.Context;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.K;

public final class g extends h {
    public static final int $stable = 8;
    public final String b;
    public final String c;
    public final OffsetDateTime d;
    public final Integer e;

    public g(String s, String s1, OffsetDateTime offsetDateTime0, Integer integer0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "author");
        A.checkNotNullParameter(offsetDateTime0, "date");
        super(integer0, null);
        this.b = s;
        this.c = s1;
        this.d = offsetDateTime0;
        this.e = integer0;
    }

    public g(String s, String s1, OffsetDateTime offsetDateTime0, Integer integer0, int v, s s2) {
        if((v & 8) != 0) {
            integer0 = null;
        }
        this(s, s1, offsetDateTime0, integer0);
    }

    public final String component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final OffsetDateTime component3() {
        return this.d;
    }

    public final Integer component4() {
        return this.e;
    }

    public final g copy(String s, String s1, OffsetDateTime offsetDateTime0, Integer integer0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "author");
        A.checkNotNullParameter(offsetDateTime0, "date");
        return new g(s, s1, offsetDateTime0, integer0);
    }

    public static g copy$default(g g0, String s, String s1, OffsetDateTime offsetDateTime0, Integer integer0, int v, Object object0) {
        if((v & 1) != 0) {
            s = g0.b;
        }
        if((v & 2) != 0) {
            s1 = g0.c;
        }
        if((v & 4) != 0) {
            offsetDateTime0 = g0.d;
        }
        if((v & 8) != 0) {
            integer0 = g0.e;
        }
        return g0.copy(s, s1, offsetDateTime0, integer0);
    }

    @Override  // net.daum.android.cafe.extension.h
    public String description(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = K.formatTimeline(context0, l.toDate(this.d));
        return this.b + ", " + this.c + ", " + s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((g)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((g)object0).d) ? A.areEqual(this.e, ((g)object0).e) : false;
    }

    @Override  // net.daum.android.cafe.extension.h
    public Integer getActionLabel() {
        return this.e;
    }

    public final String getAuthor() {
        return this.c;
    }

    public final OffsetDateTime getDate() {
        return this.d;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.d, j0.e(this.b.hashCode() * 0x1F, 0x1F, this.c), 0x1F);
        return this.e == null ? v : v + this.e.hashCode();
    }

    @Override
    public String toString() {
        return "PostTitle(title=" + this.b + ", author=" + this.c + ", date=" + this.d + ", actionLabel=" + this.e + ")";
    }
}

