package Yc;

import Aa.b;
import Ib.B;
import U7.l;
import android.content.Context;
import android.widget.Button;
import androidx.compose.ui.contentcapture.a;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.v5.presentation.model.OtableRecommendName;
import net.daum.android.cafe.v5.presentation.model.TableType;
import u0.h;

public final class c extends z1 {
    public static final int $stable = 8;
    public final l b;
    public final B c;

    public c(l l0, B b0) {
        A.checkNotNullParameter(l0, "onSelectVisit");
        A.checkNotNullParameter(b0, "binding");
        super(b0.getRoot());
        this.b = l0;
        this.c = b0;
    }

    public final void bind(OtableRecommendName otableRecommendName0) {
        A.checkNotNullParameter(otableRecommendName0, "item");
        Context context0 = ViewKt.context(this.c);
        this.c.tvName.setText(otableRecommendName0.getName());
        this.c.tvName.setTextColor(h.getColor(context0, (otableRecommendName0.isDuplicateTable() ? Q0.type_red : Q0.type_1)));
        ViewKt.setVisibleOrGone(this.c.tvRecommendLabel, otableRecommendName0.isFirstOfRecommendTables());
        ViewKt.setVisibleOrGone(this.c.ivBadgeCertified, otableRecommendName0.getTableType() == TableType.Certified);
        A.checkNotNullExpressionValue(this.c.tvVisit, "tvVisit");
        b b0 = new b(15, this, otableRecommendName0);
        ViewKt.onClick$default(this.c.tvVisit, 0L, 0, false, false, false, b0, 0x1F, null);
        A.checkNotNullExpressionValue(this.c.tvVisit, "tvVisit");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        String s = otableRecommendName0.getTableType().isCertified() ? a.p(context0.getString(Z0.acc_otable_certified_table), ", ") : "";
        j.applyAccessibilityInfo$default(this.c.tvVisit, d0, null, s + otableRecommendName0.getName(), null, null, null, 58, null);
    }
}

