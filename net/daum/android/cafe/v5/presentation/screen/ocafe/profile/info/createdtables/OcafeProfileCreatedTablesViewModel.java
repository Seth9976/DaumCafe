package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables;

import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.CreatedTablesResponseModel;
import net.daum.android.cafe.v5.domain.usecase.user.i;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.CreatedTablesResponse.Companion;
import net.daum.android.cafe.v5.presentation.model.CreatedTablesResponse;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001A\u00020\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/createdtables/OcafeProfileCreatedTablesViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/createdtables/OcafeProfileCreatedTablesUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getOtableUserCreatedTables", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeMyCreatedTablesUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeMyCreatedTablesUseCase;)V", "getGetOtableUserCreatedTables", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeMyCreatedTablesUseCase;", "fetchCreatedTables", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCreatedTablesViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final i r;

    public OcafeProfileCreatedTablesViewModel(i i0) {
        A.checkNotNullParameter(i0, "getOtableUserCreatedTables");
        super(new d(null, 0, 3, null));
        this.r = i0;
    }

    public static final Object access$fetchCreatedTables$lambda$1$from(Companion createdTablesResponse$Companion0, CreatedTablesResponseModel createdTablesResponseModel0, kotlin.coroutines.d d0) {
        return createdTablesResponse$Companion0.from(createdTablesResponseModel0);
    }

    public final void fetchCreatedTables() {
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new e(this), 1, null), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((d)object0), ((CreatedTablesResponse)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(d d0, CreatedTablesResponse createdTablesResponse0, kotlin.coroutines.d d1) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.2 ocafeProfileCreatedTablesViewModel$fetchCreatedTables$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.2(d1);
                ocafeProfileCreatedTablesViewModel$fetchCreatedTables$20.L$0 = d0;
                ocafeProfileCreatedTablesViewModel$fetchCreatedTables$20.L$1 = createdTablesResponse0;
                return ocafeProfileCreatedTablesViewModel$fetchCreatedTables$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                d d0 = (d)this.L$0;
                CreatedTablesResponse createdTablesResponse0 = (CreatedTablesResponse)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return d.copy$default(d0, null, createdTablesResponse0.getTableCreateMaxCount(), 1, null);
            }
        }), new net.daum.android.cafe.v5.presentation.screen.home.composable.item.i(17));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.1(Object object0) {
                super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/CreatedTablesResponseModel;)Lnet/daum/android/cafe/v5/presentation/model/CreatedTablesResponse;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CreatedTablesResponseModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(CreatedTablesResponseModel createdTablesResponseModel0, kotlin.coroutines.d d0) {
                return OcafeProfileCreatedTablesViewModel.access$fetchCreatedTables$lambda$1$from(((Companion)this.receiver), createdTablesResponseModel0, d0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel$fetchCreatedTables$1$3", f = "OcafeProfileCreatedTablesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel.fetchCreatedTables.1.3)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return net.daum.android.cafe.v5.presentation.model.OcafeError.Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_PROFILE_NO_CREATED_TABLE, null, 2, null);
            }
        }

    }

    public final i getGetOtableUserCreatedTables() {
        return this.r;
    }
}

