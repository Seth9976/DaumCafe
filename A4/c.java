package a4;

import android.text.TextUtils;
import j4.Y;

public final class c {
    public final int alignmentIndex;
    public final int length;
    public final int nameIndex;

    public c(int v, int v1, int v2) {
        super();
        this.nameIndex = v;
        this.alignmentIndex = v1;
        this.length = v2;
    }

    public static c fromFormatLine(String s) {
        String[] arr_s = TextUtils.split(s.substring(7), ",");
        int v1 = -1;
        int v2 = -1;
        for(int v = 0; v < arr_s.length; ++v) {
            String s1 = Y.toLowerInvariant(arr_s[v].trim());
            s1.getClass();
            if(s1.equals("name")) {
                v1 = v;
            }
            else if(s1.equals("alignment")) {
                v2 = v;
            }
        }
        return v1 == -1 ? null : new c(v1, v2, arr_s.length);
    }
}

