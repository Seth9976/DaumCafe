package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import Kc.d;
import Kc.h;
import Lc.a;
import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeRandomImageModel;
import net.daum.android.cafe.v5.domain.model.OtableIdModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.File;
import net.daum.android.cafe.v5.domain.model.UserCertifiedInfoModel;
import net.daum.android.cafe.v5.domain.model.request.GenderConditionRequestModel;
import net.daum.android.cafe.v5.domain.model.request.JoinConditionRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtableCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.WriteConditionRequestModel;
import net.daum.android.cafe.v5.domain.usecase.user.l;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableEnterCondition;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.GenderCondition;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OtableCreationLimitPolicy;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import net.daum.android.cafe.v5.presentation.model.UserInfo.NotCertified;
import net.daum.android.cafe.v5.presentation.model.UserInfo;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CannotUseIllegalityFilming;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.ForbiddenTableDesc;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.ForbiddenTableName;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TableNameAlreadyInUse;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010!\u001A\u00020 J\u0006\u0010\"\u001A\u00020 J\u0006\u0010#\u001A\u00020$J\u0016\u0010%\u001A\u00020\u001D2\u0006\u0010&\u001A\u00020\u0002H\u0082@\u00A2\u0006\u0002\u0010\'J\u000E\u0010(\u001A\u00020$2\u0006\u0010)\u001A\u00020*J\u000E\u0010+\u001A\u00020$2\u0006\u0010,\u001A\u00020*J\u000E\u0010-\u001A\u00020$2\u0006\u0010.\u001A\u00020*J\u0006\u0010/\u001A\u00020$J\u0006\u00100\u001A\u00020$J\u000E\u00101\u001A\u00020$2\u0006\u00102\u001A\u000203J\u000E\u00104\u001A\u00020$2\u0006\u00105\u001A\u000206J\u000E\u00107\u001A\u00020 2\u0006\u00108\u001A\u000206J\u0006\u00109\u001A\u00020$J\u0006\u0010:\u001A\u00020$J\u000E\u0010;\u001A\u00020$2\u0006\u0010<\u001A\u00020*J\u0006\u0010=\u001A\u00020$J\u000E\u0010>\u001A\u00020$2\u0006\u0010?\u001A\u00020\u001DJ<\u0010@\u001A\u00020$2\u0019\b\u0002\u0010A\u001A\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020C0B\u00A2\u0006\u0002\bD2\u0017\u0010E\u001A\u0013\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020F0B\u00A2\u0006\u0002\bDH\u0002J>\u0010G\u001A\u00020$2\u0019\b\u0002\u0010H\u001A\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0B\u00A2\u0006\u0002\bD2\u0019\b\u0002\u0010J\u001A\u0013\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020K0B\u00A2\u0006\u0002\bDH\u0002J\u000E\u0010L\u001A\u0004\u0018\u00010M*\u00020FH\u0002R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u001C\u001A\u00020\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001ER\u0010\u0010\u001F\u001A\u0004\u0018\u00010 X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006N"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OtableCreateUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OtableCreateEvent;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "createOtableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/CreateOtableUseCase;", "getOcafeUserCertifiedInfoUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;", "uploadTableProfileImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;", "getOtableRandomProfileImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/otable/CreateOtableUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "getCreateOtableUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/otable/CreateOtableUseCase;", "getGetOcafeUserCertifiedInfoUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;", "getUploadTableProfileImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;", "getGetOtableRandomProfileImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;", "isPublicFixed", "", "()Z", "userCertifiedInfoJob", "Lkotlinx/coroutines/Job;", "fetchTableRandomProfileImage", "requestUserCertifiedInfo", "requestCreateTable", "", "uploadCurrentProfileImage", "uiState", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OtableCreateUiState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateImageUrl", "imageUrl", "", "updateDescription", "description", "updateName", "recommendName", "toggleGender", "toggleYearOfBirth", "setYearPair", "yearPair", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;", "updateTableType", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "requestToCreateTableWithTableType", "destTableType", "requestUserCertificate", "toggleTableType", "updateSelectedProfileId", "profileId", "completeTableDraft", "setPersonalType", "checked", "setDraftState", "draftErrorType", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/DraftErrorType;", "Lkotlin/ExtensionFunctionType;", "draft", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableCreateDraft;", "setConditionState", "gender", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "yearOfBirth", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/OtableCreateRequestModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r0 r;
    public final d s;
    public final l t;
    public final a u;
    public final h v;
    public final OcafeUserStatusController w;
    public final boolean x;
    public N0 y;

    public OcafeCreateOtableViewModel(r0 r00, d d0, l l0, a a0, h h0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(d0, "createOtableUseCase");
        A.checkNotNullParameter(l0, "getOcafeUserCertifiedInfoUseCase");
        A.checkNotNullParameter(a0, "uploadTableProfileImageUseCase");
        A.checkNotNullParameter(h0, "getOtableRandomProfileImageUseCase");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        Object object0 = r00.get("OTABLE_CREATION_LIMIT_POLICY");
        A.checkNotNull(object0);
        super(new G(((OtableCreationLimitPolicy)object0), null, null, 6, null));
        this.r = r00;
        this.s = d0;
        this.t = l0;
        this.u = a0;
        this.v = h0;
        this.w = ocafeUserStatusController0;
        Boolean boolean0 = (Boolean)r00.get("OTABLE_TYPE_PUBLIC_FIXED");
        this.x = boolean0 == null ? false : boolean0.booleanValue();
    }

    public static final OtableCreateRequestModel access$toRequestModel(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, OtableCreateDraft otableCreateDraft0) {
        JoinConditionRequestModel joinConditionRequestModel0;
        YearPair certifiedTableYearOfBirth$YearPair0;
        GenderConditionRequestModel genderConditionRequestModel0;
        ocafeCreateOtableViewModel0.getClass();
        String s = otableCreateDraft0.getName();
        OtableCreateRequestModel otableCreateRequestModel0 = null;
        if(s != null) {
            String s1 = otableCreateDraft0.getDescription();
            String s2 = s1 == null ? "" : s1;
            String s3 = otableCreateDraft0.getProfileImageUrl();
            String s4 = otableCreateDraft0.getProfileId();
            boolean z = otableCreateDraft0.getTableType().isCertified() && otableCreateDraft0.getCondition() != null;
            if(z) {
                CertifiedTableEnterCondition certifiedTableEnterCondition0 = otableCreateDraft0.getCondition();
                if(certifiedTableEnterCondition0 == null) {
                    genderConditionRequestModel0 = null;
                }
                else {
                    CertifiedTableGender certifiedTableGender0 = certifiedTableEnterCondition0.getGender();
                    if(certifiedTableGender0 == null) {
                        genderConditionRequestModel0 = null;
                    }
                    else {
                        GenderCondition genderCondition0 = certifiedTableGender0.isCheckedGender();
                        genderConditionRequestModel0 = genderCondition0 == null ? null : genderCondition0.toRequestModel();
                    }
                }
                CertifiedTableEnterCondition certifiedTableEnterCondition1 = otableCreateDraft0.getCondition();
                if(certifiedTableEnterCondition1 == null) {
                    certifiedTableYearOfBirth$YearPair0 = null;
                }
                else {
                    CertifiedTableYearOfBirth certifiedTableYearOfBirth0 = certifiedTableEnterCondition1.getYearOfBirth();
                    certifiedTableYearOfBirth$YearPair0 = certifiedTableYearOfBirth0 == null ? null : certifiedTableYearOfBirth0.isCheckedYearOfBirth();
                }
                joinConditionRequestModel0 = new JoinConditionRequestModel(genderConditionRequestModel0, (certifiedTableYearOfBirth$YearPair0 == null ? null : certifiedTableYearOfBirth$YearPair0.getFromYear()), (certifiedTableYearOfBirth$YearPair0 == null ? null : certifiedTableYearOfBirth$YearPair0.getToYear()), null);
            }
            else {
                joinConditionRequestModel0 = null;
            }
            if(otableCreateDraft0.isPersonal()) {
                otableCreateRequestModel0 = new WriteConditionRequestModel(true);
            }
            return s3 == null ? new OtableCreateRequestModel(s, s2, "", s4, z, joinConditionRequestModel0, ((WriteConditionRequestModel)otableCreateRequestModel0)) : new OtableCreateRequestModel(s, s2, s3, s4, z, joinConditionRequestModel0, ((WriteConditionRequestModel)otableCreateRequestModel0));
        }
        return null;
    }

    public static final Object access$uploadCurrentProfileImage(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, G g0, kotlin.coroutines.d d0) {
        OcafeCreateOtableViewModel.uploadCurrentProfileImage.1 ocafeCreateOtableViewModel$uploadCurrentProfileImage$10;
        ocafeCreateOtableViewModel0.getClass();
        if(d0 instanceof OcafeCreateOtableViewModel.uploadCurrentProfileImage.1) {
            ocafeCreateOtableViewModel$uploadCurrentProfileImage$10 = (OcafeCreateOtableViewModel.uploadCurrentProfileImage.1)d0;
            int v = ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.label;
            if((v & 0x80000000) == 0) {
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10 = new OcafeCreateOtableViewModel.uploadCurrentProfileImage.1(ocafeCreateOtableViewModel0, d0);
            }
            else {
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeCreateOtableViewModel$uploadCurrentProfileImage$10 = new OcafeCreateOtableViewModel.uploadCurrentProfileImage.1(ocafeCreateOtableViewModel0, d0);
        }
        Object object0 = ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s = g0.getDraft().getProfileImageUrl();
                if(s == null) {
                    return O7.a.boxBoolean(false);
                }
                File uploadInfoModel$File0 = new File(s, 0, 2, null);
                kotlinx.coroutines.flow.h h0 = CafeAsyncStateFlow.applyCommonErrorHandling$default(ocafeCreateOtableViewModel0, ocafeCreateOtableViewModel0.onSuccess(ocafeCreateOtableViewModel0.u.invoke(uploadInfoModel$File0), new OcafeCreateOtableViewModel.uploadCurrentProfileImage.2(ocafeCreateOtableViewModel0, null)), null, 1, null);
                OcafeCreateOtableViewModel.uploadCurrentProfileImage..inlined.firstState.1 ocafeCreateOtableViewModel$uploadCurrentProfileImage$$inlined$firstState$10 = new OcafeCreateOtableViewModel.uploadCurrentProfileImage..inlined.firstState.1(null);
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$0 = null;
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$1 = null;
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$2 = null;
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.I$0 = 0;
                ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.label = 1;
                object0 = j.first(h0, ocafeCreateOtableViewModel$uploadCurrentProfileImage$$inlined$firstState$10, ocafeCreateOtableViewModel$uploadCurrentProfileImage$10);
                return object0 != object1 ? O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0))) : object1;
            }
            case 1: {
                kotlinx.coroutines.flow.h h1 = (kotlinx.coroutines.flow.h)ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$2;
                String s1 = (String)ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$1;
                G g1 = (G)ocafeCreateOtableViewModel$uploadCurrentProfileImage$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0)));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static void b(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, w w0, U7.l l0, int v) {
        if((v & 1) != 0) {
            w0 = new w(4);
        }
        if((v & 2) != 0) {
            l0 = new w(5);
        }
        ocafeCreateOtableViewModel0.getClass();
        ocafeCreateOtableViewModel0.setState(new t(1, w0, l0));
    }

    public static void c(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, U7.l l0) {
        w w0 = new w(3);
        ocafeCreateOtableViewModel0.getClass();
        ocafeCreateOtableViewModel0.setState(new t(0, l0, w0));
    }

    public final void completeTableDraft() {
        this.withState(new s(this, 0));
    }

    public final N0 fetchTableRandomProfileImage() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1(OcafeCreateOtableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OcafeCreateOtableViewModel.this.getGetOtableRandomProfileImageUseCase().invoke();
                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1.1 ocafeCreateOtableViewModel$fetchTableRandomProfileImage$1$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1.1(OcafeCreateOtableViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OcafeRandomImageModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(OcafeRandomImageModel ocafeRandomImageModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1.1)this.create(ocafeRandomImageModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OcafeRandomImageModel ocafeRandomImageModel0 = (OcafeRandomImageModel)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                v v0 = new v(ocafeRandomImageModel0, 0);
                                OcafeCreateOtableViewModel.c(OcafeCreateOtableViewModel.this, v0);
                                return L.INSTANCE;
                            }

                            private static final OtableCreateDraft invokeSuspend$lambda$0(OcafeRandomImageModel ocafeRandomImageModel0, OtableCreateDraft otableCreateDraft0) {
                                return OtableCreateDraft.copy$default(otableCreateDraft0, ocafeRandomImageModel0.getImageUrl(), null, null, null, null, false, null, null, 0xFE, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = OcafeCreateOtableViewModel.this.onSuccess(h0, ocafeCreateOtableViewModel$fetchTableRandomProfileImage$1$10);
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OcafeCreateOtableViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }

    public final d getCreateOtableUseCase() {
        return this.s;
    }

    public final l getGetOcafeUserCertifiedInfoUseCase() {
        return this.t;
    }

    public final h getGetOtableRandomProfileImageUseCase() {
        return this.v;
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final a getUploadTableProfileImageUseCase() {
        return this.u;
    }

    public final boolean isPublicFixed() {
        return this.x;
    }

    public final void requestCreateTable() {
        CafeStateViewModel.launchWithState$default(this, null, new q(null) {
            private Object L$0;
            Object L$1;
            int label;

            {
                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((G)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, G g0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1 ocafeCreateOtableViewModel$requestCreateTable$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1(OcafeCreateOtableViewModel.this, d0);
                ocafeCreateOtableViewModel$requestCreateTable$10.L$0 = v0;
                ocafeCreateOtableViewModel$requestCreateTable$10.L$1 = g0;
                return ocafeCreateOtableViewModel$requestCreateTable$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v0 = (V)this.L$0;
                G g0 = (G)this.L$1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1 ocafeCreateOtableViewModel$requestCreateTable$1$10 = new U7.l(OcafeCreateOtableViewModel.this, v0, null) {
                            final V $$this$launchWithState;
                            final G $curState;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$curState = g0;
                                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                                this.$$this$launchWithState = v0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1(this.$curState, OcafeCreateOtableViewModel.this, this.$$this$launchWithState, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                G g1;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        g1 = this.$curState;
                                        if(g1.needUploadImage()) {
                                            this.L$0 = g1;
                                            this.label = 1;
                                            object0 = OcafeCreateOtableViewModel.access$uploadCurrentProfileImage(OcafeCreateOtableViewModel.this, g1, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                            goto label_17;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        g1 = (G)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_17:
                                        if(!((Boolean)object0).booleanValue()) {
                                            return L.INSTANCE;
                                        }
                                        break;
                                    }
                                    case 2: {
                                        OtableCreateRequestModel otableCreateRequestModel0 = (OtableCreateRequestModel)this.L$1;
                                        G g0 = (G)this.L$0;
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                OtableCreateRequestModel otableCreateRequestModel1 = OcafeCreateOtableViewModel.access$toRequestModel(OcafeCreateOtableViewModel.this, g1.getDraft());
                                if(otableCreateRequestModel1 == null) {
                                    w w0 = new w(0);
                                    OcafeCreateOtableViewModel.this.setState(w0);
                                    return L.INSTANCE;
                                }
                                x x0 = new x(OcafeCreateOtableViewModel.this, otableCreateRequestModel1, 0);
                                kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(OcafeCreateOtableViewModel.this, null, x0, 1, null);
                                net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.2 ocafeCreateOtableViewModel$requestCreateTable$1$1$20 = new q() {
                                    Object L$0;
                                    Object L$1;
                                    int label;

                                    {
                                        super(3, d0);
                                    }

                                    @Override  // U7.q
                                    public Object invoke(Object object0, Object object1, Object object2) {
                                        return this.invoke(((G)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
                                    }

                                    public final Object invoke(G g0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.2 ocafeCreateOtableViewModel$requestCreateTable$1$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.2(d0);
                                        ocafeCreateOtableViewModel$requestCreateTable$1$1$20.L$0 = g0;
                                        ocafeCreateOtableViewModel$requestCreateTable$1$1$20.L$1 = ocafeError0;
                                        return ocafeCreateOtableViewModel$requestCreateTable$1$1$20.invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        G g0 = (G)this.L$0;
                                        OcafeError ocafeError0 = (OcafeError)this.L$1;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        OcafeErrorCode ocafeErrorCode0 = null;
                                        Api ocafeError$Api0 = ocafeError0 instanceof Api ? ((Api)ocafeError0) : null;
                                        if(ocafeError$Api0 != null) {
                                            ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
                                        }
                                        OtableCreateDraft otableCreateDraft0 = OtableCreateDraft.copy$default(g0.getDraft(), (ocafeErrorCode0 instanceof CannotUseIllegalityFilming ? "" : g0.getDraft().getProfileImageUrl()), null, null, null, null, false, null, null, 0xFE, null);
                                        if(A.areEqual(ocafeErrorCode0, TableNameAlreadyInUse.INSTANCE)) {
                                            return G.copy$default(g0, null, otableCreateDraft0, f.INSTANCE, 1, null);
                                        }
                                        if(A.areEqual(ocafeErrorCode0, ForbiddenTableName.INSTANCE)) {
                                            return G.copy$default(g0, null, otableCreateDraft0, net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.h.INSTANCE, 1, null);
                                        }
                                        return A.areEqual(ocafeErrorCode0, ForbiddenTableDesc.INSTANCE) ? G.copy$default(g0, null, otableCreateDraft0, e.INSTANCE, 1, null) : G.copy$default(g0, null, otableCreateDraft0, g0.getDraftErrorType(), 1, null);
                                    }
                                };
                                kotlinx.coroutines.flow.h h1 = OcafeCreateOtableViewModel.this.mapIfError(h0, ocafeCreateOtableViewModel$requestCreateTable$1$1$20);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 2;
                                return OcafeCreateOtableViewModel.this.collectAndSetState(h1, this) == object1 ? object1 : L.INSTANCE;

                                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                                final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.1 extends AdaptedFunctionReference implements p {
                                    public net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.1(Object object0) {
                                        super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                        return net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.invokeSuspend$lambda$2$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
                                    }
                                }


                                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel$requestCreateTable$1$1$1$2", f = "OcafeCreateOtableViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableIdModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                                final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2 extends SuspendLambda implements p {
                                    Object L$0;
                                    int label;

                                    public net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, kotlin.coroutines.d d0) {
                                        OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2(OcafeCreateOtableViewModel.this, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((OtableIdModel)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(OtableIdModel otableIdModel0, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2)this.create(otableIdModel0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        OtableIdModel otableIdModel0 = (OtableIdModel)this.L$0;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        E e0 = new E(OcafeError.Companion.message(Z0.OcafeCreateProfileActivity_message_for_succeed_table_created_message, new Object[0]).setTitle(Z0.OcafeCreateProfileActivity_message_for_succeed_table_created_title, new Object[0]), new F(new x(OcafeCreateOtableViewModel.this, otableIdModel0, 1)), null, false, 0, 0, 60, null);
                                        OcafeCreateOtableViewModel.this.tryEmit(OcafeCreateOtableViewModel.this.getShowAlertMessageEvent(), e0);
                                        return L.INSTANCE;
                                    }

                                    private static final L invokeSuspend$lambda$0(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, OtableIdModel otableIdModel0) {
                                        ocafeCreateOtableViewModel0.setEvent(new B(otableIdModel0));
                                        return L.INSTANCE;
                                    }
                                }

                            }

                            private static final G invokeSuspend$lambda$1$lambda$0(G g0) {
                                return G.copy$default(g0, null, null, b.INSTANCE, 3, null);
                            }

                            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$2(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, OtableCreateRequestModel otableCreateRequestModel0) {
                                return ocafeCreateOtableViewModel0.ignoreCommonError(ocafeCreateOtableViewModel0.onSuccess(ocafeCreateOtableViewModel0.onError(ocafeCreateOtableViewModel0.getCreateOtableUseCase().invoke(otableCreateRequestModel0), new ErrorHandlerList(new p[]{new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.1(ocafeCreateOtableViewModel0.w)})), new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2(ocafeCreateOtableViewModel0, null)));
                            }

                            private static final Object invokeSuspend$lambda$2$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
                            }
                        };
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OcafeCreateOtableViewModel.this, 0L, ocafeCreateOtableViewModel$requestCreateTable$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }

    public final N0 requestToCreateTableWithTableType(TableType tableType0) {
        A.checkNotNullParameter(tableType0, "destTableType");
        return CafeStateViewModel.launch$default(this, null, new p(tableType0, null) {
            final TableType $destTableType;
            int label;

            {
                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                this.$destTableType = tableType0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestToCreateTableWithTableType.1(OcafeCreateOtableViewModel.this, this.$destTableType, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestToCreateTableWithTableType.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        N0 n00 = OcafeCreateOtableViewModel.this.y;
                        if(n00 != null) {
                            this.label = 1;
                            if(n00.join(this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                t t0 = new t(2, OcafeCreateOtableViewModel.this, this.$destTableType);
                OcafeCreateOtableViewModel.this.withState(t0);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$2(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, TableType tableType0, G g0) {
                L l0;
                Certified userInfo$Certified0 = g0.getDraft().getCertifiedInfo();
                if(userInfo$Certified0 == null) {
                    l0 = null;
                }
                else {
                    ocafeCreateOtableViewModel0.updateTableType(tableType0);
                    ocafeCreateOtableViewModel0.setEvent(new D(userInfo$Certified0));
                    l0 = L.INSTANCE;
                }
                if(l0 == null) {
                    ocafeCreateOtableViewModel0.requestUserCertificate();
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void requestUserCertificate() {
        this.setEvent(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.E.INSTANCE);
    }

    public final N0 requestUserCertifiedInfo() {
        N0 n00 = CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1(OcafeCreateOtableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1 ocafeCreateOtableViewModel$requestUserCertifiedInfo$1$10 = new U7.l(null) {
                            int label;

                            {
                                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1(OcafeCreateOtableViewModel.this, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        kotlinx.coroutines.flow.h h0 = OcafeCreateOtableViewModel.this.getGetOcafeUserCertifiedInfoUseCase().invoke();
                                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1.1 ocafeCreateOtableViewModel$requestUserCertifiedInfo$1$1$10 = new p(null) {
                                            Object L$0;
                                            int label;

                                            {
                                                OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1.1(OcafeCreateOtableViewModel.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((UserCertifiedInfoModel)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(UserCertifiedInfoModel userCertifiedInfoModel0, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1.1)this.create(userCertifiedInfoModel0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Certified userInfo$Certified0;
                                                UserCertifiedInfoModel userCertifiedInfoModel0 = (UserCertifiedInfoModel)this.L$0;
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                UserInfo userInfo0 = UserInfo.Companion.from(userCertifiedInfoModel0);
                                                if(userInfo0 instanceof Certified) {
                                                    userInfo$Certified0 = (Certified)userInfo0;
                                                }
                                                else if(userInfo0 instanceof NotCertified) {
                                                    userInfo$Certified0 = null;
                                                }
                                                else {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v v0 = new v(userInfo$Certified0, 1);
                                                OcafeCreateOtableViewModel.c(OcafeCreateOtableViewModel.this, v0);
                                                return L.INSTANCE;
                                            }

                                            private static final OtableCreateDraft invokeSuspend$lambda$0(Certified userInfo$Certified0, OtableCreateDraft otableCreateDraft0) {
                                                return otableCreateDraft0.changeCertifiedInfo(userInfo$Certified0);
                                            }
                                        };
                                        kotlinx.coroutines.flow.h h1 = OcafeCreateOtableViewModel.this.onSuccess(h0, ocafeCreateOtableViewModel$requestUserCertifiedInfo$1$1$10);
                                        this.label = 1;
                                        return CafeAsyncStateFlow.collectWithState$default(OcafeCreateOtableViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
                        };
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OcafeCreateOtableViewModel.this, 0L, ocafeCreateOtableViewModel$requestUserCertifiedInfo$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
        this.y = n00;
        return n00;
    }

    public final void setPersonalType(boolean z) {
        this.setState(new androidx.room.support.f(z, 5));
    }

    public final void setYearPair(YearPair certifiedTableYearOfBirth$YearPair0) {
        A.checkNotNullParameter(certifiedTableYearOfBirth$YearPair0, "yearPair");
        OcafeCreateOtableViewModel.b(this, null, new v(certifiedTableYearOfBirth$YearPair0, 4), 1);
    }

    public final void toggleGender() {
        OcafeCreateOtableViewModel.b(this, new w(2), null, 2);
    }

    public final void toggleTableType() {
        this.withState(new s(this, 1));
    }

    public final void toggleYearOfBirth() {
        OcafeCreateOtableViewModel.b(this, null, new w(1), 1);
    }

    public final void updateDescription(String s) {
        A.checkNotNullParameter(s, "description");
        u u0 = new u(s, 3);
        this.setState(new t(0, new u(s, 4), u0));
    }

    public final void updateImageUrl(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        OcafeCreateOtableViewModel.c(this, new u(s, 2));
    }

    public final void updateName(String s) {
        A.checkNotNullParameter(s, "recommendName");
        u u0 = new u(s, 0);
        this.setState(new t(0, new u(s, 1), u0));
    }

    public final void updateSelectedProfileId(String s) {
        A.checkNotNullParameter(s, "profileId");
        OcafeCreateOtableViewModel.c(this, new u(s, 5));
    }

    public final void updateTableType(TableType tableType0) {
        A.checkNotNullParameter(tableType0, "tableType");
        OcafeCreateOtableViewModel.c(this, new v(tableType0, 3));
    }
}

