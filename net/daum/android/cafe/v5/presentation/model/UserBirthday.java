package net.daum.android.cafe.v5.presentation.model;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;", "", "year", "", "month", "day", "<init>", "(III)V", "getYear", "()I", "getMonth", "getDay", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserBirthday {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserBirthday$Companion;", "", "<init>", "()V", "fromString", "Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;", "birthString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UserBirthday fromString(String s) {
            A.checkNotNullParameter(s, "birthString");
            int v = 0;
            String s1 = s.substring(0, 4);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            Integer integer0 = M.toIntOrNull(s1);
            int v1 = integer0 == null ? 0 : ((int)integer0);
            String s2 = s.substring(4, 6);
            A.checkNotNullExpressionValue(s2, "substring(...)");
            Integer integer1 = M.toIntOrNull(s2);
            int v2 = integer1 == null ? 0 : ((int)integer1);
            String s3 = s.substring(6, 8);
            A.checkNotNullExpressionValue(s3, "substring(...)");
            Integer integer2 = M.toIntOrNull(s3);
            if(integer2 != null) {
                v = (int)integer2;
            }
            return new UserBirthday(v1, v2, v);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int day;
    private final int month;
    private final int year;

    static {
        UserBirthday.Companion = new Companion(null);
    }

    public UserBirthday(int v, int v1, int v2) {
        super();
        this.year = v;
        this.month = v1;
        this.day = v2;
    }

    public final int component1() {
        return this.year;
    }

    public final int component2() {
        return this.month;
    }

    public final int component3() {
        return this.day;
    }

    public final UserBirthday copy(int v, int v1, int v2) {
        return new UserBirthday(v, v1, v2);
    }

    public static UserBirthday copy$default(UserBirthday userBirthday0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = userBirthday0.year;
        }
        if((v3 & 2) != 0) {
            v1 = userBirthday0.month;
        }
        if((v3 & 4) != 0) {
            v2 = userBirthday0.day;
        }
        return userBirthday0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserBirthday)) {
            return false;
        }
        if(this.year != ((UserBirthday)object0).year) {
            return false;
        }
        return this.month == ((UserBirthday)object0).month ? this.day == ((UserBirthday)object0).day : false;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    @Override
    public int hashCode() {
        return this.day + j0.c(this.month, this.year * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.year, this.month, "UserBirthday(year=", ", month=", ", day=");
        return e.l(this.day, ")", stringBuilder0);
    }
}

