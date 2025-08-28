package db;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import vd.b;

public final class m extends b {
    public static final int $stable;
    public static final l Companion;
    public int g;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m() {
        super();
    }

    public final int getSelectedPosition() {
        return this.g;
    }

    public final void setItem(List list0) {
        A.checkNotNullParameter(list0, "strlist");
        this.addAll(list0);
    }

    public final void setItem(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "fontSizeList");
        this.addAll(b0.toList(arr_s));
    }

    public final void setSelectedPosition(int v) {
        this.g = v;
    }

    public final void updateItem(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "strlist");
        this.clear();
        this.setItem(arr_s);
    }
}

