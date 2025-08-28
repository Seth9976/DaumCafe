package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$observeViewModel$2", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$CommentListWithMeta;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.observeViewModel.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableCommentsFragment.observeViewModel.2(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsFragment.observeViewModel.2(OtableCommentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.observeViewModel.2)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        b0 b00 = (b0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).onUpdateCommentsList(b00);
        if(b00.isEmpty()) {
            OtableCommentsFragment.access$showEmptyLayout(OtableCommentsFragment.this);
            OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(b.INSTANCE);
        }
        else {
            OtableCommentsFragment.access$hideEmptyLayout(OtableCommentsFragment.this);
            OtableCommentsFragment.this.getAdapter().submitConvertedList(b00, b00.getNeedShowItemForOverCount(), b00.getReadUpToHereCommentId(), new T(0, b00, OtableCommentsFragment.this));
        }
        OtableCommentsFragment.access$setTitleWithCommentCount(OtableCommentsFragment.this, b00.getTotalCount());
        return L.INSTANCE;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment.observeViewModel.2.1.1 extends AdaptedFunctionReference implements l {
            public net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment.observeViewModel.2.1.1(Object object0) {
                super(1, object0, OtableCommentsFragment.class, "checkGoToLastReadCommentButtonVisible", "checkGoToLastReadCommentButtonVisible()Lkotlinx/coroutines/Job;", 12);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return OtableCommentsFragment.observeViewModel.2.invokeSuspend$lambda$0$checkGoToLastReadCommentButtonVisible(((OtableCommentsFragment)this.receiver), d0);
            }
        }

    }

    private static final void invokeSuspend$lambda$0(b0 b00, OtableCommentsFragment otableCommentsFragment0) {
        long v = b00.getAndResetScrollToCommentIdAsLong();
        if(v != -1L) {
            otableCommentsFragment0.p(0L, otableCommentsFragment0.getAdapter().commentIndexToPosition(v), true);
        }
        otableCommentsFragment0.runSafely(800L, new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment.observeViewModel.2.1.1(otableCommentsFragment0));
    }

    private static final Object invokeSuspend$lambda$0$checkGoToLastReadCommentButtonVisible(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.access$checkGoToLastReadCommentButtonVisible(otableCommentsFragment0);
        return L.INSTANCE;
    }
}

