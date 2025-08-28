package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.model.EmptyModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel$requestFavorite$2", f = "OcafeFavoriteViewModel.kt", i = {0, 0, 1, 1}, l = {100, 107}, m = "invokeSuspend", n = {"state", "resultFavoriteInfo", "state", "resultFavoriteInfo"}, s = {"L$0", "L$1", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/EmptyModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeFavoriteViewModel.requestFavorite.2 extends SuspendLambda implements p {
    final FavoriteState $currentState;
    final boolean $ignoreSuggestNotice;
    final long $tableId;
    Object L$0;
    Object L$1;
    int label;

    public OcafeFavoriteViewModel.requestFavorite.2(FavoriteState favoriteState0, long v, OcafeFavoriteViewModel ocafeFavoriteViewModel0, boolean z, kotlin.coroutines.d d0) {
        this.$currentState = favoriteState0;
        this.$tableId = v;
        OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
        this.$ignoreSuggestNotice = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeFavoriteViewModel.requestFavorite.2(this.$currentState, this.$tableId, OcafeFavoriteViewModel.this, this.$ignoreSuggestNotice, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
        return ((OcafeFavoriteViewModel.requestFavorite.2)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        TableFavoriteStateInfo tableFavoriteStateInfo1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                FavoriteState favoriteState1 = this.$currentState.afterToggleFavorite();
                tableFavoriteStateInfo1 = new TableFavoriteStateInfo(this.$tableId, favoriteState1);
                OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getFavoriteStateChangedEvent(), tableFavoriteStateInfo1);
                if(favoriteState1.isFavorite()) {
                    if(this.$ignoreSuggestNotice) {
                        OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OcafeActivity_toast_not_follow_to_follow));
                    }
                    else {
                        OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowSuggestNewPostNoticeDialogEvent(), tableFavoriteStateInfo1);
                    }
                    this.L$0 = null;
                    this.L$1 = tableFavoriteStateInfo1;
                    this.label = 1;
                    if(OcafeFavoriteViewModel.access$getOcafeFavoriteGuideRepository$p(OcafeFavoriteViewModel.this).clearFavoriteGuidePopup(this.$tableId, this) == object1) {
                        return object1;
                    }
                    OcafeFavoriteViewModel.this.getGetFavoriteTableListUseCase().increaseFavoriteCount();
                }
                else {
                    OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OcafeActivity_toast_follow_to_not_follow));
                    OcafeFavoriteViewModel.this.getGetFavoriteTableListUseCase().decreaseFavoriteCount();
                }
                break;
            }
            case 1: {
                tableFavoriteStateInfo1 = (TableFavoriteStateInfo)this.L$1;
                FavoriteState favoriteState2 = (FavoriteState)this.L$0;
                r.throwOnFailure(object0);
                OcafeFavoriteViewModel.this.getGetFavoriteTableListUseCase().increaseFavoriteCount();
                break;
            }
            case 2: {
                TableFavoriteStateInfo tableFavoriteStateInfo0 = (TableFavoriteStateInfo)this.L$1;
                FavoriteState favoriteState0 = (FavoriteState)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Qc.d d0 = OcafeFavoriteViewModel.this.getFavoriteStateEventBus();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        return d0.produceEvent(tableFavoriteStateInfo1, this) == object1 ? object1 : L.INSTANCE;
    }
}

