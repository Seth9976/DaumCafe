package androidx.core.os;

import android.os.Build.VERSION;
import java.util.Locale;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class b {
    public static final int AD_SERVICES_EXTENSION_INT;
    public static final b INSTANCE;
    public static final int R_EXTENSION_INT;
    public static final int S_EXTENSION_INT;
    public static final int T_EXTENSION_INT;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        int v = Build.VERSION.SDK_INT;
        int v1 = 0;
        b.R_EXTENSION_INT = v < 30 ? 0 : a.INSTANCE.getExtensionVersion(30);
        b.S_EXTENSION_INT = v < 30 ? 0 : a.INSTANCE.getExtensionVersion(0x1F);
        b.T_EXTENSION_INT = v < 30 ? 0 : a.INSTANCE.getExtensionVersion(33);
        if(v >= 30) {
            v1 = a.INSTANCE.getExtensionVersion(1000000);
        }
        b.AD_SERVICES_EXTENSION_INT = v1;
    }

    @f
    public static final boolean isAtLeastN() {
        return true;
    }

    @f
    public static final boolean isAtLeastNMR1() {
        return true;
    }

    @f
    public static final boolean isAtLeastO() {
        return true;
    }

    @f
    public static final boolean isAtLeastOMR1() {
        return true;
    }

    @f
    public static final boolean isAtLeastP() {
        return true;
    }

    public static final boolean isAtLeastPreReleaseCodename(String s, String s1) {
        A.checkNotNullParameter(s, "codename");
        A.checkNotNullParameter(s1, "buildCodename");
        if(A.areEqual("REL", s1)) {
            return false;
        }
        Locale locale0 = Locale.ROOT;
        String s2 = s1.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String s3 = s.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return s2.compareTo(s3) >= 0;
    }

    @f
    public static final boolean isAtLeastQ() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @f
    public static final boolean isAtLeastR() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @f
    public static final boolean isAtLeastS() {
        int v = Build.VERSION.SDK_INT;
        if(v < 0x1F) {
            if(v >= 30) {
                String s = Build.VERSION.CODENAME;
                A.checkNotNullExpressionValue(s, "CODENAME");
                return b.isAtLeastPreReleaseCodename("S", s);
            }
            return false;
        }
        return true;
    }

    @f
    public static final boolean isAtLeastSv2() {
        int v = Build.VERSION.SDK_INT;
        if(v < 0x20) {
            if(v >= 0x1F) {
                String s = Build.VERSION.CODENAME;
                A.checkNotNullExpressionValue(s, "CODENAME");
                return b.isAtLeastPreReleaseCodename("Sv2", s);
            }
            return false;
        }
        return true;
    }

    @f
    public static final boolean isAtLeastT() {
        int v = Build.VERSION.SDK_INT;
        if(v < 33) {
            if(v >= 0x20) {
                String s = Build.VERSION.CODENAME;
                A.checkNotNullExpressionValue(s, "CODENAME");
                return b.isAtLeastPreReleaseCodename("Tiramisu", s);
            }
            return false;
        }
        return true;
    }

    @f
    public static final boolean isAtLeastU() {
        int v = Build.VERSION.SDK_INT;
        if(v < 34) {
            if(v >= 33) {
                String s = Build.VERSION.CODENAME;
                A.checkNotNullExpressionValue(s, "CODENAME");
                return b.isAtLeastPreReleaseCodename("UpsideDownCake", s);
            }
            return false;
        }
        return true;
    }

    public static final boolean isAtLeastV() {
        if(Build.VERSION.SDK_INT >= 34) {
            String s = Build.VERSION.CODENAME;
            A.checkNotNullExpressionValue(s, "CODENAME");
            return b.isAtLeastPreReleaseCodename("VanillaIceCream", s);
        }
        return false;
    }
}

