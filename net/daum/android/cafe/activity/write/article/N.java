package net.daum.android.cafe.activity.write.article;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;

public final class n implements DialogInterface.OnCancelListener {
    public final CafeWriteArticleActivity b;

    public n(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = cafeWriteArticleActivity0;
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        this.b.finish();
    }
}

