package a4;

import android.graphics.PointF;
import j4.Y;
import j4.a;
import j4.v;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class d {
    public static final Pattern a;
    public final int alignment;
    public static final Pattern b;
    public static final Pattern c;
    public static final Pattern d;
    public final PointF position;

    static {
        d.a = Pattern.compile("\\{([^}]*)\\}");
        d.b = Pattern.compile(Y.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        d.c = Pattern.compile(Y.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        d.d = Pattern.compile("\\\\an(\\d+)");
    }

    public d(PointF pointF0, int v) {
        super();
        this.alignment = v;
        this.position = pointF0;
    }

    public static PointF a(String s) {
        String s2;
        String s1;
        Matcher matcher0 = d.b.matcher(s);
        Matcher matcher1 = d.c.matcher(s);
        boolean z = matcher0.find();
        boolean z1 = matcher1.find();
        if(z) {
            if(z1) {
                v.i("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override=\'" + s + "\'");
            }
            s1 = matcher0.group(1);
            s2 = matcher0.group(2);
            return new PointF(Float.parseFloat(((String)a.checkNotNull(s1)).trim()), Float.parseFloat(((String)a.checkNotNull(s2)).trim()));
        }
        if(z1) {
            s1 = matcher1.group(1);
            s2 = matcher1.group(2);
            return new PointF(Float.parseFloat(((String)a.checkNotNull(s1)).trim()), Float.parseFloat(((String)a.checkNotNull(s2)).trim()));
        }
        return null;
    }

    public static d parseFromDialogue(String s) {
        int v1;
        Matcher matcher0 = d.a.matcher(s);
        PointF pointF0 = null;
        int v = -1;
        while(matcher0.find()) {
            String s1 = matcher0.group(1);
            try {
                PointF pointF1 = d.a(s1);
                if(pointF1 != null) {
                    pointF0 = pointF1;
                }
            }
            catch(RuntimeException unused_ex) {
            }
            try {
                Matcher matcher1 = d.d.matcher(s1);
                if(matcher1.find()) {
                    v1 = e.a(matcher1.group(1));
                    goto label_13;
                }
            }
            catch(RuntimeException unused_ex) {
                continue;
            }
            v1 = -1;
        label_13:
            if(v1 != -1) {
                v = v1;
            }
        }
        return new d(pointF0, v);
    }

    public static String stripStyleOverrides(String s) {
        return d.a.matcher(s).replaceAll("");
    }
}

