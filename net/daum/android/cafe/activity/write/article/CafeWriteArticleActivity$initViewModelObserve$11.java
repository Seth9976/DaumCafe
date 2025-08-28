package net.daum.android.cafe.activity.write.article;

import Ib.z;
import O7.a;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$11", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.11 extends SuspendLambda implements p {
    int I$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.11(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.11(CafeWriteArticleActivity.this, d0);
        d1.I$0 = ((Number)object0).intValue();
        return d1;
    }

    public final Object invoke(int v, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.11)this.create(v, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v = this.I$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        z z0 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
        z z1 = null;
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.btnTempArticleList.setText(String.valueOf(v));
        z z2 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
        if(z2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z2;
        }
        String s = CafeWriteArticleActivity.this.getString(Z0.acc_draft_list_count, new Object[]{a.boxInt(v)});
        z1.btnTempArticleList.setContentDescription(s);
        return L.INSTANCE;
    }
}

