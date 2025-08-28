package net.daum.android.cafe.activity.write.article;

import Ib.z;
import Kd.c;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Y;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.LoadingStatus;
import net.daum.android.cafe.activity.write.article.data.WriteType;

public final class k implements Y {
    public final CafeWriteArticleActivity b;

    public k(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = cafeWriteArticleActivity0;
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        if(((LoadingStatus)object0) != null) {
            CafeWriteArticleActivity cafeWriteArticleActivity0 = this.b;
            boolean z = true;
            z z1 = null;
            switch(t.$EnumSwitchMapping$0[((LoadingStatus)object0).ordinal()]) {
                case 1: {
                    c c0 = cafeWriteArticleActivity0.y;
                    if(c0 == null) {
                        A.throwUninitializedPropertyAccessException("progressDialog");
                        c0 = null;
                    }
                    c0.show();
                    break;
                }
                case 2: {
                    c c1 = cafeWriteArticleActivity0.y;
                    if(c1 == null) {
                        A.throwUninitializedPropertyAccessException("progressDialog");
                        c1 = null;
                    }
                    c1.dismiss();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            boolean z2 = ((LoadingStatus)object0) == LoadingStatus.End && cafeWriteArticleActivity0.l().getWriteType() == WriteType.Write;
            z z3 = cafeWriteArticleActivity0.x;
            if(z3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z3 = null;
            }
            int v = 8;
            z3.btnSelectBoard.setVisibility((z2 ? 0 : 8));
            z z4 = cafeWriteArticleActivity0.x;
            if(z4 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z4 = null;
            }
            View view0 = z4.btnSelectBoardArrow;
            if(z2) {
                v = 0;
            }
            view0.setVisibility(v);
            z z5 = cafeWriteArticleActivity0.x;
            if(z5 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z5 = null;
            }
            LoadingStatus loadingStatus0 = LoadingStatus.Loading;
            z5.keditorView.setEnabled(loadingStatus0 != ((LoadingStatus)object0));
            z z6 = cafeWriteArticleActivity0.x;
            if(z6 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z6;
            }
            TextView textView0 = z1.btnTempArticleList;
            if(loadingStatus0 == ((LoadingStatus)object0)) {
                z = false;
            }
            textView0.setEnabled(z);
        }
    }
}

