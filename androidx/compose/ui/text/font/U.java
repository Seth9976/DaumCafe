package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.collections.G;

public abstract class u {
    public static final t FontFamily(j0 j00) {
        return new Y(j00);
    }

    public static final t FontFamily(List list0) {
        return new z(list0);
    }

    public static final t FontFamily(q[] arr_q) {
        return new z(G.asList(arr_q));
    }
}

