package Jd;

import Ib.u3;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class m extends a {
    public static final int $stable;
    public static final k Companion;
    public final OtablePostComment b;
    public final l c;

    static {
        m.Companion = new k(null);
        m.$stable = 8;
    }

    public m(u3 u30, View view0, OtablePostComment otablePostComment0, l l0, s s0) {
        LinearLayout linearLayout0 = u30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        this.b = otablePostComment0;
        this.c = l0;
        if(otablePostComment0.getDidIWrite()) {
            A.checkNotNullExpressionValue(u30.editButton, "editButton");
            i i0 = new i(this, 0);
            ViewKt.onClick$default(u30.editButton, 0L, 0, false, false, false, i0, 0x1F, null);
            A.checkNotNullExpressionValue(u30.deleteButton, "deleteButton");
            i i1 = new i(this, 1);
            ViewKt.onClick$default(u30.deleteButton, 0L, 0, false, false, false, i1, 0x1F, null);
            return;
        }
        A.checkNotNullExpressionValue(u30.reportButton, "reportButton");
        i i2 = new i(this, 2);
        ViewKt.onClick$default(u30.reportButton, 0L, 0, false, false, false, i2, 0x1F, null);
        A.checkNotNullExpressionValue(u30.blockButton, "blockButton");
        i i3 = new i(this, 3);
        ViewKt.onClick$default(u30.blockButton, 0L, 0, false, false, false, i3, 0x1F, null);
        A.checkNotNullExpressionValue(u30.suspendProfileButton, "suspendProfileButton");
        i i4 = new i(this, 4);
        ViewKt.onClick$default(u30.suspendProfileButton, 0L, 0, false, false, false, i4, 0x1F, null);
        A.checkNotNullExpressionValue(u30.unsuspendProfileButton, "unsuspendProfileButton");
        i i5 = new i(this, 5);
        ViewKt.onClick$default(u30.unsuspendProfileButton, 0L, 0, false, false, false, i5, 0x1F, null);
    }
}

