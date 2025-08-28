package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

public final class g1 {
    public static final g1 a;
    public static final d1 b;
    public static final f1 c;
    public static final e1 d;
    public static final c1 e;

    static {
        g1.a = new g1();  // 初始化器: Ljava/lang/Object;-><init>()V
        g1.b = new d1();  // 初始化器: Ljava/lang/Object;-><init>()V
        g1.c = new f1();  // 初始化器: Ljava/lang/Object;-><init>()V
        g1.d = new e1();  // 初始化器: Ljava/lang/Object;-><init>()V
        g1.e = new c1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final h1 chooseCalculator-ni1skBw(int v, LayoutDirection layoutDirection0) {
        u1 u10 = v1.Companion;
        h1 h10 = g1.b;
        if(!v1.equals-impl0(v, u10.getLeft-JoeWqyM())) {
            if(v1.equals-impl0(v, u10.getTop-JoeWqyM())) {
                return g1.c;
            }
            e1 e10 = g1.d;
            if(v1.equals-impl0(v, u10.getRight-JoeWqyM())) {
                return e10;
            }
            if(v1.equals-impl0(v, u10.getBottom-JoeWqyM())) {
                return g1.e;
            }
            if(v1.equals-impl0(v, u10.getStart-JoeWqyM())) {
                return layoutDirection0 != LayoutDirection.Ltr ? e10 : h10;
            }
            if(!v1.equals-impl0(v, u10.getEnd-JoeWqyM())) {
                throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
            }
            if(layoutDirection0 == LayoutDirection.Ltr) {
                return e10;
            }
        }
        return h10;
    }
}

