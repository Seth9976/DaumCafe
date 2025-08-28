package ed;

import Ib.Q1;
import Qb.m;
import Qb.z;
import U7.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class c extends z1 {
    public static final int $stable;
    public static final b Companion;
    public final Q1 b;
    public final l c;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(Q1 q10, l l0) {
        A.checkNotNullParameter(q10, "binding");
        A.checkNotNullParameter(l0, "onClick");
        super(q10.getRoot());
        this.b = q10;
        this.c = l0;
    }

    public final void bind(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "item");
        A.checkNotNullExpressionValue(this.b.sivImage, "sivImage");
        String s = ocafeProfile0.getImage().getSmall();
        z z0 = z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        m.loadImage$default(this.b.sivImage, s, z0, null, null, null, 28, null);
        this.b.tvName.setText(ocafeProfile0.getNickname());
        boolean z1 = ocafeProfile0.getIntroduction().length() > 0;
        ViewKt.setVisibleOrGone(this.b.tvIntroduction, z1);
        this.b.tvIntroduction.setText(ocafeProfile0.getIntroduction());
        ConstraintLayout constraintLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, false, new Aa.b(18, this, ocafeProfile0), 0x1F, null);
    }
}

