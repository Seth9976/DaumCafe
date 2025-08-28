package F0;

public abstract class t {
    public static final m ANYRTL_LTR;
    public static final m FIRSTSTRONG_LTR;
    public static final m FIRSTSTRONG_RTL;
    public static final m LOCALE;
    public static final m LTR;
    public static final m RTL;

    static {
        t.LTR = new r(null, false);
        t.RTL = new r(null, true);
        t.FIRSTSTRONG_LTR = new r(o.a, false);
        t.FIRSTSTRONG_RTL = new r(o.a, true);
        t.ANYRTL_LTR = new r(n.a, false);
        t.LOCALE = s.b;
    }
}

