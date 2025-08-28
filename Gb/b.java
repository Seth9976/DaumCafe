package gb;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import db.m;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;

public final class b implements DialogInterface.OnClickListener {
    public final f b;
    public final m c;
    public final int d;

    public b(f f0, m m0, int v) {
        super();
        this.b = f0;
        this.c = m0;
        this.d = v;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        this.b.getClass();
        Integer integer0 = Integer.valueOf(((String)this.c.getItem(v)));
        x0.showToast(this.b.getContext(), Z0.HotplyNotiSettingFragment_change_toast);
        this.b.i.updateCount(this.d, integer0);
        dialogInterface0.dismiss();
    }
}

