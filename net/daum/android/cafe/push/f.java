package net.daum.android.cafe.push;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.model.push.PushGroup;

public final class f {
    public static final int $stable;
    public final int a;
    public final int b;
    public final PushGroup c;
    public final String d;

    public f(int v, int v1, PushGroup pushGroup0, String s) {
        A.checkNotNullParameter(pushGroup0, "pushGroup");
        A.checkNotNullParameter(s, "alert");
        super();
        this.a = v;
        this.b = v1;
        this.c = pushGroup0;
        this.d = s;
    }

    public f(int v, int v1, PushGroup pushGroup0, String s, int v2, s s1) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        this(v, v1, pushGroup0, s);
    }

    public f(int v, NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "data");
        this(0, v, notiData0.type().getGroup(), notiData0.getContent());
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final PushGroup component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final f copy(int v, int v1, PushGroup pushGroup0, String s) {
        A.checkNotNullParameter(pushGroup0, "pushGroup");
        A.checkNotNullParameter(s, "alert");
        return new f(v, v1, pushGroup0, s);
    }

    public static f copy$default(f f0, int v, int v1, PushGroup pushGroup0, String s, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = f0.a;
        }
        if((v2 & 2) != 0) {
            v1 = f0.b;
        }
        if((v2 & 4) != 0) {
            pushGroup0 = f0.c;
        }
        if((v2 & 8) != 0) {
            s = f0.d;
        }
        return f0.copy(v, v1, pushGroup0, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(f.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.push.NotificationData");
        return this.a == ((f)object0).a ? this.c == ((f)object0).c : false;
    }

    public final String getAlert() {
        return this.d;
    }

    public final int getMId() {
        return this.a;
    }

    public final int getNotificationId() {
        return this.b;
    }

    public final PushGroup getPushGroup() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Notification(mId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", pId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", pushGroup=\'");
        stringBuilder0.append(this.c);
        stringBuilder0.append("\', alert=\'");
        return j0.r(stringBuilder0, this.d, "\')");
    }
}

