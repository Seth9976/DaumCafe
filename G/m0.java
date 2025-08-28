package G;

import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.X;
import androidx.compose.ui.text.font.t;

public final class m0 {
    public static final int $stable;
    public static final m0 INSTANCE;
    public static final X a;
    public static final X b;
    public static final T c;
    public static final T d;
    public static final T e;

    static {
        m0.INSTANCE = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
        m0.a = t.Companion.getSansSerif();
        m0.b = t.Companion.getSansSerif();
        m0.c = T.Companion.getBold();
        m0.d = T.Companion.getMedium();
        m0.e = T.Companion.getNormal();
    }

    public final X getBrand() {
        return m0.a;
    }

    public final X getPlain() {
        return m0.b;
    }

    public final T getWeightBold() {
        return m0.c;
    }

    public final T getWeightMedium() {
        return m0.d;
    }

    public final T getWeightRegular() {
        return m0.e;
    }
}

