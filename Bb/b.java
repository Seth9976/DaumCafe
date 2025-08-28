package bb;

import Ib.r2;
import Wa.f;
import Ya.a;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class b extends z1 implements f {
    public static final int $stable = 8;
    public final r2 b;

    public b(r2 r20) {
        A.checkNotNullParameter(r20, "binding");
        super(r20.getRoot());
        this.b = r20;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        int v1 = a0.getHeaderCount();
        r2 r20 = this.b;
        if(v1 > 0) {
            String s = String.valueOf(a0.getHeaderCount());
            r20.tvCount.setText(s);
        }
        if(!a0.isFiltered() && a0.getItemCount() != 0) {
            if(a0.getHeaderCount() == 0) {
                r20.llWrapper.setVisibility(8);
                return;
            }
            r20.llWrapper.setVisibility(0);
            return;
        }
        r20.llWrapper.setVisibility(8);
    }
}

