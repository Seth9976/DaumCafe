package Xa;

import Ib.t2;
import Wa.f;
import Ya.a;
import android.widget.ImageView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class m extends z1 implements f {
    public final t2 b;
    public final n c;

    public m(n n0, t2 t20) {
        A.checkNotNullParameter(t20, "binding");
        this.c = n0;
        super(t20.getRoot());
        this.b = t20;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        Integer integer0 = (Integer)a0.getData(v);
        t2 t20 = this.b;
        int v1 = 8;
        t20.vTopMargin.setVisibility((v == 0 ? 0 : 8));
        int v2 = v + 1 == a0.getItemCount() ? 0 : 8;
        t20.vBottomMargin.setVisibility(v2);
        String s = t20.getRoot().getContext().getString(Z0.HotplyNotiSettingFragment_select_count_unit, new Object[]{integer0});
        t20.tvCountNumber.setText(s);
        ImageView imageView0 = t20.ivCountNumberCheck;
        n n0 = this.c;
        if(n.access$getSelectedPosition$p(n0) == v) {
            v1 = 0;
        }
        imageView0.setVisibility(v1);
        D6.a a1 = new D6.a(n0, v, this, 3);
        t20.llWrapper.setOnClickListener(a1);
    }
}

