package net.daum.android.cafe.extension;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class f extends h {
    public static final int $stable;
    public final int b;
    public final boolean c;

    public f(int v, boolean z) {
        super(((int)(z ? Z0.acc_recommend_cancel : Z0.acc_recommend_select)), null);
        this.b = v;
        this.c = z;
    }

    public final int component1() {
        return this.b;
    }

    public final boolean component2() {
        return this.c;
    }

    public final f copy(int v, boolean z) {
        return new f(v, z);
    }

    public static f copy$default(f f0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = f0.b;
        }
        if((v1 & 2) != 0) {
            z = f0.c;
        }
        return f0.copy(v, z);
    }

    @Override  // net.daum.android.cafe.extension.h
    public String description(Context context0) {
        A.checkNotNullParameter(context0, "context");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(context0.getString(Z0.acc_recommend_count_info, new Object[]{this.b}));
        if(this.c) {
            stringBuilder0.append(", " + context0.getString(Z0.acc_selected));
        }
        return stringBuilder0.toString();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return this.b == ((f)object0).b ? this.c == ((f)object0).c : false;
    }

    public final boolean getDidIRecommend() {
        return this.c;
    }

    public final int getRecommendCount() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + this.b * 0x1F;
    }

    @Override
    public String toString() {
        return "PostRecommend(recommendCount=" + this.b + ", didIRecommend=" + this.c + ")";
    }
}

