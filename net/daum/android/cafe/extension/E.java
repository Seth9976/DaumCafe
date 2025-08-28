package net.daum.android.cafe.extension;

import android.content.Context;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

public final class e extends h {
    public static final int $stable;
    public final String b;
    public final String c;
    public final Integer d;

    public e(String s, String s1, Integer integer0) {
        A.checkNotNullParameter(s1, "content");
        super(Z0.acc_see_post_details, null);
        this.b = s;
        this.c = s1;
        this.d = integer0;
    }

    public e(String s, String s1, Integer integer0, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(s, s1, integer0);
    }

    public final String component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final Integer component3() {
        return this.d;
    }

    public final e copy(String s, String s1, Integer integer0) {
        A.checkNotNullParameter(s1, "content");
        return new e(s, s1, integer0);
    }

    public static e copy$default(e e0, String s, String s1, Integer integer0, int v, Object object0) {
        if((v & 1) != 0) {
            s = e0.b;
        }
        if((v & 2) != 0) {
            s1 = e0.c;
        }
        if((v & 4) != 0) {
            integer0 = e0.d;
        }
        return e0.copy(s, s1, integer0);
    }

    @Override  // net.daum.android.cafe.extension.h
    public String description(Context context0) {
        A.checkNotNullParameter(context0, "context");
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = this.b;
        if(s != null) {
            stringBuilder0.append(s + ", ");
        }
        stringBuilder0.append(this.c);
        Integer integer0 = this.d;
        if(integer0 != null) {
            stringBuilder0.append(", " + context0.getString(Z0.acc_attached_image_count_info, new Object[]{integer0}));
        }
        return stringBuilder0.toString();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.b, ((e)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((e)object0).c) ? A.areEqual(this.d, ((e)object0).d) : false;
    }

    public final String getContent() {
        return this.c;
    }

    public final Integer getImageCount() {
        return this.d;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e((this.b == null ? 0 : this.b.hashCode()) * 0x1F, 0x1F, this.c);
        Integer integer0 = this.d;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return v1 + v;
    }

    @Override
    public String toString() {
        return "PostContent(title=" + this.b + ", content=" + this.c + ", imageCount=" + this.d + ")";
    }
}

