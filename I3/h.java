package i3;

import Y5.e;
import java.util.List;

public final class h {
    public final String a;
    public final List b;
    public static final h c;

    static {
        h.c = new g().build();
    }

    public h(String s, List list0) {
        super();
        this.a = s;
        this.b = list0;
    }

    public static h getDefaultInstance() {
        return h.c;
    }

    @e(tag = 2)
    public List getLogEventDroppedList() {
        return this.b;
    }

    @e(tag = 1)
    public String getLogSource() {
        return this.a;
    }

    public static g newBuilder() {
        return new g();
    }
}

