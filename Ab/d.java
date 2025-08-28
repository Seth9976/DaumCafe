package ab;

import Ib.m2;
import U7.l;
import Wa.f;
import Ya.a;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.hotply.BoardWithHotply;
import net.daum.android.cafe.util.z;

public final class d extends z1 implements f {
    public static final int $stable = 8;
    public final m2 b;
    public final l c;

    public d(m2 m20, l l0) {
        A.checkNotNullParameter(m20, "binding");
        A.checkNotNullParameter(l0, "onClick");
        super(m20.getRoot());
        this.b = m20;
        this.c = l0;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        BoardWithHotply boardWithHotply0 = (BoardWithHotply)a0.getData(v);
        if(boardWithHotply0 == null) {
            return;
        }
        String s = z.replaceFullSpaceToHalfSpace(boardWithHotply0.getName());
        m2 m20 = this.b;
        int v1 = 8;
        m20.tvBoardCount.setVisibility((boardWithHotply0.getHotplyCount() <= 0 ? 8 : 0));
        int v2 = a0.isPrevItemSameType(v) ? 8 : 0;
        m20.vMarginFirst.setVisibility(v2);
        View view0 = m20.vMarginLast;
        if(!a0.isNextItemSameType(v)) {
            v1 = 0;
        }
        view0.setVisibility(v1);
        m20.tvBoardName.setText(s);
        m20.tvBoardCount.setText(String.valueOf(boardWithHotply0.getHotplyCount()));
        A9.a a1 = new A9.a(13, this, boardWithHotply0);
        m20.llWrapper.setOnClickListener(a1);
    }
}

