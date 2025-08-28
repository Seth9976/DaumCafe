package net.daum.android.cafe.activity.notice.chat;

import Ba.a;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.notice.U;
import net.daum.android.cafe.activity.notice.W;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabFragment$initObserve$1", f = "NoticeChatSubTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/activity/notice/NoticeChatUIEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeChatSubTabFragment.initObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public NoticeChatSubTabFragment.initObserve.1(NoticeChatSubTabFragment noticeChatSubTabFragment0, kotlin.coroutines.d d0) {
        NoticeChatSubTabFragment.this = noticeChatSubTabFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeChatSubTabFragment.initObserve.1(NoticeChatSubTabFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((W)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(W w0, kotlin.coroutines.d d0) {
        return ((NoticeChatSubTabFragment.initObserve.1)this.create(w0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        W w0 = (W)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        a a0 = null;
        if(w0 instanceof U) {
            int v = ((U)w0).getRemovedCount();
            NoticeChatSubTabFragment.access$showToastForDeleted(NoticeChatSubTabFragment.this, v);
            NoticeChatSubTabFragment.access$renderSuccessData(NoticeChatSubTabFragment.this, w0);
            NoticeChatSubTabFragment.access$processAfterCompletion(NoticeChatSubTabFragment.this);
            NoticeChatSubTabFragment noticeChatSubTabFragment0 = NoticeChatSubTabFragment.this;
            a a1 = NoticeChatSubTabFragment.access$getAdapter$p(noticeChatSubTabFragment0);
            if(a1 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            else {
                a0 = a1;
            }
            NoticeChatSubTabFragment.access$postBottomDeletedButtonEnabled(noticeChatSubTabFragment0, a0.changeDeleteButtonStatus());
            NoticeChatSubTabFragment.access$getParentViewModel(NoticeChatSubTabFragment.this).loadUnReadCount();
            return L.INSTANCE;
        }
        if(w0 != null) {
            a0 = w0.getState();
        }
        if(a0 instanceof Success) {
            if(w0.getChangedData()) {
                NoticeChatSubTabFragment.access$renderSuccessData(NoticeChatSubTabFragment.this, w0);
            }
            NoticeChatSubTabFragment.access$processAfterCompletion(NoticeChatSubTabFragment.this);
            return L.INSTANCE;
        }
        if(a0 instanceof Error) {
            ErrorLayoutType errorLayoutType0 = CafeAsyncStateKt.errorLayoutIfShowing(w0.getState());
            if(errorLayoutType0 != null) {
                NoticeChatSubTabFragment.this.showErrorLayout(errorLayoutType0);
            }
            NoticeChatSubTabFragment.access$processAfterCompletion(NoticeChatSubTabFragment.this);
        }
        return L.INSTANCE;
    }
}

