package com.kakao.adfit.p;

import android.text.TextUtils;
import androidx.compose.animation.j0;

public final class b {
    private final String a;
    private final String b;

    public b(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return b.class == class0 && (TextUtils.equals(this.a, ((b)object0).a) && TextUtils.equals(this.b, ((b)object0).b));
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Header[name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(",value=");
        return j0.r(stringBuilder0, this.b, "]");
    }
}

