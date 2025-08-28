package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import U7.p;
import androidx.lifecycle.r0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OcafeProfileInfoModel;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.domain.usecase.user.e;
import net.daum.android.cafe.v5.domain.usecase.user.f;
import net.daum.android.cafe.v5.domain.usecase.user.j;
import net.daum.android.cafe.v5.domain.usecase.user.q;
import net.daum.android.cafe.v5.domain.usecase.user.t;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.G;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001DB9\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0006\u00108\u001A\u000209J\u0006\u0010:\u001A\u00020;J\u0010\u0010<\u001A\u00020;2\u0006\u0010=\u001A\u00020#H\u0002J\u000E\u0010>\u001A\u00020;2\u0006\u0010?\u001A\u00020@J\u0006\u0010A\u001A\u00020;J\u0006\u0010B\u001A\u00020;J\u0006\u0010C\u001A\u00020;R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0017\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0019\u0010\"\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010!R\u001D\u0010%\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\'0&\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0017\u0010+\u001A\b\u0012\u0004\u0012\u00020,0&\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010*R\u0017\u0010.\u001A\b\u0012\u0004\u0012\u00020/0&\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010*R\u0014\u00101\u001A\b\u0012\u0004\u0012\u00020302X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00104\u001A\b\u0012\u0004\u0012\u00020305\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107\u00A8\u0006E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getOcafeProfileInfoUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileInfoUseCase;", "deleteOcafePublicProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafePublicProfileUseCase;", "deleteOcafeCertifiedProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafeCertifiedProfileUseCase;", "hideUserProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/HideUserProfileUseCase;", "restoreHideUserProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/RestoreHideUserProfileUseCase;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileInfoUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafePublicProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafeCertifiedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/HideUserProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/RestoreHideUserProfileUseCase;Landroidx/lifecycle/SavedStateHandle;)V", "getGetOcafeProfileInfoUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileInfoUseCase;", "getDeleteOcafePublicProfileUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafePublicProfileUseCase;", "getDeleteOcafeCertifiedProfileUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/DeleteOcafeCertifiedProfileUseCase;", "getHideUserProfileUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/HideUserProfileUseCase;", "getRestoreHideUserProfileUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/RestoreHideUserProfileUseCase;", "profileLookup", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "getProfileLookup", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "profileInfo", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;", "getProfileInfo", "visibleTabListEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileTabType;", "getVisibleTabListEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "showProfileEditIconEvent", "", "getShowProfileEditIconEvent", "certifyIconTypeEvent", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel$CertifyIconType;", "getCertifyIconTypeEvent", "_viewPagerEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "viewPagerEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getViewPagerEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "onTabReselected", "Lkotlinx/coroutines/Job;", "fetchProfileInfo", "", "updateTabList", "profile", "changeTargetMyProfile", "profileId", "", "deleteProfileForDebug", "hideUserProfileForAdmin", "restoreHideUserProfileForAdmin", "CertifyIconType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileViewModel extends CafeStateViewModel {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel$CertifyIconType;", "", "<init>", "(Ljava/lang/String;I)V", "None", "RealNameCheck", "MyCertifiedInfo", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CertifyIconType extends Enum {
        private static final a $ENTRIES;
        private static final CertifyIconType[] $VALUES;
        public static final enum CertifyIconType MyCertifiedInfo;
        public static final enum CertifyIconType None;
        public static final enum CertifyIconType RealNameCheck;

        private static final CertifyIconType[] $values() [...] // Inlined contents

        static {
            CertifyIconType.None = new CertifyIconType("None", 0);
            CertifyIconType.RealNameCheck = new CertifyIconType("RealNameCheck", 1);
            CertifyIconType.MyCertifiedInfo = new CertifyIconType("MyCertifiedInfo", 2);
            CertifyIconType[] arr_ocafeProfileViewModel$CertifyIconType = {CertifyIconType.None, CertifyIconType.RealNameCheck, CertifyIconType.MyCertifiedInfo};
            CertifyIconType.$VALUES = arr_ocafeProfileViewModel$CertifyIconType;
            A.checkNotNullParameter(arr_ocafeProfileViewModel$CertifyIconType, "entries");
            CertifyIconType.$ENTRIES = new EnumEntriesList(arr_ocafeProfileViewModel$CertifyIconType);
        }

        private CertifyIconType(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return CertifyIconType.$ENTRIES;
        }

        public static CertifyIconType valueOf(String s) {
            return (CertifyIconType)Enum.valueOf(CertifyIconType.class, s);
        }

        public static CertifyIconType[] values() {
            return (CertifyIconType[])CertifyIconType.$VALUES.clone();
        }
    }

    public static final int $stable = 8;
    public final r A;
    public final O B;
    public final U C;
    public final j r;
    public final f s;
    public final e t;
    public final q u;
    public final t v;
    public final net.daum.android.cafe.v5.presentation.base.t w;
    public final net.daum.android.cafe.v5.presentation.base.t x;
    public final r y;
    public final r z;

    public OcafeProfileViewModel(j j0, f f0, e e0, q q0, t t0, r0 r00) {
        A.checkNotNullParameter(j0, "getOcafeProfileInfoUseCase");
        A.checkNotNullParameter(f0, "deleteOcafePublicProfileUseCase");
        A.checkNotNullParameter(e0, "deleteOcafeCertifiedProfileUseCase");
        A.checkNotNullParameter(q0, "hideUserProfileUseCase");
        A.checkNotNullParameter(t0, "restoreHideUserProfileUseCase");
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        this.r = j0;
        this.s = f0;
        this.t = e0;
        this.u = q0;
        this.v = t0;
        Object object0 = r00.get("PROFILE_LOOKUP");
        A.checkNotNull(object0);
        this.w = CafeFlow.Companion.stateFlow(object0);
        this.x = CafeFlow.Companion.stateFlow();
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        O o0 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this.B = o0;
        this.C = kotlinx.coroutines.flow.j.asSharedFlow(o0);
    }

    public static final void access$updateTabList(OcafeProfileViewModel ocafeProfileViewModel0, OcafeProfileInfo ocafeProfileInfo0) {
        ocafeProfileViewModel0.getClass();
        List list0 = h0.mutableListOf(new OcafeProfileTabType[]{OcafeProfileTabType.Post, OcafeProfileTabType.Comment});
        if(ocafeProfileInfo0.isMine()) {
            if(ocafeProfileInfo0.isCertified()) {
                if(A.areEqual(ocafeProfileInfo0.getHasCreatedTable(), Boolean.TRUE)) {
                    list0.add(OcafeProfileTabType.Created);
                }
                if(A.areEqual(ocafeProfileInfo0.getHasJoinedTable(), Boolean.TRUE)) {
                    list0.add(OcafeProfileTabType.Joined);
                }
            }
            else {
                if(A.areEqual(ocafeProfileInfo0.getHasBlockedUser(), Boolean.TRUE)) {
                    list0.add(OcafeProfileTabType.Block);
                }
                if(A.areEqual(ocafeProfileInfo0.getHasCreatedTable(), Boolean.TRUE)) {
                    list0.add(OcafeProfileTabType.Created);
                }
            }
        }
        ocafeProfileViewModel0.tryEmit(ocafeProfileViewModel0.y, list0);
    }

    public final void changeTargetMyProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        OcafeProfileLookupModel ocafeProfileLookupModel0 = new OcafeProfileLookupModel(s, null, 2, null);
        this.tryEmit(this.w, ocafeProfileLookupModel0);
    }

    public final void deleteProfileForDebug() {
        h h0;
        OcafeProfileInfo ocafeProfileInfo0 = (OcafeProfileInfo)((i)this.x).getValue();
        if(ocafeProfileInfo0 == null) {
            return;
        }
        switch(m.$EnumSwitchMapping$0[ocafeProfileInfo0.getType().ordinal()]) {
            case 1: {
                h0 = this.s.invoke();
                break;
            }
            case 2: {
                h0 = this.t.invoke(ocafeProfileInfo0.getProfileId());
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(h0, new p(null) {
            int label;

            {
                OcafeProfileViewModel.this = ocafeProfileViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.deleteProfileForDebug.1(OcafeProfileViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((EmptyModel)object0), ((d)object1));
            }

            public final Object invoke(EmptyModel emptyModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.deleteProfileForDebug.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                E e0 = new E(OcafeError.Companion.message(Z0.debug_message_for_delete_profile, new Object[0]), G.INSTANCE, null, false, 0, 0, 60, null);
                OcafeProfileViewModel.this.tryEmit(OcafeProfileViewModel.this.getShowAlertMessageEvent(), e0);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final void fetchProfileInfo() {
        String s = ((OcafeProfileLookupModel)((i)this.w).getValue()).getProfileId();
        this.launchInScopeWithState(this.onSuccess(this.r.invoke(s), new p(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                OcafeProfileViewModel.this = ocafeProfileViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.fetchProfileInfo.1(OcafeProfileViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeProfileInfoModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeProfileInfoModel ocafeProfileInfoModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.fetchProfileInfo.1)this.create(ocafeProfileInfoModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeProfileInfo ocafeProfileInfo1;
                CertifyIconType ocafeProfileViewModel$CertifyIconType0;
                OcafeProfileInfo ocafeProfileInfo0;
                OcafeProfileInfoModel ocafeProfileInfoModel0 = (OcafeProfileInfoModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        ocafeProfileInfo0 = OcafeProfileInfo.Companion.from(ocafeProfileInfoModel0);
                        this.L$0 = null;
                        this.L$1 = ocafeProfileInfo0;
                        this.label = 1;
                        if(OcafeProfileViewModel.this.emit(OcafeProfileViewModel.this.getProfileInfo(), ocafeProfileInfo0, this) == object1) {
                            return object1;
                        }
                        goto label_13;
                    }
                    case 1: {
                        ocafeProfileInfo0 = (OcafeProfileInfo)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                    label_13:
                        this.L$0 = null;
                        this.L$1 = ocafeProfileInfo0;
                        this.label = 2;
                        if(OcafeProfileViewModel.this.emit(OcafeProfileViewModel.this.getShowProfileEditIconEvent(), O7.a.boxBoolean(ocafeProfileInfo0.isMine()), this) == object1) {
                            return object1;
                        }
                        goto label_20;
                    }
                    case 2: {
                        ocafeProfileInfo0 = (OcafeProfileInfo)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                    label_20:
                        OcafeProfileViewModel ocafeProfileViewModel0 = OcafeProfileViewModel.this;
                        r r0 = ocafeProfileViewModel0.getCertifyIconTypeEvent();
                        if(ocafeProfileInfo0.isMine()) {
                            ocafeProfileViewModel$CertifyIconType0 = A.areEqual(ocafeProfileInfo0.isRealName(), O7.a.boxBoolean(true)) ? CertifyIconType.MyCertifiedInfo : CertifyIconType.RealNameCheck;
                        }
                        else {
                            ocafeProfileViewModel$CertifyIconType0 = CertifyIconType.None;
                        }
                        this.L$0 = null;
                        this.L$1 = ocafeProfileInfo0;
                        this.label = 3;
                        if(ocafeProfileViewModel0.emit(r0, ocafeProfileViewModel$CertifyIconType0, this) == object1) {
                            return object1;
                        }
                        ocafeProfileInfo1 = ocafeProfileInfo0;
                        break;
                    }
                    case 3: {
                        ocafeProfileInfo1 = (OcafeProfileInfo)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OcafeProfileViewModel.access$updateTabList(OcafeProfileViewModel.this, ocafeProfileInfo1);
                return L.INSTANCE;
            }
        }), ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR());
    }

    public final r getCertifyIconTypeEvent() {
        return this.A;
    }

    public final e getDeleteOcafeCertifiedProfileUseCase() {
        return this.t;
    }

    public final f getDeleteOcafePublicProfileUseCase() {
        return this.s;
    }

    public final j getGetOcafeProfileInfoUseCase() {
        return this.r;
    }

    public final q getHideUserProfileUseCase() {
        return this.u;
    }

    public final net.daum.android.cafe.v5.presentation.base.t getProfileInfo() {
        return this.x;
    }

    public final net.daum.android.cafe.v5.presentation.base.t getProfileLookup() {
        return this.w;
    }

    public final t getRestoreHideUserProfileUseCase() {
        return this.v;
    }

    public final r getShowProfileEditIconEvent() {
        return this.z;
    }

    public final U getViewPagerEvent() {
        return this.C;
    }

    public final r getVisibleTabListEvent() {
        return this.y;
    }

    public final void hideUserProfileForAdmin() {
        OcafeProfileInfo ocafeProfileInfo0 = (OcafeProfileInfo)((i)this.x).getValue();
        if(ocafeProfileInfo0 != null) {
            String s = ocafeProfileInfo0.getProfileId();
            if(s != null) {
                CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.u.invoke(s), new p(null) {
                    int label;

                    {
                        OcafeProfileViewModel.this = ocafeProfileViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.hideUserProfileForAdmin.1(OcafeProfileViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.hideUserProfileForAdmin.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        E e0 = new E(OcafeError.Companion.message(Z0.debug_message_for_hide_profile, new Object[0]), G.INSTANCE, null, false, 0, 0, 60, null);
                        OcafeProfileViewModel.this.tryEmit(OcafeProfileViewModel.this.getShowAlertMessageEvent(), e0);
                        return L.INSTANCE;
                    }
                }), null, 1, null);
            }
        }
    }

    public final N0 onTabReselected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OcafeProfileViewModel.this = ocafeProfileViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.onTabReselected.1(OcafeProfileViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.onTabReselected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeProfileViewModel.this.B.emit(ViewPagerEvent.TabReselected, this) == object1 ? object1 : L.INSTANCE;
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

    public final void restoreHideUserProfileForAdmin() {
        OcafeProfileInfo ocafeProfileInfo0 = (OcafeProfileInfo)((i)this.x).getValue();
        if(ocafeProfileInfo0 != null) {
            String s = ocafeProfileInfo0.getProfileId();
            if(s != null) {
                CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.v.invoke(s), new p(null) {
                    int label;

                    {
                        OcafeProfileViewModel.this = ocafeProfileViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.restoreHideUserProfileForAdmin.1(OcafeProfileViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel.restoreHideUserProfileForAdmin.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        E e0 = new E(OcafeError.Companion.message(Z0.debug_message_for_restore_hide_profile, new Object[0]), G.INSTANCE, null, false, 0, 0, 60, null);
                        OcafeProfileViewModel.this.tryEmit(OcafeProfileViewModel.this.getShowAlertMessageEvent(), e0);
                        return L.INSTANCE;
                    }
                }), null, 1, null);
            }
        }
    }
}

