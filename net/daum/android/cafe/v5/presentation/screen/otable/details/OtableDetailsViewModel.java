package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Kc.c;
import Kc.e;
import Kc.j;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OtableDetailsModel;
import net.daum.android.cafe.v5.domain.model.OtableIdModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.Otable;
import net.daum.android.cafe.v5.presentation.model.OtableDetails;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserTableSettings;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u000289B;\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\b\u0001\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010-\u001A\u00020.J\u000E\u0010/\u001A\u00020.2\u0006\u00100\u001A\u00020\u0015J\b\u00101\u001A\u000202H\u0002J\u0006\u00103\u001A\u000202J\u0006\u00104\u001A\u000202J\u000E\u00105\u001A\u00020.2\u0006\u00106\u001A\u000207R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001A\u00020\u00198F\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001BR\u0013\u0010\u001C\u001A\u0004\u0018\u00010\u001D8F\u00A2\u0006\u0006\u001A\u0004\b\u001E\u0010\u001FR\u0019\u0010 \u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u001D0\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0017R\u0011\u0010\"\u001A\u00020\u00158F\u00A2\u0006\u0006\u001A\u0004\b#\u0010$R\u0017\u0010%\u001A\b\u0012\u0004\u0012\u00020\'0&\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0017\u0010*\u001A\b\u0012\u0004\u0012\u00020+0\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010\u0017\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getOtableDetailsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableDetailsUseCase;", "modifyOtableTypeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/ModifyOtableTypeUseCase;", "closeOtableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/CloseOtableUseCase;", "otableEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "tableId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableDetailsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/ModifyOtableTypeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/CloseOtableUseCase;Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;J)V", "favoriteStateLiveData", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getFavoriteStateLiveData", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "table", "Lnet/daum/android/cafe/v5/presentation/model/Otable;", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/Otable;", "otableDetails", "Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;", "getOtableDetails", "()Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;", "otableDetailsFlow", "getOtableDetailsFlow", "favoriteState", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "reportEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/report/OcafeReportData;", "getReportEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "bottomInfoType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel$BottomInfoType;", "getBottomInfoType", "fetchOtableDetails", "Lkotlinx/coroutines/Job;", "onFavoriteStateChanged", "resultState", "updateBottomInfoType", "", "reportThisTable", "close", "changeTableType", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "BottomInfoType", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableDetailsViewModel extends CafeStateViewModel {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel$BottomInfoType;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSE_INFO", "REPORT_INFO", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BottomInfoType extends Enum {
        private static final a $ENTRIES;
        private static final BottomInfoType[] $VALUES;
        public static final enum BottomInfoType CLOSE_INFO;
        public static final enum BottomInfoType REPORT_INFO;

        private static final BottomInfoType[] $values() [...] // Inlined contents

        static {
            BottomInfoType.CLOSE_INFO = new BottomInfoType("CLOSE_INFO", 0);
            BottomInfoType.REPORT_INFO = new BottomInfoType("REPORT_INFO", 1);
            BottomInfoType[] arr_otableDetailsViewModel$BottomInfoType = {BottomInfoType.CLOSE_INFO, BottomInfoType.REPORT_INFO};
            BottomInfoType.$VALUES = arr_otableDetailsViewModel$BottomInfoType;
            A.checkNotNullParameter(arr_otableDetailsViewModel$BottomInfoType, "entries");
            BottomInfoType.$ENTRIES = new EnumEntriesList(arr_otableDetailsViewModel$BottomInfoType);
        }

        private BottomInfoType(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return BottomInfoType.$ENTRIES;
        }

        public static BottomInfoType valueOf(String s) {
            return (BottomInfoType)Enum.valueOf(BottomInfoType.class, s);
        }

        public static BottomInfoType[] values() {
            return (BottomInfoType[])BottomInfoType.$VALUES.clone();
        }
    }

    public static final int $stable = 8;
    public final t A;
    public final e r;
    public final j s;
    public final c t;
    public final Qc.c u;
    public final OcafeUserStatusController v;
    public final long w;
    public final t x;
    public final t y;
    public final r z;

    public OtableDetailsViewModel(e e0, j j0, c c0, Qc.c c1, OcafeUserStatusController ocafeUserStatusController0, long v) {
        A.checkNotNullParameter(e0, "getOtableDetailsUseCase");
        A.checkNotNullParameter(j0, "modifyOtableTypeUseCase");
        A.checkNotNullParameter(c0, "closeOtableUseCase");
        A.checkNotNullParameter(c1, "otableEventBus");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super(null, 1, null);
        this.r = e0;
        this.s = j0;
        this.t = c0;
        this.u = c1;
        this.v = ocafeUserStatusController0;
        this.w = v;
        this.x = CafeFlow.Companion.stateFlow(None.INSTANCE);
        this.y = CafeFlow.Companion.stateFlow();
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = CafeFlow.Companion.stateFlow(BottomInfoType.REPORT_INFO);
    }

    public static final void access$updateBottomInfoType(OtableDetailsViewModel otableDetailsViewModel0) {
        boolean z1;
        otableDetailsViewModel0.getClass();
        boolean z = LoginFacade.INSTANCE.isLoggedIn();
        OtableDetails otableDetails0 = otableDetailsViewModel0.getOtableDetails();
        if(otableDetails0 == null) {
            z1 = false;
        }
        else {
            UserTableSettings userTableSettings0 = otableDetails0.getUserTableSettings();
            z1 = userTableSettings0 == null ? false : userTableSettings0.isCreator();
        }
        otableDetailsViewModel0.tryEmit(otableDetailsViewModel0.A, (!z1 || !z ? BottomInfoType.REPORT_INFO : BottomInfoType.CLOSE_INFO));
    }

    public final N0 changeTableType(TableType tableType0) {
        A.checkNotNullParameter(tableType0, "tableType");
        return CafeStateViewModel.launch$default(this, null, new p(tableType0, null) {
            final TableType $tableType;
            int label;

            {
                OtableDetailsViewModel.this = otableDetailsViewModel0;
                this.$tableType = tableType0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.changeTableType.1(OtableDetailsViewModel.this, this.$tableType, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.changeTableType.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(OtableDetailsViewModel.this.getTable().getTableType() != this.$tableType) {
                            h h0 = OtableDetailsViewModel.this.s.invoke(OtableDetailsViewModel.this.w, this.$tableType);
                            h h1 = OtableDetailsViewModel.this.showLoading(h0);
                            net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.changeTableType.1.1 otableDetailsViewModel$changeTableType$1$10 = new p(null) {
                                int label;

                                {
                                    OtableDetailsViewModel.this = otableDetailsViewModel0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.changeTableType.1.1(OtableDetailsViewModel.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((OtableIdModel)object0), ((d)object1));
                                }

                                public final Object invoke(OtableIdModel otableIdModel0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.changeTableType.1.1)this.create(otableIdModel0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    kotlin.r.throwOnFailure(object0);
                                    OtableDetailsViewModel.this.fetchOtableDetails();
                                    return L.INSTANCE;
                                }
                            };
                            h h2 = OtableDetailsViewModel.this.onSuccess(h1, otableDetailsViewModel$changeTableType$1$10);
                            this.label = 1;
                            if(CafeAsyncStateFlow.collectWithState$default(OtableDetailsViewModel.this, h2, null, this, 1, null) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void close() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.showLoading(this.t.invoke(this.w)), new p(null) {
            Object L$0;
            int label;

            {
                OtableDetailsViewModel.this = otableDetailsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.close.1(OtableDetailsViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableIdModel)object0), ((d)object1));
            }

            public final Object invoke(OtableIdModel otableIdModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.close.1)this.create(otableIdModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableIdModel otableIdModel0 = (OtableIdModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(OtableDetailsViewModel.this.w == otableIdModel0.getTableId()) {
                            OtableDetailsViewModel.this.tryEmit(OtableDetailsViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtableDetailsFragment_message_for_close));
                            Mc.a a0 = new Mc.a(OtableDetailsViewModel.this.w);
                            this.L$0 = null;
                            this.label = 1;
                            if(OtableDetailsViewModel.this.u.produceEvent(a0, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }), null, 1, null);
    }

    public final N0 fetchOtableDetails() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableDetailsViewModel.this = otableDetailsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1(OtableDetailsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        h h0 = OtableDetailsViewModel.this.r.invoke(OtableDetailsViewModel.this.w);
                        h h1 = OtableDetailsViewModel.this.showLoading(h0);
                        ErrorHandlerList errorHandlerList0 = new ErrorHandlerList(new p[]{new p() {
                            {
                                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Api)object0), ((d)object1));
                            }

                            public final Object invoke(Api ocafeError$Api0, d d0) {
                                return net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1.invokeSuspend$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
                            }
                        }});
                        h h2 = OtableDetailsViewModel.this.onError(h1, errorHandlerList0);
                        net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1.2 otableDetailsViewModel$fetchOtableDetails$1$20 = new p(null) {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;

                            {
                                OtableDetailsViewModel.this = otableDetailsViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1.2(OtableDetailsViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtableDetailsModel)object0), ((d)object1));
                            }

                            public final Object invoke(OtableDetailsModel otableDetailsModel0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.fetchOtableDetails.1.2)this.create(otableDetailsModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                FavoriteState favoriteState0;
                                OtableDetails otableDetails2;
                                int v;
                                OtableDetails otableDetails1;
                                OtableDetailsViewModel otableDetailsViewModel0;
                                OtableDetailsModel otableDetailsModel0 = (OtableDetailsModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        OtableDetails otableDetails0 = OtableDetails.Companion.from(otableDetailsModel0);
                                        otableDetailsViewModel0 = OtableDetailsViewModel.this;
                                        this.L$0 = null;
                                        this.L$1 = otableDetails0;
                                        this.L$2 = otableDetailsViewModel0;
                                        this.L$3 = otableDetails0;
                                        this.I$0 = 0;
                                        this.label = 1;
                                        if(otableDetailsViewModel0.emit(otableDetailsViewModel0.getOtableDetailsFlow(), otableDetails0, this) == object1) {
                                            return object1;
                                        }
                                        otableDetails1 = otableDetails0;
                                        v = 0;
                                        otableDetails2 = otableDetails1;
                                        goto label_24;
                                    }
                                    case 1: {
                                        v = this.I$0;
                                        otableDetails1 = (OtableDetails)this.L$3;
                                        otableDetailsViewModel0 = (OtableDetailsViewModel)this.L$2;
                                        otableDetails2 = (OtableDetails)this.L$1;
                                        kotlin.r.throwOnFailure(object0);
                                    label_24:
                                        t t0 = otableDetailsViewModel0.getFavoriteStateLiveData();
                                        UserTableSettings userTableSettings0 = otableDetails1.getUserTableSettings();
                                        if(userTableSettings0 == null) {
                                            favoriteState0 = None.INSTANCE;
                                        }
                                        else {
                                            favoriteState0 = userTableSettings0.getFavoriteState();
                                            if(favoriteState0 == null) {
                                                favoriteState0 = None.INSTANCE;
                                            }
                                        }
                                        this.L$0 = null;
                                        this.L$1 = otableDetails2;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.I$0 = v;
                                        this.label = 2;
                                        if(otableDetailsViewModel0.emit(t0, favoriteState0, this) == object1) {
                                            return object1;
                                        }
                                        OtableDetailsViewModel.access$updateBottomInfoType(OtableDetailsViewModel.this);
                                        return L.INSTANCE;
                                    }
                                    case 2: {
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                OtableDetails otableDetails3 = (OtableDetails)this.L$2;
                                OtableDetails otableDetails4 = (OtableDetails)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                OtableDetailsViewModel.access$updateBottomInfoType(OtableDetailsViewModel.this);
                                return L.INSTANCE;
                            }
                        };
                        h h3 = OtableDetailsViewModel.this.onSuccess(h2, otableDetailsViewModel$fetchOtableDetails$1$20);
                        this.label = 1;
                        return OtableDetailsViewModel.this.collectWithState(h3, ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR(), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final Object invokeSuspend$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, d d0) {
                return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
            }
        }, 1, null);
    }

    public final t getBottomInfoType() {
        return this.A;
    }

    public final FavoriteState getFavoriteState() {
        return (FavoriteState)((i)this.x).getValue();
    }

    public final t getFavoriteStateLiveData() {
        return this.x;
    }

    public final OtableDetails getOtableDetails() {
        return (OtableDetails)((i)this.y).getValue();
    }

    public final t getOtableDetailsFlow() {
        return this.y;
    }

    public final r getReportEvent() {
        return this.z;
    }

    public final Otable getTable() {
        OtableDetails otableDetails0 = this.getOtableDetails();
        A.checkNotNull(otableDetails0);
        return otableDetails0.getTable();
    }

    public final N0 onFavoriteStateChanged(FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "resultState");
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, null) {
            final FavoriteState $resultState;
            int label;

            {
                OtableDetailsViewModel.this = otableDetailsViewModel0;
                this.$resultState = favoriteState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.onFavoriteStateChanged.1(OtableDetailsViewModel.this, this.$resultState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsViewModel.onFavoriteStateChanged.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableDetailsViewModel.this.emit(OtableDetailsViewModel.this.getFavoriteStateLiveData(), this.$resultState, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void reportThisTable() {
        Oc.d d0 = new Oc.d(this.w, false, 2, null);
        this.tryEmit(this.z, d0);
    }
}

