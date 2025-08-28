package ob;

import android.widget.Filter.FilterListener;
import java.util.List;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import vd.d;

public final class i implements Filter.FilterListener {
    public final m b;

    public i(m m0) {
        super();
        this.b = m0;
    }

    @Override  // android.widget.Filter$FilterListener
    public final void onFilterComplete(int v) {
        int v1;
        m m0 = this.b;
        h h0 = m0.f;
        if(h0 != null) {
            d d0 = m0.g;
            if(d0 == null) {
                v1 = 0;
            }
            else {
                List list0 = d0.getAllItems();
                v1 = list0 == null ? 0 : list0.size();
            }
            h0.setCount(v, v1);
        }
        if(v > 0) {
            m0.a();
            return;
        }
        m0.c(ErrorLayoutType.KEYWORD_NOT_EXIST);
    }
}

