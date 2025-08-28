package s0;

import android.app.Notification;
import androidx.compose.animation.j0;
import h.a;
import h.c;

public final class b1 implements f1 {
    public final String a;
    public final int b;
    public final String c;
    public final Notification d;

    public b1(String s, int v, String s1, Notification notification0) {
        super();
        this.a = s;
        this.b = v;
        this.c = s1;
        this.d = notification0;
    }

    @Override  // s0.f1
    public void send(c c0) {
        ((a)c0).notify(this.a, this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NotifyTask[packageName:");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", id:");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", tag:");
        return j0.r(stringBuilder0, this.c, "]");
    }
}

