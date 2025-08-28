package e4;

import j4.Y;
import j4.a;

public final class g {
    public static final String[] a;
    public final String[] classes;
    public final String name;
    public final int position;
    public final String voice;

    static {
        g.a = new String[0];
    }

    public g(String s, int v, String s1, String[] arr_s) {
        super();
        this.position = v;
        this.name = s;
        this.voice = s1;
        this.classes = arr_s;
    }

    public static g buildStartTag(String s, int v) {
        String s2;
        String s1 = s.trim();
        a.checkArgument(!s1.isEmpty());
        int v1 = s1.indexOf(" ");
        if(v1 == -1) {
            s2 = "";
        }
        else {
            String s3 = s1.substring(v1).trim();
            s1 = s1.substring(0, v1);
            s2 = s3;
        }
        String[] arr_s = Y.split(s1, "\\.");
        String s4 = arr_s[0];
        return arr_s.length <= 1 ? new g(s4, v, s2, g.a) : new g(s4, v, s2, ((String[])Y.nullSafeArrayCopyOfRange(arr_s, 1, arr_s.length)));
    }

    public static g buildWholeCueVirtualTag() {
        return new g("", 0, "", new String[0]);
    }
}

