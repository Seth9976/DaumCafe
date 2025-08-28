package net.daum.android.cafe.activity.popular.view.popularpageselect;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable;
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public b() {
        this(null, null, null, null, 15, null);
    }

    public b(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "dailyTitle");
        A.checkNotNullParameter(s1, "dailyDesc");
        A.checkNotNullParameter(s2, "weeklyTitle");
        A.checkNotNullParameter(s3, "monthlyTitle");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
    }

    public b(String s, String s1, String s2, String s3, int v, s s4) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            s2 = "WEEKLY";
        }
        if((v & 8) != 0) {
            s3 = "MONTHLY";
        }
        this(s, s1, s2, s3);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final b copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "dailyTitle");
        A.checkNotNullParameter(s1, "dailyDesc");
        A.checkNotNullParameter(s2, "weeklyTitle");
        A.checkNotNullParameter(s3, "monthlyTitle");
        return new b(s, s1, s2, s3);
    }

    public static b copy$default(b b0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = b0.a;
        }
        if((v & 2) != 0) {
            s1 = b0.b;
        }
        if((v & 4) != 0) {
            s2 = b0.c;
        }
        if((v & 8) != 0) {
            s3 = b0.d;
        }
        return b0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(!A.areEqual(this.a, ((b)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((b)object0).c) ? A.areEqual(this.d, ((b)object0).d) : false;
    }

    public final String getDailyDesc() {
        return this.b;
    }

    public final String getDailyTitle() {
        return this.a;
    }

    public final String getMonthlyTitle() {
        return this.d;
    }

    public final String getWeeklyTitle() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PopularPageSelect(dailyTitle=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", dailyDesc=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", weeklyTitle=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", monthlyTitle=");
        return j0.r(stringBuilder0, this.d, ")");
    }
}

