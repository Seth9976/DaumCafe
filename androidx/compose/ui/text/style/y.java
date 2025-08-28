package androidx.compose.ui.text.style;

import java.util.List;
import kotlin.jvm.internal.s;

public final class y {
    public y(s s0) {
        super();
    }

    public final z combine(List list0) {
        Integer integer0 = 0;
        int v1 = list0.size();
        for(int v = 0; v < v1; ++v) {
            integer0 = (int)(integer0.intValue() | ((z)list0.get(v)).getMask());
        }
        return new z(integer0.intValue());
    }

    public final z getLineThrough() {
        return z.access$getLineThrough$cp();
    }

    public static void getLineThrough$annotations() {
    }

    public final z getNone() {
        return z.access$getNone$cp();
    }

    public static void getNone$annotations() {
    }

    public final z getUnderline() {
        return z.access$getUnderline$cp();
    }

    public static void getUnderline$annotations() {
    }
}

