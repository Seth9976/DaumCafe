package bb;

import Ib.s2;
import Wa.f;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class a extends z1 implements f {
    public static final int $stable = 8;
    public final s2 b;

    public a(s2 s20) {
        A.checkNotNullParameter(s20, "binding");
        super(s20.getRoot());
        this.b = s20;
    }

    @Override  // Wa.f
    public void render(int v, Ya.a a0) {
        A.checkNotNullParameter(a0, "adapter");
        int v1 = a0.getItemCount();
        s2 s20 = this.b;
        if(v1 > 0) {
            int v2 = a0.getHeaderCount() <= 0 ? 1 : 2;
            String s = String.valueOf(a0.getItemCount() - a0.getHeaderCount() - v2);
            s20.tvCount.setText(s);
        }
        s20.vTopMargin.setVisibility((v == 0 ? 8 : 0));
        if(!a0.isFiltered() && a0.getItemCount() != 0) {
            s20.rlWrapper.setVisibility(0);
            return;
        }
        s20.rlWrapper.setVisibility(8);
    }
}

