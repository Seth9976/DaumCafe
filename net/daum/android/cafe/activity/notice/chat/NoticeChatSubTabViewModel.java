package net.daum.android.cafe.activity.notice.chat;

import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.U;
import net.daum.android.cafe.activity.notice.W;
import net.daum.android.cafe.activity.notice.chat.usecase.DeleteCafeChatUseCase;
import net.daum.android.cafe.activity.notice.chat.usecase.DeleteChatUseCase;
import net.daum.android.cafe.activity.notice.chat.usecase.a;
import net.daum.android.cafe.activity.notice.chat.usecase.b;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.ChatInfoType;
import net.daum.android.cafe.model.chat.ChatRoomPushInfo;
import net.daum.android.cafe.model.chat.LastMessageInfo;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000\u00A2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005:\u0001=B3\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\b\u0003\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u001C\u001A\u0004\u0018\u00010\u001D2\u0006\u0010\u001E\u001A\u00020\u001AH\u0002\u00A2\u0006\u0002\u0010\u001FJ\u000E\u0010 \u001A\u00020!2\u0006\u0010\u001E\u001A\u00020\u001AJ\u001E\u0010\"\u001A\u00020!2\u0006\u0010\u001E\u001A\u00020\u001A2\f\u0010#\u001A\b\u0012\u0004\u0012\u00020%0$H\u0002J\u001E\u0010&\u001A\u00020!2\u0006\u0010\u001E\u001A\u00020\u001A2\f\u0010#\u001A\b\u0012\u0004\u0012\u00020%0$H\u0002J\n\u0010\'\u001A\u0004\u0018\u00010\u0016H\u0002J\u001E\u0010(\u001A\u00020)2\u0016\u0010*\u001A\u0012\u0012\u0004\u0012\u00020%0+j\b\u0012\u0004\u0012\u00020%`,J\u000E\u0010-\u001A\u00020)2\u0006\u0010.\u001A\u00020%J\u000E\u0010/\u001A\u00020)2\u0006\u00100\u001A\u000201J\u000E\u00102\u001A\u00020)2\u0006\u00103\u001A\u000204J>\u00105\u001A\u00020!*\b\u0012\u0004\u0012\u00020%0$2\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\u0006\u0010:\u001A\u0002092\u0012\u0010;\u001A\u000E\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020!0<H\u0002R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001A\u00020\u001A8F\u00A2\u0006\u0006\u001A\u0004\b\u0019\u0010\u001B\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "getChatInfoUseCase", "Lnet/daum/android/cafe/activity/notice/chat/usecase/GetChatInfoUseCase;", "getCafeChatInfoUseCase", "Lnet/daum/android/cafe/activity/notice/chat/usecase/GetCafeChatInfoUseCase;", "deleteChatUseCase", "Lnet/daum/android/cafe/activity/notice/chat/usecase/DeleteChatUseCase;", "deleteCafeChatUseCase", "Lnet/daum/android/cafe/activity/notice/chat/usecase/DeleteCafeChatUseCase;", "selectedSubTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "<init>", "(Lnet/daum/android/cafe/activity/notice/chat/usecase/GetChatInfoUseCase;Lnet/daum/android/cafe/activity/notice/chat/usecase/GetCafeChatInfoUseCase;Lnet/daum/android/cafe/activity/notice/chat/usecase/DeleteChatUseCase;Lnet/daum/android/cafe/activity/notice/chat/usecase/DeleteCafeChatUseCase;Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;)V", "getSelectedSubTab", "()Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "noticeChatEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/notice/NoticeChatUIEvent;", "getNoticeChatEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "isUserChat", "", "()Z", "getPivotMsgId", "", "isReload", "(Z)Ljava/lang/Long;", "loadChatInfo", "", "getCafeChatInfo", "data", "", "Lnet/daum/android/cafe/model/chat/ChatInfo;", "getUserChatInfo", "getStateValue", "deleteChatInfo", "Lkotlinx/coroutines/Job;", "selectedList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "removeCafeChat", "chatInfo", "updatePushInfo", "chatRoomPushInfo", "Lnet/daum/android/cafe/model/chat/ChatRoomPushInfo;", "updateLastMsg", "lastMessageInfo", "Lnet/daum/android/cafe/model/chat/LastMessageInfo;", "findChatInfo", "type", "Lnet/daum/android/cafe/model/chat/ChatInfoType;", "grpid", "", "targetUserid", "action", "Lkotlin/Function1;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeChatSubTabViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final b r;
    public final a s;
    public final DeleteChatUseCase t;
    public final DeleteCafeChatUseCase u;
    public final MyNoticeChatSubTab v;
    public final t w;

    public NoticeChatSubTabViewModel(b b0, a a0, DeleteChatUseCase deleteChatUseCase0, DeleteCafeChatUseCase deleteCafeChatUseCase0, MyNoticeChatSubTab myNoticeChatSubTab0) {
        A.checkNotNullParameter(b0, "getChatInfoUseCase");
        A.checkNotNullParameter(a0, "getCafeChatInfoUseCase");
        A.checkNotNullParameter(deleteChatUseCase0, "deleteChatUseCase");
        A.checkNotNullParameter(deleteCafeChatUseCase0, "deleteCafeChatUseCase");
        A.checkNotNullParameter(myNoticeChatSubTab0, "selectedSubTab");
        super(null, 1, null);
        this.r = b0;
        this.s = a0;
        this.t = deleteChatUseCase0;
        this.u = deleteCafeChatUseCase0;
        this.v = myNoticeChatSubTab0;
        this.w = CafeFlow.Companion.stateFlow();
    }

    public NoticeChatSubTabViewModel(b b0, a a0, DeleteChatUseCase deleteChatUseCase0, DeleteCafeChatUseCase deleteCafeChatUseCase0, MyNoticeChatSubTab myNoticeChatSubTab0, int v, s s0) {
        if((v & 16) != 0) {
            myNoticeChatSubTab0 = MyNoticeChatSubTab.Chat;
        }
        this(b0, a0, deleteChatUseCase0, deleteCafeChatUseCase0, myNoticeChatSubTab0);
    }

    public static final void access$findChatInfo(NoticeChatSubTabViewModel noticeChatSubTabViewModel0, List list0, ChatInfoType chatInfoType0, String s, String s1, l l0) {
        List list2;
        W w0 = (W)((i)noticeChatSubTabViewModel0.w).getValue();
        if(w0 == null) {
            list2 = new ArrayList();
        }
        else {
            List list1 = w0.getChatInfoList();
            if(list1 == null) {
                list2 = new ArrayList();
            }
            else {
                list2 = s0.toMutableList(list1);
                if(list2 == null) {
                    list2 = new ArrayList();
                }
            }
        }
        for(Object object0: list2) {
            ChatInfo chatInfo0 = (ChatInfo)object0;
            if(!A.areEqual(s, chatInfo0.getGrpid()) || chatInfoType0 != chatInfo0.getType() || !A.areEqual(s1, chatInfo0.getTargetUserid())) {
                continue;
            }
            goto label_18;
        }
        object0 = null;
    label_18:
        if(((ChatInfo)object0) != null) {
            l0.invoke(((ChatInfo)object0));
        }
    }

    public static final W access$getStateValue(NoticeChatSubTabViewModel noticeChatSubTabViewModel0) {
        return (W)((i)noticeChatSubTabViewModel0.w).getValue();
    }

    public final Long b(boolean z) {
        W w0 = (W)((i)this.w).getValue();
        if(w0 != null) {
            if(z) {
                w0 = null;
            }
            if(w0 != null) {
                List list0 = w0.getChatInfoList();
                if(list0 != null) {
                    ChatInfo chatInfo0 = (ChatInfo)s0.lastOrNull(list0);
                    return chatInfo0 == null ? null : chatInfo0.getLastMsgid();
                }
            }
        }
        return null;
    }

    public final N0 deleteChatInfo(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "selectedList");
        return CafeStateViewModel.launch$default(this, null, new p(arrayList0, null) {
            final ArrayList $selectedList;
            Object L$0;
            Object L$1;
            int label;

            {
                NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
                this.$selectedList = arrayList0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.deleteChatInfo.1(NoticeChatSubTabViewModel.this, this.$selectedList, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.deleteChatInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list3;
                List list2;
                List list5;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        W w0 = NoticeChatSubTabViewModel.access$getStateValue(NoticeChatSubTabViewModel.this);
                        if(w0 == null) {
                            list5 = new ArrayList();
                        }
                        else {
                            List list4 = w0.getChatInfoList();
                            if(list4 == null) {
                                list5 = new ArrayList();
                            }
                            else {
                                list5 = s0.toMutableList(list4);
                                if(list5 == null) {
                                    list5 = new ArrayList();
                                }
                            }
                        }
                        net.daum.android.cafe.activity.notice.V v0 = new net.daum.android.cafe.activity.notice.V(new Loading(O7.a.boxBoolean(true)), list5, false, 4, null);
                        this.L$0 = list5;
                        this.label = 1;
                        if(NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1) {
                            return object1;
                        }
                        list2 = list5;
                    label_36:
                        if(NoticeChatSubTabViewModel.this.isUserChat()) {
                            this.L$0 = list2;
                            this.label = 2;
                            object0 = NoticeChatSubTabViewModel.this.t.invoke(this.$selectedList, this);
                            if(object0 == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.L$0 = list2;
                            this.label = 3;
                            object0 = NoticeChatSubTabViewModel.this.u.invoke(this.$selectedList, this);
                            if(object0 == object1) {
                                return object1;
                            }
                        }
                        list3 = s0.filterNotNull(((Iterable)object0));
                        break;
                    }
                    case 1: {
                        list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_36;
                    }
                    case 2: {
                        list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        list3 = s0.filterNotNull(((Iterable)object0));
                        break;
                    }
                    case 3: {
                        list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        list3 = s0.filterNotNull(((Iterable)object0));
                        break;
                    }
                    case 4: {
                        List list0 = (List)this.L$1;
                        List list1 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                list2.removeAll(list3);
                U u0 = new U(list3.size(), list2);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 4;
                return NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), u0, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final t getNoticeChatEvent() {
        return this.w;
    }

    public final MyNoticeChatSubTab getSelectedSubTab() {
        return this.v;
    }

    public final boolean isUserChat() {
        return this.v.isUserChat();
    }

    public final void loadChatInfo(boolean z) {
        List list0;
        if(z) {
            list0 = h0.emptyList();
        }
        else {
            W w0 = (W)((i)this.w).getValue();
            if(w0 == null) {
                list0 = h0.emptyList();
            }
            else {
                list0 = w0.getChatInfoList();
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
            }
        }
        boolean z1 = z || list0.isEmpty();
        if(this.isUserChat()) {
            Long long0 = this.b(z1);
            CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.onError(this.onStart(this.r.invoke(long0), new NoticeChatSubTabViewModel.getUserChatInfo.1(this, z1, list0, null)), new NoticeChatSubTabViewModel.getUserChatInfo.2(this, null)), new NoticeChatSubTabViewModel.getUserChatInfo.3(z1, this, list0, null)), null, 1, null);
            return;
        }
        Long long1 = this.b(z1);
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.onError(this.onStart(this.s.invoke(long1), new NoticeChatSubTabViewModel.getCafeChatInfo.1(this, z1, list0, null)), new NoticeChatSubTabViewModel.getCafeChatInfo.2(this, null)), new NoticeChatSubTabViewModel.getCafeChatInfo.3(z1, this, list0, null)), null, 1, null);
    }

    public final N0 removeCafeChat(ChatInfo chatInfo0) {
        A.checkNotNullParameter(chatInfo0, "chatInfo");
        return CafeStateViewModel.launch$default(this, null, new p(chatInfo0, null) {
            final ChatInfo $chatInfo;
            Object L$0;
            int label;

            {
                NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
                this.$chatInfo = chatInfo0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.removeCafeChat.1(NoticeChatSubTabViewModel.this, this.$chatInfo, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.removeCafeChat.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        W w0 = NoticeChatSubTabViewModel.access$getStateValue(NoticeChatSubTabViewModel.this);
                        if(w0 == null) {
                            list1 = new ArrayList();
                        }
                        else {
                            List list0 = w0.getChatInfoList();
                            if(list0 == null) {
                                list1 = new ArrayList();
                            }
                            else {
                                list1 = s0.toMutableList(list0);
                                if(list1 == null) {
                                    list1 = new ArrayList();
                                }
                            }
                        }
                        ChatInfoType chatInfoType0 = this.$chatInfo.getType();
                        A.checkNotNullExpressionValue(chatInfoType0, "getType(...)");
                        String s = this.$chatInfo.getGrpid();
                        A.checkNotNullExpressionValue(s, "getGrpid(...)");
                        String s1 = this.$chatInfo.getTargetUserid();
                        A.checkNotNullExpressionValue(s1, "getTargetUserid(...)");
                        net.daum.android.cafe.activity.notice.chat.d d0 = new net.daum.android.cafe.activity.notice.chat.d(list1, 1);
                        NoticeChatSubTabViewModel.access$findChatInfo(NoticeChatSubTabViewModel.this, list1, chatInfoType0, s, s1, d0);
                        net.daum.android.cafe.activity.notice.V v0 = new net.daum.android.cafe.activity.notice.V(new Success(O7.a.boxBoolean(true)), list1, false, 4, null);
                        this.L$0 = null;
                        this.label = 1;
                        return NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        List list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(List list0, ChatInfo chatInfo0) {
                list0.remove(chatInfo0);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateLastMsg(LastMessageInfo lastMessageInfo0) {
        A.checkNotNullParameter(lastMessageInfo0, "lastMessageInfo");
        return CafeStateViewModel.launch$default(this, null, new p(lastMessageInfo0, null) {
            final LastMessageInfo $lastMessageInfo;
            Object L$0;
            Object L$1;
            int label;

            {
                NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
                this.$lastMessageInfo = lastMessageInfo0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updateLastMsg.1(NoticeChatSubTabViewModel.this, this.$lastMessageInfo, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updateLastMsg.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        W w0 = NoticeChatSubTabViewModel.access$getStateValue(NoticeChatSubTabViewModel.this);
                        if(w0 == null) {
                            list0 = h0.emptyList();
                        }
                        else {
                            list0 = w0.getChatInfoList();
                            if(list0 == null) {
                                list0 = h0.emptyList();
                            }
                        }
                        ChatInfoType chatInfoType0 = this.$lastMessageInfo.getType();
                        A.checkNotNullExpressionValue(chatInfoType0, "getType(...)");
                        String s = this.$lastMessageInfo.getGrpid();
                        A.checkNotNullExpressionValue(s, "getGrpid(...)");
                        String s1 = this.$lastMessageInfo.getTargetUserid();
                        A.checkNotNullExpressionValue(s1, "getTargetUserid(...)");
                        net.daum.android.cafe.activity.notice.chat.d d0 = new net.daum.android.cafe.activity.notice.chat.d(this.$lastMessageInfo, 2);
                        NoticeChatSubTabViewModel.access$findChatInfo(NoticeChatSubTabViewModel.this, list0, chatInfoType0, s, s1, d0);
                        Comparator comparator0 = Comparator.nullsLast(new net.daum.android.cafe.activity.notice.chat.t());
                        A.checkNotNullExpressionValue(comparator0, "nullsLast(...)");
                        List list1 = s0.sortedWith(list0, comparator0);
                        net.daum.android.cafe.activity.notice.V v0 = new net.daum.android.cafe.activity.notice.V(new Success(O7.a.boxBoolean(true)), list1, false, 4, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        List list2 = (List)this.L$1;
                        List list3 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(LastMessageInfo lastMessageInfo0, ChatInfo chatInfo0) {
                chatInfo0.updateLastMsgid(lastMessageInfo0.getLastMsgid());
                chatInfo0.updateLastMsg(lastMessageInfo0.getLastMessage());
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updatePushInfo(ChatRoomPushInfo chatRoomPushInfo0) {
        A.checkNotNullParameter(chatRoomPushInfo0, "chatRoomPushInfo");
        return CafeStateViewModel.launch$default(this, null, new p(chatRoomPushInfo0, null) {
            final ChatRoomPushInfo $chatRoomPushInfo;
            Object L$0;
            int label;

            {
                NoticeChatSubTabViewModel.this = noticeChatSubTabViewModel0;
                this.$chatRoomPushInfo = chatRoomPushInfo0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updatePushInfo.1(NoticeChatSubTabViewModel.this, this.$chatRoomPushInfo, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel.updatePushInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        W w0 = NoticeChatSubTabViewModel.access$getStateValue(NoticeChatSubTabViewModel.this);
                        if(w0 == null) {
                            list0 = h0.emptyList();
                        }
                        else {
                            list0 = w0.getChatInfoList();
                            if(list0 == null) {
                                list0 = h0.emptyList();
                            }
                        }
                        ChatInfoType chatInfoType0 = this.$chatRoomPushInfo.getType();
                        A.checkNotNullExpressionValue(chatInfoType0, "getType(...)");
                        String s = this.$chatRoomPushInfo.getGrpid();
                        A.checkNotNullExpressionValue(s, "getGrpid(...)");
                        String s1 = this.$chatRoomPushInfo.getTargetUserid();
                        A.checkNotNullExpressionValue(s1, "getTargetUserid(...)");
                        net.daum.android.cafe.activity.notice.chat.d d0 = new net.daum.android.cafe.activity.notice.chat.d(this.$chatRoomPushInfo, 3);
                        NoticeChatSubTabViewModel.access$findChatInfo(NoticeChatSubTabViewModel.this, list0, chatInfoType0, s, s1, d0);
                        net.daum.android.cafe.activity.notice.V v0 = new net.daum.android.cafe.activity.notice.V(new Success(O7.a.boxBoolean(true)), list0, false, 4, null);
                        this.L$0 = null;
                        this.label = 1;
                        return NoticeChatSubTabViewModel.this.emit(NoticeChatSubTabViewModel.this.getNoticeChatEvent(), v0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        List list1 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(ChatRoomPushInfo chatRoomPushInfo0, ChatInfo chatInfo0) {
                chatInfo0.setPushyn(chatRoomPushInfo0.isPushOff());
                chatInfo0.setBlockUser(chatRoomPushInfo0.isBlock());
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

