package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel$requestNewPostNotice$1", f = "OcafeFavoriteViewModel.kt", i = {}, l = {0x88}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeFavoriteViewModel.requestNewPostNotice.1 extends SuspendLambda implements p {
    final FavoriteState $currentState;
    final boolean $notice;
    final long $tableId;
    int label;

    public OcafeFavoriteViewModel.requestNewPostNotice.1(OcafeFavoriteViewModel ocafeFavoriteViewModel0, boolean z, long v, FavoriteState favoriteState0, kotlin.coroutines.d d0) {
        OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
        this.$notice = z;
        this.$tableId = v;
        this.$currentState = favoriteState0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeFavoriteViewModel.requestNewPostNotice.1(OcafeFavoriteViewModel.this, this.$notice, this.$tableId, this.$currentState, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeFavoriteViewModel.requestNewPostNotice.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = this.$notice ? OcafeFavoriteViewModel.this.getAddOtableNewPostAlimUseCase().invoke(this.$tableId) : OcafeFavoriteViewModel.this.getDeleteOtableNewPostAlimUseCase().invoke(this.$tableId);
                h h1 = OcafeFavoriteViewModel.this.onSuccess(OcafeFavoriteViewModel.this.onError(h0, OcafeFavoriteViewModel.access$getErrorHandler$p(OcafeFavoriteViewModel.this)), new p(this.$tableId, OcafeFavoriteViewModel.this, null) {
                    final FavoriteState $currentState;
                    final long $tableId;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$currentState = favoriteState0;
                        this.$tableId = v;
                        OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.requestNewPostNotice.1.1(this.$currentState, this.$tableId, OcafeFavoriteViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.requestNewPostNotice.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                FavoriteState favoriteState0 = this.$currentState.afterToggleSubscribe();
                                TableFavoriteStateInfo tableFavoriteStateInfo0 = new TableFavoriteStateInfo(this.$tableId, favoriteState0);
                                OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getFavoriteStateChangedEvent(), tableFavoriteStateInfo0);
                                if(favoriteState0.isSubscribed()) {
                                    OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt((this.$currentState.isFavorite() ? Z0.OcafeActivity_toast_follow_to_listen : Z0.OcafeActivity_toast_not_follow_to_listen)));
                                    if(!SettingManager.isPushSetting() || !SettingManager.isPushOtableNewPost() || (NotificationController.INSTANCE.isGeneralChannelBlocked() || !NotificationController.INSTANCE.isNotificationEnabled())) {
                                        OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowSuggestTurnOnNotificationEvent(), L.INSTANCE);
                                    }
                                }
                                else {
                                    OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OcafeActivity_toast_listen_to_follow));
                                }
                                Qc.d d0 = OcafeFavoriteViewModel.this.getFavoriteStateEventBus();
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 1;
                                return d0.produceEvent(tableFavoriteStateInfo0, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                TableFavoriteStateInfo tableFavoriteStateInfo1 = (TableFavoriteStateInfo)this.L$1;
                                FavoriteState favoriteState1 = (FavoriteState)this.L$0;
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                });
                this.label = 1;
                return CafeAsyncStateFlow.collectWithState$default(OcafeFavoriteViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

