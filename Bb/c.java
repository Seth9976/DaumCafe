package bb;

import Ib.q2;
import Qb.m;
import Qb.z;
import U7.l;
import Wa.f;
import Ya.a;
import android.text.Spanned;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Cafe;

public final class c extends z1 implements f {
    public static final int $stable = 8;
    public final q2 b;
    public final l c;

    public c(q2 q20, l l0) {
        A.checkNotNullParameter(q20, "binding");
        A.checkNotNullParameter(l0, "onClick");
        super(q20.getRoot());
        this.b = q20;
        this.c = l0;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        Cafe cafe0 = (Cafe)a0.getData(v);
        if(cafe0 == null) {
            return;
        }
        q2 q20 = this.b;
        int v1 = 0;
        int v2 = a0.isPrevItemSameType(v) ? 8 : 0;
        q20.vMarginFirst.setVisibility(v2);
        View view0 = q20.vMarginLast;
        if(a0.isNextItemSameType(v)) {
            v1 = 8;
        }
        view0.setVisibility(v1);
        Spanned spanned0 = cafe0.getEscapedGrpname();
        q20.tvGrpname.setText((spanned0 == null ? null : spanned0.toString()));
        String s = net.daum.android.cafe.image.c.convertImageSize(cafe0.getIconImage(), new g(100, 100).stillImage());
        A.checkNotNullExpressionValue(q20.ivIcon, "ivIcon");
        z z0 = z.Companion.getProfileCircleIcon();
        m.loadBitmap$default(q20.ivIcon, s, z0, null, null, 12, null);
        A9.a a1 = new A9.a(14, this, cafe0);
        q20.llWrapper.setOnClickListener(a1);
    }
}

