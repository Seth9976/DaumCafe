package net.daum.android.cafe.activity.setting.interest;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class e implements DialogInterface.OnClickListener {
    public final f b;

    public e(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        this.b.q.loadInterestArticleList();
    }
}

