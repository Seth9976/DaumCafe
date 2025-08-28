package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$initWebView$2$1", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.initWebView.2.1 extends SuspendLambda implements l {
    int label;

    public OtablePostFragment.initWebView.2.1(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OtablePostFragment.initWebView.2.1(OtablePostFragment.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OtablePostFragment.initWebView.2.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        F0 f00 = OtablePostFragment.access$getBinding$p(OtablePostFragment.this);
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.favoriteGuidePopup.setGoneWithAnimation();
        return L.INSTANCE;
    }
}

