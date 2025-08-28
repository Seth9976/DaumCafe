package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Ib.A0;
import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import xd.v;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$initView$6$1", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.initView.6.1 extends SuspendLambda implements l {
    int label;

    public OtableCommentsFragment.initView.6.1(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OtableCommentsFragment.initView.6.1(OtableCommentsFragment.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.initView.6.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        A0 a00 = OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this);
        v v0 = OtableCommentsFragment.access$getLastItemDetector(OtableCommentsFragment.this);
        a00.rcvComments.addOnScrollListener(v0);
        A0 a01 = OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this);
        S s0 = new S(OtableCommentsFragment.this);
        a01.rcvComments.addOnScrollListener(s0);
        return L.INSTANCE;
    }
}

