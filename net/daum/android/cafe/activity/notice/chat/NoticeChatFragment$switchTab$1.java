package net.daum.android.cafe.activity.notice.chat;

import Ib.p0;
import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;

@d(c = "net.daum.android.cafe.activity.notice.chat.NoticeChatFragment$switchTab$1", f = "NoticeChatFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeChatFragment.switchTab.1 extends SuspendLambda implements l {
    final MyNoticeChatSubTab $tab;
    int label;

    public NoticeChatFragment.switchTab.1(NoticeChatFragment noticeChatFragment0, MyNoticeChatSubTab myNoticeChatSubTab0, kotlin.coroutines.d d0) {
        NoticeChatFragment.this = noticeChatFragment0;
        this.$tab = myNoticeChatSubTab0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new NoticeChatFragment.switchTab.1(NoticeChatFragment.this, this.$tab, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((NoticeChatFragment.switchTab.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        NoticeChatFragment.access$getSwipeInteractionTouchEvent$p(NoticeChatFragment.this).initValue();
        NoticeChatFragment.access$getViewModel(NoticeChatFragment.this).setLastAccessTime(this.$tab);
        MyNoticeChatSubTab myNoticeChatSubTab0 = NoticeChatFragment.access$getViewModel(NoticeChatFragment.this).getSubTab();
        if(this.$tab != myNoticeChatSubTab0 || NoticeChatFragment.access$getBinding(NoticeChatFragment.this).viewPager.getCurrentItem() != this.$tab.ordinal()) {
            NoticeChatFragment.access$getViewModel(NoticeChatFragment.this).setSubTab(this.$tab);
            p0 p00 = NoticeChatFragment.access$getBinding(NoticeChatFragment.this);
            g g0 = new g(NoticeChatFragment.this, this.$tab);
            p00.viewPager.post(g0);
        }
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(NoticeChatFragment noticeChatFragment0, MyNoticeChatSubTab myNoticeChatSubTab0) {
        NoticeChatFragment.access$getBinding(noticeChatFragment0).viewPager.setCurrentItem(myNoticeChatSubTab0.ordinal(), false);
    }
}

