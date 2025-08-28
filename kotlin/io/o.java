package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public class o {
    public o() {
        super();
    }

    public static final int a(String s) {
        int v = File.separatorChar;
        int v1 = T.indexOf$default(s, ((char)v), 0, false, 4, null);
        if(v1 == 0) {
            if(s.length() > 1 && s.charAt(1) == v) {
                int v2 = T.indexOf$default(s, ((char)v), 2, false, 4, null);
                if(v2 >= 0) {
                    int v3 = T.indexOf$default(s, ((char)v), v2 + 1, false, 4, null);
                    return v3 < 0 ? s.length() : v3 + 1;
                }
            }
            return 1;
        }
        if(v1 > 0 && s.charAt(v1 - 1) == 58) {
            return v1 + 1;
        }
        return v1 != -1 || !T.endsWith$default(s, ':', false, 2, null) ? 0 : s.length();
    }

    public static final File getRoot(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        return new File(o.getRootName(file0));
    }

    public static final String getRootName(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.getPath();
        A.checkNotNullExpressionValue(s, "getPath(...)");
        String s1 = file0.getPath();
        A.checkNotNullExpressionValue(s1, "getPath(...)");
        String s2 = s.substring(0, o.a(s1));
        A.checkNotNullExpressionValue(s2, "substring(...)");
        return s2;
    }

    public static final boolean isRooted(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.getPath();
        A.checkNotNullExpressionValue(s, "getPath(...)");
        return o.a(s) > 0;
    }

    public static final File subPath(File file0, int v, int v1) {
        A.checkNotNullParameter(file0, "<this>");
        return o.toComponents(file0).subPath(v, v1);
    }

    public static final f toComponents(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        String s = file0.getPath();
        A.checkNotNull(s);
        int v = o.a(s);
        String s1 = s.substring(0, v);
        A.checkNotNullExpressionValue(s1, "substring(...)");
        String s2 = s.substring(v);
        A.checkNotNullExpressionValue(s2, "substring(...)");
        if(s2.length() == 0) {
            return new f(new File(s1), h0.emptyList());
        }
        Iterable iterable0 = T.split$default(s2, new char[]{File.separatorChar}, false, 0, 6, null);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(new File(((String)object0)));
        }
        return new f(new File(s1), arrayList0);
    }
}

