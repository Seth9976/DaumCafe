package kotlinx.serialization.json.internal;

import kotlin.collections.v;
import kotlin.jvm.internal.A;

public class i {
    public final v a;
    public int b;

    public i() {
        super();
        this.a = new v();
    }

    public final void a(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "array");
        __monitor_enter(this);
        try {
            if(this.b + arr_c.length < g.a) {
                this.b += arr_c.length;
                this.a.addLast(arr_c);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final char[] b(int v) {
        char[] arr_c;
        __monitor_enter(this);
        try {
            arr_c = (char[])this.a.removeLastOrNull();
            if(arr_c == null) {
                arr_c = null;
            }
            else {
                this.b -= arr_c.length;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_c == null ? new char[v] : arr_c;
    }
}

