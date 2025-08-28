package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import O7.d;
import Tc.b;
import Tc.c;
import U7.l;
import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.JoinedTableModel;
import net.daum.android.cafe.v5.domain.model.JoinedTablesModel;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.domain.usecase.e;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000E\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getOtableProfileJoinedTables", "Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileJoinedTablesUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileJoinedTablesUseCase;)V", "getGetOtableProfileJoinedTables", "()Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileJoinedTablesUseCase;", "fetchJoinedTables", "", "profileLookup", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileJoinedTablesViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final e r;

    public OcafeProfileJoinedTablesViewModel(e e0) {
        A.checkNotNullParameter(e0, "getOtableProfileJoinedTables");
        super(new f(null, 1, null));
        this.r = e0;
    }

    public final void fetchJoinedTables(OcafeProfileLookupModel ocafeProfileLookupModel0) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "profileLookup");
        this.launchInScopeWithState(CafeStateStoreFlow.stateValueFlow$default(this, null, new g(this, ocafeProfileLookupModel0), 1, null), new i(19));

        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel$fetchJoinedTables$1$1", f = "OcafeProfileJoinedTablesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafeItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTable;", "it", "Lnet/daum/android/cafe/v5/domain/model/JoinedTablesModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1 extends SuspendLambda implements p {
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1(kotlin.coroutines.d d0) {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((JoinedTablesModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(JoinedTablesModel joinedTablesModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.1)this.create(joinedTablesModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                JoinedTablesModel joinedTablesModel0 = (JoinedTablesModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                b b0 = c.Companion;
                Iterable iterable0 = joinedTablesModel0.getJoinedTables();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.b b1 = net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c.Companion;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object1: iterable0) {
                    arrayList0.add(b1.from(((JoinedTableModel)object1)));
                }
                return b0.from(arrayList0);
            }
        }


        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel$fetchJoinedTables$1$3", f = "OcafeProfileJoinedTablesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel.fetchJoinedTables.1.3)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_PROFILE_NO_JOINED_TABLE, null, 2, null);
            }
        }

    }

    public final e getGetOtableProfileJoinedTables() {
        return this.r;
    }
}

