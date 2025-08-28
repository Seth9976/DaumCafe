package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import B.e;
import androidx.compose.animation.j0;

public final class i extends l {
    public static final int $stable;
    public final int a;
    public final int b;
    public final int c;

    public i(int v, int v1, int v2) {
        super(null);
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final i copy(int v, int v1, int v2) {
        return new i(v, v1, v2);
    }

    public static i copy$default(i i0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = i0.a;
        }
        if((v3 & 2) != 0) {
            v1 = i0.b;
        }
        if((v3 & 4) != 0) {
            v2 = i0.c;
        }
        return i0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(this.a != ((i)object0).a) {
            return false;
        }
        return this.b == ((i)object0).b ? this.c == ((i)object0).c : false;
    }

    public final int getProgress() {
        return this.c;
    }

    public final int getTotalCount() {
        return this.b;
    }

    public final int getUploadedCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Progress(uploadedCount=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", progress=");
        return e.l(this.c, ")", stringBuilder0);
    }
}

