package net.daum.android.cafe.activity.write.article;

import Ib.z;
import android.view.View.OnLongClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.ViewKt;

public final class l implements View.OnLongClickListener {
    public final CafeWriteArticleActivity b;

    public l(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = cafeWriteArticleActivity0;
    }

    @Override  // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view0) {
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.b;
        z z0 = cafeWriteArticleActivity0.x;
        z z1 = null;
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        ViewKt.setVisible(z0.tvDebugCdmCopy);
        z z2 = cafeWriteArticleActivity0.x;
        if(z2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z2 = null;
        }
        ViewKt.setVisible(z2.tvDebugCdmPaste);
        z z3 = cafeWriteArticleActivity0.x;
        if(z3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        A.checkNotNullExpressionValue(z3.tvDebugCdmCopy, "tvDebugCdmCopy");
        j j0 = new j(cafeWriteArticleActivity0, 10);
        ViewKt.onClick$default(z3.tvDebugCdmCopy, 0L, 0, false, false, false, j0, 0x1F, null);
        z z4 = cafeWriteArticleActivity0.x;
        if(z4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z4;
        }
        A.checkNotNullExpressionValue(z1.tvDebugCdmPaste, "tvDebugCdmPaste");
        j j1 = new j(cafeWriteArticleActivity0, 11);
        ViewKt.onClick$default(z1.tvDebugCdmPaste, 0L, 0, false, false, false, j1, 0x1F, null);
        return true;
    }
}

