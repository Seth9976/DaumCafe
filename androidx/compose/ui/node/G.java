package androidx.compose.ui.node;

import androidx.compose.runtime.F;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.e;

public interface g {
    public static final f Companion;

    static {
        g.Companion = f.a;
    }

    int getCompositeKeyHash();

    static void getCompositeKeyHash$annotations() {
    }

    F getCompositionLocalMap();

    e getDensity();

    LayoutDirection getLayoutDirection();

    n0 getMeasurePolicy();

    w getModifier();

    F1 getViewConfiguration();

    void setCompositeKeyHash(int arg1);

    void setCompositionLocalMap(F arg1);

    void setDensity(e arg1);

    void setLayoutDirection(LayoutDirection arg1);

    void setMeasurePolicy(n0 arg1);

    void setModifier(w arg1);

    void setViewConfiguration(F1 arg1);
}

