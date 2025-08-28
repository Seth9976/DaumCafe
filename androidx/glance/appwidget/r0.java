package androidx.glance.appwidget;

import android.widget.RemoteViews;
import kotlin.jvm.internal.A;

public final class r0 {
    public static final int $stable = 8;
    public final RemoteViews a;
    public final a0 b;

    public r0(RemoteViews remoteViews0, a0 a00) {
        super();
        this.a = remoteViews0;
        this.b = a00;
    }

    public final RemoteViews component1() {
        return this.a;
    }

    public final a0 component2() {
        return this.b;
    }

    public final r0 copy(RemoteViews remoteViews0, a0 a00) {
        return new r0(remoteViews0, a00);
    }

    public static r0 copy$default(r0 r00, RemoteViews remoteViews0, a0 a00, int v, Object object0) {
        if((v & 1) != 0) {
            remoteViews0 = r00.a;
        }
        if((v & 2) != 0) {
            a00 = r00.b;
        }
        return r00.copy(remoteViews0, a00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r0)) {
            return false;
        }
        return A.areEqual(this.a, ((r0)object0).a) ? A.areEqual(this.b, ((r0)object0).b) : false;
    }

    public final RemoteViews getRemoteViews() {
        return this.a;
    }

    public final a0 getView() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.a + ", view=" + this.b + ')';
    }
}

