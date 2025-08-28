package net.daum.android.cafe.v5.presentation.screen.otable.post;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$10", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/WebViewPostInfo;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.10 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.10(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.10(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.10)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        U0 u00 = (U0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(u00 == null) {
            return L.INSTANCE;
        }
        if(!u00.isLoaded()) {
            OtablePostFragment.access$loadPost(OtablePostFragment.this, u00);
        }
        return L.INSTANCE;
    }
}

