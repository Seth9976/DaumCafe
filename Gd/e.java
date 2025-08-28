package gd;

import Aa.b;
import Ib.R1;
import Qb.m;
import Qb.z;
import U7.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;

public final class e extends z1 {
    public static final int $stable;
    public static final d Companion;
    public final R1 b;
    public final l c;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(R1 r10, l l0) {
        A.checkNotNullParameter(r10, "binding");
        A.checkNotNullParameter(l0, "onClick");
        super(r10.getRoot());
        this.b = r10;
        this.c = l0;
    }

    public final void bind(Item ocafeProfileSelect$Item0) {
        A.checkNotNullParameter(ocafeProfileSelect$Item0, "item");
        A.checkNotNullExpressionValue(this.b.sivImage, "sivImage");
        String s = ocafeProfileSelect$Item0.getImage().getSmall();
        z z0 = z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        m.loadImage$default(this.b.sivImage, s, z0, null, null, null, 28, null);
        this.b.tvName.setText(ocafeProfileSelect$Item0.getNickname());
        this.b.getRoot().setSelected(ocafeProfileSelect$Item0.isSelected());
        ConstraintLayout constraintLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, false, new b(20, this, ocafeProfileSelect$Item0), 0x1F, null);
    }
}

