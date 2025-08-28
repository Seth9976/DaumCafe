package androidx.glance.appwidget;

import B.e;
import androidx.glance.v;

public final class f implements v {
    public static final int $stable;
    public final int a;

    public f(int v) {
        super();
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final f copy(int v) {
        return new f(v);
    }

    public static f copy$default(f f0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = f0.a;
        }
        return f0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a == ((f)object0).a : false;
    }

    public final int getAppWidgetId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("AppWidgetId(appWidgetId="), this.a, ')');
    }
}

