package net.daum.android.cafe.push;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.push.PushType;

public final class q extends s {
    public static final int $stable;
    public final PushType a;

    public q(PushType pushType0) {
        A.checkNotNullParameter(pushType0, "pushType");
        super(null);
        this.a = pushType0;
    }

    @Override  // net.daum.android.cafe.push.s
    public String cause() {
        return "PushType(" + this.a + ") is not allow user setting";
    }

    public final PushType component1() {
        return this.a;
    }

    public final q copy(PushType pushType0) {
        A.checkNotNullParameter(pushType0, "pushType");
        return new q(pushType0);
    }

    public static q copy$default(q q0, PushType pushType0, int v, Object object0) {
        if((v & 1) != 0) {
            pushType0 = q0.a;
        }
        return q0.copy(pushType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? this.a == ((q)object0).a : false;
    }

    public final PushType getPushType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "NotAllowPushType(pushType=" + this.a + ")";
    }
}

