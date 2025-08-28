package net.daum.android.cafe.activity.notice.chat;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.notice.V;
import net.daum.android.cafe.model.chat.CafeChatInfoList;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel$getCafeChatInfo$3", f = "NoticeChatSubTabViewModel.kt", i = {0, 1, 2}, l = {66, 68, 71}, m = "invokeSuspend", n = {"it", "it", "it"}, s = {"L$0", "L$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/chat/CafeChatInfoList;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeChatSubTabViewModel.getCafeChatInfo.3 extends SuspendLambda implements p {
    final List $data;
    final boolean $isReload;
    Object L$0;
    int label;

    public NoticeChatSubTabViewModel.getCafeChatInfo.3(boolean z, NoticeChatSubTabViewModel noticeChatSubTabViewModel0, List list0, kotlin.coroutines.d d0) {
        this.$isReload = z;
        NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
        this.$data = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeChatSubTabViewModel.getCafeChatInfo.3(this.$isReload, NoticeChatSubTabViewModel.this, this.$data, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafeChatInfoList)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafeChatInfoList cafeChatInfoList0, kotlin.coroutines.d d0) {
        return ((NoticeChatSubTabViewModel.getCafeChatInfo.3)this.create(cafeChatInfoList0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeChatInfoList cafeChatInfoList0 = (CafeChatInfoList)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!cafeChatInfoList0.getCafeChatInfoList().isEmpty()) {
                    Success cafeAsyncState$Success0 = new Success(O7.a.boxBoolean(this.$isReload));
                    List list0 = cafeChatInfoList0.getCafeChatInfoList();
                    A.checkNotNullExpressionValue(list0, "getCafeChatInfoList(...)");
                    V v2 = new V(cafeAsyncState$Success0, s0.plus(this.$data, list0), false, 4, null);
                    this.L$0 = null;
                    this.label = 3;
                    if(NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v2, this) == object1) {
                        return object1;
                    }
                }
                else if(this.$isReload) {
                    V v0 = new V(new Error(Companion.error$default(OcafeError.Companion, ErrorLayoutType.EMPTY_NOTICE_CHAT, null, 2, null), null, false, 6, null), null, false, 6, null);
                    this.L$0 = null;
                    this.label = 1;
                    if(NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1) {
                        return object1;
                    }
                }
                else {
                    V v1 = new V(new Success(O7.a.boxBoolean(this.$isReload)), this.$data, false);
                    this.L$0 = null;
                    this.label = 2;
                    if(NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v1, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
            case 1: 
            case 2: 
            case 3: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

