package net.daum.android.cafe.activity.notice.chat;

import O7.d;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.notice.V;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;

@d(c = "net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel$getCafeChatInfo$1", f = "NoticeChatSubTabViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeChatSubTabViewModel.getCafeChatInfo.1 extends SuspendLambda implements l {
    final List $data;
    final boolean $isReload;
    int label;

    public NoticeChatSubTabViewModel.getCafeChatInfo.1(NoticeChatSubTabViewModel noticeChatSubTabViewModel0, boolean z, List list0, kotlin.coroutines.d d0) {
        NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
        this.$isReload = z;
        this.$data = list0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new NoticeChatSubTabViewModel.getCafeChatInfo.1(NoticeChatSubTabViewModel.this, this.$isReload, this.$data, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((NoticeChatSubTabViewModel.getCafeChatInfo.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = new V(new Loading(O7.a.boxBoolean(this.$isReload)), this.$data, false, 4, null);
                this.label = 1;
                return NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

