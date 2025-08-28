package net.daum.android.cafe.activity.write.article;

import Ib.z;
import O7.d;
import U7.p;
import android.widget.TextView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$5", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "selectedHead", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.5(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.5(CafeWriteArticleActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(String s, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.5)this.create(s, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        String s = (String)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        z z0 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        TextView textView0 = z0.writeArticleSelectedHeadName;
        if(s == null || s.length() == 0) {
            s = CafeWriteArticleActivity.this.getResources().getString(Z0.WriteFragment_select_head);
        }
        textView0.setText(s);
        return L.INSTANCE;
    }
}

