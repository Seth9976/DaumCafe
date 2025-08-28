package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import O7.a;
import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel$fetchCommentCount$2", f = "OcafeProfileCommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/OcafeProfileCommentUiState;", "state", "data", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCommentsViewModel.fetchCommentCount.2 extends SuspendLambda implements q {
    int I$0;
    Object L$0;
    int label;

    public OcafeProfileCommentsViewModel.fetchCommentCount.2(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((j)object0), ((Number)object1).intValue(), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(j j0, int v, kotlin.coroutines.d d0) {
        OcafeProfileCommentsViewModel.fetchCommentCount.2 ocafeProfileCommentsViewModel$fetchCommentCount$20 = new OcafeProfileCommentsViewModel.fetchCommentCount.2(d0);
        ocafeProfileCommentsViewModel$fetchCommentCount$20.L$0 = j0;
        ocafeProfileCommentsViewModel$fetchCommentCount$20.I$0 = v;
        return ocafeProfileCommentsViewModel$fetchCommentCount$20.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        j j0 = (j)this.L$0;
        int v = this.I$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        return j.copy$default(j0, a.boxInt(v), null, 2, null);
    }
}

