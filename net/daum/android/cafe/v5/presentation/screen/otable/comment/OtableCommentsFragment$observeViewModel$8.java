package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Ib.A0;
import O7.d;
import U7.p;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.a;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$observeViewModel$8", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/GoToLastReadCommentButtonState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.observeViewModel.8 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableCommentsFragment.observeViewModel.8(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsFragment.observeViewModel.8(OtableCommentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g g0, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.observeViewModel.8)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g g0 = (g)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableCommentsFragment.access$showOrHideGoToLastReadComment(OtableCommentsFragment.this, g0.isVisible());
        if(g0.isVisible()) {
            A0 a00 = OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this);
            A.checkNotNullExpressionValue(a00.tvGoToLastReadComment, "tvGoToLastReadComment");
            U u0 = new U(0, g0, OtableCommentsFragment.this);
            ViewKt.onClick$default(a00.tvGoToLastReadComment, 0L, 0, false, false, false, u0, 0x1F, null);
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(g g0, OtableCommentsFragment otableCommentsFragment0) {
        if(g0 instanceof e) {
            int v = otableCommentsFragment0.getAdapter().readUpToHerePosition();
            if(v > 0) {
                OtableCommentsFragment.access$showCommentToTop(otableCommentsFragment0, v - 1, true, 300L);
            }
            else {
                OtableCommentsFragment.access$getViewModel(otableCommentsFragment0).fetchCommentsWithReadUpToHereTargetId();
            }
        }
        else if(g0 instanceof f) {
            Result.box-impl(OtableCommentsFragment.access$getViewModel(otableCommentsFragment0).toFirstComment-d1pmJ48());
        }
        Map map0 = new a().tableId(String.valueOf(otableCommentsFragment0.requireTableId())).postId(otableCommentsFragment0.requirePostId(otableCommentsFragment0)).build();
        TiaraSectionKt.clickCode$default(otableCommentsFragment0.v, Layer.last_comment_move_btn, null, null, map0, 6, null);
        return L.INSTANCE;
    }
}

