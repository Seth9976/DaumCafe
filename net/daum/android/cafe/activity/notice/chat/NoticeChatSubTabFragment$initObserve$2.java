package net.daum.android.cafe.activity.notice.chat;

import I9.a;
import I9.b;
import I9.c;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabFragment$initObserve$2", f = "NoticeChatSubTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/activity/chat/ChatEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeChatSubTabFragment.initObserve.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public NoticeChatSubTabFragment.initObserve.2(NoticeChatSubTabFragment noticeChatSubTabFragment0, kotlin.coroutines.d d0) {
        NoticeChatSubTabFragment.this = noticeChatSubTabFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeChatSubTabFragment.initObserve.2(NoticeChatSubTabFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(I9.d d0, kotlin.coroutines.d d1) {
        return ((NoticeChatSubTabFragment.initObserve.2)this.create(d0, d1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((I9.d)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        I9.d d0 = (I9.d)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(d0 instanceof c) {
            NoticeChatSubTabFragment.access$getViewModel(NoticeChatSubTabFragment.this).updatePushInfo(((c)d0).getPushInfo());
            return L.INSTANCE;
        }
        if(d0 instanceof a) {
            NoticeChatSubTabFragment.access$getViewModel(NoticeChatSubTabFragment.this).removeCafeChat(((a)d0).getChatInfo());
            return L.INSTANCE;
        }
        if(!(d0 instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        NoticeChatSubTabFragment.access$getViewModel(NoticeChatSubTabFragment.this).updateLastMsg(((b)d0).getLastMessageInfo());
        return L.INSTANCE;
    }
}

