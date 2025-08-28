package ab;

import Ib.n2;
import Wa.f;
import Ya.c;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.util.z;

public final class a extends z1 implements f {
    public static final int $stable = 8;
    public final c b;
    public final n2 c;

    public a(c c0, n2 n20) {
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(n20, "binding");
        super(n20.getRoot());
        this.b = c0;
        this.c = n20;
    }

    @Override  // Wa.f
    public void render(int v, Ya.a a0) {
        A.checkNotNullParameter(a0, "adapter");
        Board board0 = (Board)a0.getData(v);
        this.c.tvGrpname.setText(z.replaceFullSpaceToHalfSpace((board0 == null ? null : board0.getName())));
        int v1 = 0;
        int v2 = this.b.isFiltered() ? 8 : 0;
        this.c.llRoot.setVisibility(v2);
        View view0 = this.c.vTopLine;
        if(v == 0) {
            v1 = 8;
        }
        view0.setVisibility(v1);
    }
}

