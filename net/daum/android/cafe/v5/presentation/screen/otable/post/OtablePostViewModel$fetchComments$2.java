package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Mc.e;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.WebViewCommentsModel;
import net.daum.android.cafe.v5.domain.usecase.block.b;
import net.daum.android.cafe.v5.presentation.base.t;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel$fetchComments$2", f = "OtablePostViewModel.kt", i = {0, 1, 2}, l = {0xE0, 0xE0, 0xE3}, m = "invokeSuspend", n = {"result", "result", "result"}, s = {"L$0", "L$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "result", "Lnet/daum/android/cafe/v5/domain/model/WebViewCommentsModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostViewModel.fetchComments.2 extends SuspendLambda implements p {
    final String $focusRequestedCommentId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public OtablePostViewModel.fetchComments.2(OtablePostViewModel otablePostViewModel0, String s, kotlin.coroutines.d d0) {
        OtablePostViewModel.this = otablePostViewModel0;
        this.$focusRequestedCommentId = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostViewModel.fetchComments.2(OtablePostViewModel.this, this.$focusRequestedCommentId, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((WebViewCommentsModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(WebViewCommentsModel webViewCommentsModel0, kotlin.coroutines.d d0) {
        return ((OtablePostViewModel.fetchComments.2)this.create(webViewCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        WebViewCommentsModel webViewCommentsModel1;
        R0 r01;
        t t0;
        OtablePostViewModel otablePostViewModel0;
        WebViewCommentsModel webViewCommentsModel0 = (WebViewCommentsModel)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                otablePostViewModel0 = OtablePostViewModel.this;
                t0 = otablePostViewModel0.getCommentsFlow();
                R0 r00 = S0.Companion;
                this.L$0 = webViewCommentsModel0;
                this.L$1 = otablePostViewModel0;
                this.L$2 = t0;
                this.L$3 = r00;
                this.L$4 = webViewCommentsModel0;
                this.label = 1;
                Object object2 = OtablePostViewModel.access$getCheckBlockedProfileUseCase$p(OtablePostViewModel.this).prepare(this);
                if(object2 == object1) {
                    return object1;
                }
                r01 = r00;
                object0 = object2;
                webViewCommentsModel1 = webViewCommentsModel0;
                goto label_28;
            }
            case 1: {
                webViewCommentsModel1 = (WebViewCommentsModel)this.L$4;
                r01 = (R0)this.L$3;
                t0 = (t)this.L$2;
                otablePostViewModel0 = (OtablePostViewModel)this.L$1;
                r.throwOnFailure(object0);
            label_28:
                S0 s00 = r01.from(webViewCommentsModel1, ((b)object0));
                s00.setFocusRequestedCommentId(this.$focusRequestedCommentId);
                this.L$0 = webViewCommentsModel0;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                if(otablePostViewModel0.emit(t0, s00, this) == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        e e0 = new e(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), webViewCommentsModel0.getCommentsTotalCount());
        this.L$0 = null;
        this.label = 3;
        return OtablePostViewModel.access$getPostUpdateEventBus$p(OtablePostViewModel.this).produceEvent(e0, this) == object1 ? object1 : L.INSTANCE;
    }
}

