package net.daum.android.cafe.v5.presentation.screen.otable.post;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.base.i;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$11", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostPageType;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.11 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.11(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.11(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((w0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(w0 w00, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.11)this.create(w00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        w0 w00 = (w0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtablePostFragment.access$updateTabBarTemplate(OtablePostFragment.this, w00);
        U0 u00 = (U0)((i)OtablePostFragment.access$getViewModel(OtablePostFragment.this).getPostInfoFlow()).getValue();
        if(u00 != null) {
            int v = u00.getCommentCount();
            OtablePostFragment.access$setTabBarCommentCount(OtablePostFragment.this, v);
        }
        return L.INSTANCE;
    }
}

