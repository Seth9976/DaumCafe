package db;

import A9.a;
import Ib.L1;
import U7.p;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.NightMode;

public final class h extends z1 {
    public static final int $stable;
    public static final g Companion;
    public final L1 b;
    public final p c;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
    }

    public h(L1 l10, p p0, s s0) {
        super(l10.getRoot());
        this.b = l10;
        this.c = p0;
    }

    public final void bind(NightMode nightMode0) {
        A.checkNotNullParameter(nightMode0, "nightMode");
        this.b.viewSettingUiMode.setTitle(nightMode0.getName());
        this.b.viewSettingUiMode.setSelected(nightMode0.isSelected());
        this.b.viewSettingUiMode.setDescription(nightMode0.getDescription());
        a a0 = new a(21, this, nightMode0);
        this.itemView.setOnClickListener(a0);
    }
}

