package F9;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.search.j;
import net.daum.android.cafe.util.x0;

public final class p implements DialogInterface.OnClickListener {
    public final int b;
    public final t c;
    public final ArrayList d;

    public p(t t0, ArrayList arrayList0, int v) {
        this.b = v;
        this.c = t0;
        this.d = arrayList0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            String s = (String)this.d.get(v);
            t t0 = this.c;
            t0.j(s, v);
            dialogInterface0.dismiss();
            t0.g();
            if(t0.v.length() > 0 && v > 0) {
                t0.f();
                x0.showToast(t0.getContext(), Z0.SearchContent_toast_reset_headcont);
            }
            ((j)t0.b).requestResultViewInnerSearch();
            return;
        }
        A.checkNotNullParameter(dialogInterface0, "dialog");
        String s1 = (String)this.d.get(v);
        this.c.l(s1, v);
        dialogInterface0.dismiss();
        this.c.g();
        ((j)this.c.b).requestResultViewInnerSearch();
    }
}

