package com.kakao.adfit.m;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class a {
    private final String a;
    private final String b;

    public a(String s, String s1) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "actionId");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Action(adUnitId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", actionId=");
        return j0.q(stringBuilder0, this.b, ')');
    }
}

