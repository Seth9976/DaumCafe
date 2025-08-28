package net.daum.android.cafe.activity.cafe.home.edit;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public final class s {
    public static final int $stable;
    public static final r Companion;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;

    static {
        s.Companion = new r(null);
    }

    public s() {
        this(null, null, null, null, null, null, false, false, 0xFF, null);
    }

    public s(String s, String s1, String s2, String s3, String s4, String s5, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "iconImage");
        A.checkNotNullParameter(s1, "homeImage");
        A.checkNotNullParameter(s2, "currentIconImage");
        A.checkNotNullParameter(s3, "currentHomeImage");
        A.checkNotNullParameter(s4, "defaultIconImage");
        A.checkNotNullParameter(s5, "defaultHomeImage");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = s5;
        this.g = z;
        this.h = z1;
    }

    public s(String s, String s1, String s2, String s3, String s4, String s5, boolean z, boolean z1, int v, kotlin.jvm.internal.s s6) {
        String s7 = "";
        String s8 = (v & 1) == 0 ? s : "";
        String s9 = (v & 2) == 0 ? s1 : "";
        if((v & 0x20) == 0) {
            s7 = s5;
        }
        this(s8, s9, ((v & 4) == 0 ? s2 : s8), ((v & 8) == 0 ? s3 : s9), ((v & 16) == 0 ? s4 : ""), s7, ((v & 0x40) == 0 ? z : true), ((v & 0x80) == 0 ? z1 : true));
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final String component6() {
        return this.f;
    }

    public final boolean component7() {
        return this.g;
    }

    public final boolean component8() {
        return this.h;
    }

    public final s copy(String s, String s1, String s2, String s3, String s4, String s5, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "iconImage");
        A.checkNotNullParameter(s1, "homeImage");
        A.checkNotNullParameter(s2, "currentIconImage");
        A.checkNotNullParameter(s3, "currentHomeImage");
        A.checkNotNullParameter(s4, "defaultIconImage");
        A.checkNotNullParameter(s5, "defaultHomeImage");
        return new s(s, s1, s2, s3, s4, s5, z, z1);
    }

    public static s copy$default(s s0, String s1, String s2, String s3, String s4, String s5, String s6, boolean z, boolean z1, int v, Object object0) {
        String s7 = (v & 1) == 0 ? s1 : s0.a;
        String s8 = (v & 2) == 0 ? s2 : s0.b;
        String s9 = (v & 4) == 0 ? s3 : s0.c;
        String s10 = (v & 8) == 0 ? s4 : s0.d;
        String s11 = (v & 16) == 0 ? s5 : s0.e;
        String s12 = (v & 0x20) == 0 ? s6 : s0.f;
        boolean z2 = (v & 0x40) == 0 ? z : s0.g;
        return (v & 0x80) == 0 ? s0.copy(s7, s8, s9, s10, s11, s12, z2, z1) : s0.copy(s7, s8, s9, s10, s11, s12, z2, s0.h);
    }

    public final s deleteHomeImage() {
        return s.copy$default(this, null, null, null, this.f, null, null, false, true, 0x77, null);
    }

    public final s deleteIconImage() {
        return s.copy$default(this, null, null, this.e, null, null, null, true, false, 0xBB, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(!A.areEqual(this.a, ((s)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((s)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((s)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((s)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((s)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((s)object0).f)) {
            return false;
        }
        return this.g == ((s)object0).g ? this.h == ((s)object0).h : false;
    }

    public final String getCurrentHomeImage() {
        return this.d;
    }

    public final String getCurrentIconImage() {
        return this.c;
    }

    public final String getDefaultHomeImage() {
        return this.f;
    }

    public final String getDefaultIconImage() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.h) + j0.f(j0.e(j0.e(j0.e(j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g);
    }

    public final boolean homeImageChanged() {
        return !A.areEqual(this.b, this.d);
    }

    public final boolean iconImageChanged() {
        return !A.areEqual(this.a, this.c);
    }

    public final boolean isDefaultHomeImage() {
        return this.h;
    }

    public final boolean isDefaultIconImage() {
        return this.g;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("EditCafeHomeUiState(iconImage=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", homeImage=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", currentIconImage=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", currentHomeImage=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", defaultIconImage=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", defaultHomeImage=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", isDefaultIconImage=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", isDefaultHomeImage=");
        return z.l(stringBuilder0, this.h, ")");
    }

    public final s updateHomeImage(String s) {
        A.checkNotNullParameter(s, "image");
        return s.copy$default(this, null, null, null, s, null, null, false, false, 0x77, null);
    }

    public final s updateIconImage(String s) {
        A.checkNotNullParameter(s, "image");
        return s.copy$default(this, null, null, s, null, null, null, false, false, 0xBB, null);
    }
}

