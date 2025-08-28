package kotlinx.coroutines;

import kotlinx.coroutines.internal.E;
import kotlinx.coroutines.internal.O;

public abstract class a0 {
    public static final e0 a;

    static {
        e0 e00;
        if(O.systemProp("kotlinx.coroutines.main.delay", false)) {
            c1 c10 = j0.getMain();
            e00 = E.isMissing(c10) || !(c10 instanceof e0) ? Z.INSTANCE : ((e0)c10);
        }
        else {
            e00 = Z.INSTANCE;
        }
        a0.a = e00;
    }

    public static final e0 getDefaultDelay() {
        return a0.a;
    }

    public static void getDefaultDelay$annotations() {
    }
}

