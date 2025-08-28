package x1;

import androidx.compose.animation.j0;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

public final class b {
    public static final a Companion = null;
    public static final int DELETION_MODE_ALL = 0;
    public static final int DELETION_MODE_EXCLUDE_INTERNAL_DATA = 1;
    public static final int MATCH_BEHAVIOR_DELETE = 0;
    public static final int MATCH_BEHAVIOR_PRESERVE = 1;
    public final int a;
    public final int b;
    public final Instant c;
    public final Instant d;
    public final List e;
    public final List f;

    static {
        b.Companion = new a(null);
    }

    public b(int v, int v1, Instant instant0, Instant instant1, List list0, List list1) {
        A.checkNotNullParameter(instant0, "start");
        A.checkNotNullParameter(instant1, "end");
        A.checkNotNullParameter(list0, "domainUris");
        A.checkNotNullParameter(list1, "originUris");
        super();
        this.a = v;
        this.b = v1;
        this.c = instant0;
        this.d = instant1;
        this.e = list0;
        this.f = list1;
    }

    public b(int v, int v1, Instant instant0, Instant instant1, List list0, List list1, int v2, s s0) {
        if((v2 & 4) != 0) {
            instant0 = Instant.MIN;
            A.checkNotNullExpressionValue(instant0, "MIN");
        }
        if((v2 & 8) != 0) {
            instant1 = Instant.MAX;
            A.checkNotNullExpressionValue(instant1, "MAX");
        }
        if((v2 & 16) != 0) {
            list0 = h0.emptyList();
        }
        if((v2 & 0x20) != 0) {
            list1 = h0.emptyList();
        }
        this(v, v1, instant0, instant1, list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? this.a == ((b)object0).a && A.areEqual(new HashSet(this.e), new HashSet(((b)object0).e)) && A.areEqual(new HashSet(this.f), new HashSet(((b)object0).f)) && A.areEqual(this.c, ((b)object0).c) && A.areEqual(this.d, ((b)object0).d) && this.b == ((b)object0).b : false;
    }

    public final int getDeletionMode() {
        return this.a;
    }

    public final List getDomainUris() {
        return this.e;
    }

    public final Instant getEnd() {
        return this.d;
    }

    public final int getMatchBehavior() {
        return this.b;
    }

    public final List getOriginUris() {
        return this.f;
    }

    public final Instant getStart() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.b + (this.d.hashCode() + (this.c.hashCode() + j0.i(this.f, j0.i(this.e, this.a * 0x1F, 0x1F), 0x1F)) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("DeletionRequest { DeletionMode=", (this.a == 0 ? "DELETION_MODE_ALL" : "DELETION_MODE_EXCLUDE_INTERNAL_DATA"), ", MatchBehavior=", (this.b == 0 ? "MATCH_BEHAVIOR_DELETE" : "MATCH_BEHAVIOR_PRESERVE"), ", Start=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", End=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", DomainUris=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", OriginUris=");
        return d.d(stringBuilder0, this.f, " }");
    }
}

