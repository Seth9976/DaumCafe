package net.daum.android.cafe.external;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.GiftSchemeResult;

public final class j extends k {
    public static final int $stable = 8;
    public final o a;
    public final String b;
    public final String c;

    public j(o o0, String s, String s1) {
        A.checkNotNullParameter(o0, "gift");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "receiverUserId");
        super(null);
        this.a = o0;
        this.b = s;
        this.c = s1;
    }

    public j(GiftSchemeResult giftSchemeResult0, String s, String s1) {
        A.checkNotNullParameter(giftSchemeResult0, "result");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "receiverUserId");
        this(new o(giftSchemeResult0.getGiftScheme().getSchemeParameter()), s, s1);
    }

    public final o component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final j copy(o o0, String s, String s1) {
        A.checkNotNullParameter(o0, "gift");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "receiverUserId");
        return new j(o0, s, s1);
    }

    public static j copy$default(j j0, o o0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = j0.a;
        }
        if((v & 2) != 0) {
            s = j0.b;
        }
        if((v & 4) != 0) {
            s1 = j0.c;
        }
        return j0.copy(o0, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(!A.areEqual(this.a, ((j)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((j)object0).b) ? A.areEqual(this.c, ((j)object0).c) : false;
    }

    public final o getGift() {
        return this.a;
    }

    public final String getGrpCode() {
        return this.b;
    }

    public final String getReceiverUserId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Launch(gift=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", grpCode=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", receiverUserId=");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

