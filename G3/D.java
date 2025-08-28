package g3;

import android.content.Context;
import androidx.compose.animation.j0;
import p3.a;

public final class d extends j {
    public final Context a;
    public final a b;
    public final a c;
    public final String d;

    public d(Context context0, a a0, a a1, String s) {
        super();
        if(context0 == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context0;
        if(a0 == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = a0;
        if(a1 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = a1;
        if(s == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof j) {
            Context context0 = ((j)object0).getApplicationContext();
            if(this.a.equals(context0)) {
                a a0 = ((j)object0).getWallClock();
                if(this.b.equals(a0)) {
                    a a1 = ((j)object0).getMonotonicClock();
                    if(this.c.equals(a1)) {
                        String s = ((j)object0).getBackendName();
                        return this.d.equals(s);
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // g3.j
    public Context getApplicationContext() {
        return this.a;
    }

    @Override  // g3.j
    public String getBackendName() {
        return this.d;
    }

    @Override  // g3.j
    public a getMonotonicClock() {
        return this.c;
    }

    @Override  // g3.j
    public a getWallClock() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return (((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ this.d.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CreationContext{applicationContext=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", wallClock=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", monotonicClock=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", backendName=");
        return j0.r(stringBuilder0, this.d, "}");
    }
}

