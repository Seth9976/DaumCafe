package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Mc.h;
import Mc.i;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$14", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.14 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.14(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.14(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.14)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i0 = (i)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(i0 instanceof h) {
            OtablePostFragment.access$getViewModel(OtablePostFragment.this).updatePostWithSuspendProfile(((h)i0).getProfileId(), ((h)i0).getWriterSuspendStatus());
            boolean z = OtablePostFragment.access$getViewModel(OtablePostFragment.this).isCommentInputClosed();
            OtablePostFragment.access$updateWebViewCommentInputClosed(OtablePostFragment.this, z);
        }
        return L.INSTANCE;
    }
}

