package he;

import kotlin.jvm.internal.s;

public final class n {
    public n(s s0) {
        super();
    }

    public final o get() {
        try {
            Class class0 = Class.forName("dalvik.system.CloseGuard");
            return new o(class0.getMethod("get", null), class0.getMethod("open", String.class), class0.getMethod("warnIfOpen", null));
        }
        catch(Exception unused_ex) {
            return new o(null, null, null);
        }
    }
}

