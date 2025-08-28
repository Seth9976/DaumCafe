package a4;

import android.text.TextUtils;
import j4.Y;
import j4.a;
import j4.v;

public final class e {
    public static final int SSA_ALIGNMENT_BOTTOM_CENTER = 2;
    public static final int SSA_ALIGNMENT_BOTTOM_LEFT = 1;
    public static final int SSA_ALIGNMENT_BOTTOM_RIGHT = 3;
    public static final int SSA_ALIGNMENT_MIDDLE_CENTER = 5;
    public static final int SSA_ALIGNMENT_MIDDLE_LEFT = 4;
    public static final int SSA_ALIGNMENT_MIDDLE_RIGHT = 6;
    public static final int SSA_ALIGNMENT_TOP_CENTER = 8;
    public static final int SSA_ALIGNMENT_TOP_LEFT = 7;
    public static final int SSA_ALIGNMENT_TOP_RIGHT = 9;
    public static final int SSA_ALIGNMENT_UNKNOWN = -1;
    public final int alignment;
    public final String name;

    public e(String s, int v) {
        super();
        this.name = s;
        this.alignment = v;
    }

    public static int a(String s) {
        boolean z;
        try {
            int v = Integer.parseInt(s.trim());
            switch(v) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: 
                case 7: 
                case 8: 
                case 9: {
                    z = true;
                    break;
                }
                default: {
                    z = false;
                }
            }
            if(z) {
                return v;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        B.e.C("Ignoring unknown alignment: ", s, "SsaStyle");
        return -1;
    }

    public static e fromStyleLine(String s, c c0) {
        a.checkArgument(s.startsWith("Style:"));
        String[] arr_s = TextUtils.split(s.substring(6), ",");
        int v = c0.length;
        if(arr_s.length != v) {
            v.w("SsaStyle", Y.formatInvariant("Skipping malformed \'Style:\' line (expected %s values, found %s): \'%s\'", new Object[]{v, ((int)arr_s.length), s}));
            return null;
        }
        try {
            return new e(arr_s[c0.nameIndex].trim(), e.a(arr_s[c0.alignmentIndex]));
        }
        catch(RuntimeException runtimeException0) {
            v.w("SsaStyle", "Skipping malformed \'Style:\' line: \'" + s + "\'", runtimeException0);
            return null;
        }
    }
}

