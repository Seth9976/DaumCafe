package net.daum.android.cafe.activity.setting.keyword;

import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import wd.a;

public final class e extends a {
    public final h b;

    public e(h h0) {
        this.b = h0;
        super();
    }

    @Override  // wd.a
    public void onCancel(DialogInterface dialogInterface0) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
        h.access$goJoinActivity(this.b);
    }

    @Override  // wd.a
    public void onClick(DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
        h.access$goJoinActivity(this.b);
    }
}

