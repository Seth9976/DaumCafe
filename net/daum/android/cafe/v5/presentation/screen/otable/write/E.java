package net.daum.android.cafe.v5.presentation.screen.otable.write;

import androidx.compose.animation.j0;

public final class e extends f {
    public static final int $stable;
    public final int a;
    public final int b;
    public final int c;

    public e(int v, int v1, int v2) {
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

    public final e copy(int v, int v1, int v2) {
        return new e(v, v1, v2);
    }

    public static e copy$default(e e0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = e0.a;
        }
        if((v3 & 2) != 0) {
            v1 = e0.b;
        }
        if((v3 & 4) != 0) {
            v2 = e0.c;
        }
        return e0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(this.a != ((e)object0).a) {
            return false;
        }
        return this.b == ((e)object0).b ? this.c == ((e)object0).c : false;
    }

    public final int getPercentage() {
        return this.c;
    }

    public final int getTotalCount() {
        return this.a;
    }

    public final int getUploadedCount() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Uploading(totalCount=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", uploadedCount=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", percentage=");
        return B.e.l(this.c, ")", stringBuilder0);
    }
}

