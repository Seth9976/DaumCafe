package he;

import java.lang.reflect.Method;
import kotlin.jvm.internal.A;

public final class o {
    public static final n Companion;
    public final Method a;
    public final Method b;
    public final Method c;

    static {
        o.Companion = new n(null);
    }

    public o(Method method0, Method method1, Method method2) {
        super();
        this.a = method0;
        this.b = method1;
        this.c = method2;
    }

    public final Object createAndOpen(String s) {
        A.checkNotNullParameter(s, "closer");
        Method method0 = this.a;
        if(method0 != null) {
            try {
                Object object0 = method0.invoke(null, null);
                A.checkNotNull(this.b);
                this.b.invoke(object0, s);
                return object0;
            }
            catch(Exception unused_ex) {
            }
        }
        return null;
    }

    public final boolean warnIfOpen(Object object0) {
        if(object0 != null) {
            try {
                A.checkNotNull(this.c);
                this.c.invoke(object0, null);
                return true;
            }
            catch(Exception unused_ex) {
            }
        }
        return false;
    }
}

