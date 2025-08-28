package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import Lc.b;
import O7.i;
import U7.l;
import U7.p;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeRandomImageModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image;
import net.daum.android.cafe.v5.domain.model.request.OcafeProfileCreateRequestModel;
import net.daum.android.cafe.v5.domain.usecase.user.c;
import net.daum.android.cafe.v5.domain.usecase.user.d;
import net.daum.android.cafe.v5.domain.usecase.user.n;
import net.daum.android.cafe.v5.domain.usecase.user.o;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.H;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeCreateProfileDraft;
import net.daum.android.cafe.v5.presentation.model.OcafeEditProfileDraft;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

@Metadata(d1 = {"\u0000\u00B7\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f*\u0001X\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0003fghBQ\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010E\u001A\u00020FH\u0002J\u0016\u0010G\u001A\u00020F2\u0006\u0010H\u001A\u0002092\u0006\u0010I\u001A\u000209J\b\u0010J\u001A\u00020<H\u0002J\u000E\u0010K\u001A\u00020<H\u0082@\u00A2\u0006\u0002\u0010LJ\u0016\u0010M\u001A\u00020N2\u0006\u0010O\u001A\u00020PH\u0082@\u00A2\u0006\u0002\u0010QJ\u0016\u0010R\u001A\u00020N2\u0006\u0010O\u001A\u00020PH\u0082@\u00A2\u0006\u0002\u0010QJ\u001E\u0010S\u001A\u00020N2\u0006\u0010T\u001A\u0002092\u0006\u0010O\u001A\u00020UH\u0082@\u00A2\u0006\u0002\u0010VJ\u000E\u0010Z\u001A\u00020F2\u0006\u0010[\u001A\u000209J\u0010\u0010\\\u001A\u00020]*\u0006\u0012\u0002\b\u00030BH\u0002J\u000E\u0010^\u001A\u00020N2\u0006\u0010_\u001A\u000209J\u000E\u0010`\u001A\u00020N2\u0006\u0010a\u001A\u000209J\u000E\u0010b\u001A\u00020N2\u0006\u0010c\u001A\u00020<J\u0006\u0010d\u001A\u00020NJ\b\u0010e\u001A\u00020FH\u0002R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0011\u0010+\u001A\u00020,\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0010\u0010/\u001A\u0004\u0018\u000100X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u00101\u001A\u0004\u0018\u000102X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00103\u001A\b\u0012\u0004\u0012\u00020504\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107R\u0017\u00108\u001A\b\u0012\u0004\u0012\u00020904\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00107R\u0017\u0010;\u001A\b\u0012\u0004\u0012\u00020<04\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u00107R\u000E\u0010=\u001A\u00020<X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010>\u001A\u00020<8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b>\u0010?R\u001B\u0010@\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030B0A\u00A2\u0006\b\n\u0000\u001A\u0004\bC\u0010DR\u0010\u0010W\u001A\u00020XX\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010Y\u00A8\u0006i"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getUseTermAgreeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetUseTermAgreeUseCase;", "createUserUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/CreateUserUseCase;", "createCertifiedUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/CreateCertifiedProfileUseCase;", "modifyProfileInfoUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/ModifyProfileInfoUseCase;", "uploadUserProfileImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableUserProfileImageUseCase;", "checkToDuplicateProfileNameUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/CheckToDuplicateProfileNameUseCase;", "getUserProfileRandomImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserProfileRandomImageUseCase;", "ocafeUserStatusRepository", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/user/GetUseTermAgreeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/CreateUserUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/CreateCertifiedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/ModifyProfileInfoUseCase;Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableUserProfileImageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/CheckToDuplicateProfileNameUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserProfileRandomImageUseCase;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "getGetUseTermAgreeUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetUseTermAgreeUseCase;", "getCreateUserUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/CreateUserUseCase;", "getCreateCertifiedUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/CreateCertifiedProfileUseCase;", "getModifyProfileInfoUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/ModifyProfileInfoUseCase;", "getUploadUserProfileImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableUserProfileImageUseCase;", "getCheckToDuplicateProfileNameUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/CheckToDuplicateProfileNameUseCase;", "getGetUserProfileRandomImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserProfileRandomImageUseCase;", "getOcafeUserStatusRepository", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;", "type", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "getType", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "profileType", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "profile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "draftValidityEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$DraftValidityResult;", "getDraftValidityEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "onSuccessEvent", "", "getOnSuccessEvent", "isCafeTermsVisibleEvent", "", "cafeTermsAgreed", "isFirstCreate", "()Z", "profileDraftFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileDraft;", "getProfileDraftFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "getUseTermAgree", "Lkotlinx/coroutines/Job;", "requestCreateProfile", "nickName", "description", "needUploadImage", "uploadCurrentProfileImage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUser", "", "draft", "Lnet/daum/android/cafe/v5/presentation/model/OcafeCreateProfileDraft;", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeCreateProfileDraft;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCertifiedProfile", "updateProfileInfo", "profileId", "Lnet/daum/android/cafe/v5/presentation/model/OcafeEditProfileDraft;", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeEditProfileDraft;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profileErrorHandler", "net/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$profileErrorHandler$1", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$profileErrorHandler$1;", "updateImageUrl", "imageUrl", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/OcafeProfileCreateRequestModel;", "updateDescription", "desc", "updateDraftProfileName", "name", "updateCafeTermAgree", "agree", "fetchTableRandomProfileImage", "checkDraftValidity", "DraftValidityResult", "NicknameValidity", "Type", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCreateOrEditViewModel extends CafeStateViewModel {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Create", "Edit", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Type extends Enum {
        private static final a $ENTRIES;
        private static final Type[] $VALUES;
        public static final enum Type Create;
        public static final enum Type Edit;

        private static final Type[] $values() [...] // Inlined contents

        static {
            Type.Create = new Type("Create", 0);
            Type.Edit = new Type("Edit", 1);
            Type[] arr_ocafeProfileCreateOrEditViewModel$Type = {Type.Create, Type.Edit};
            Type.$VALUES = arr_ocafeProfileCreateOrEditViewModel$Type;
            A.checkNotNullParameter(arr_ocafeProfileCreateOrEditViewModel$Type, "entries");
            Type.$ENTRIES = new EnumEntriesList(arr_ocafeProfileCreateOrEditViewModel$Type);
        }

        private Type(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return Type.$ENTRIES;
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
            return (Type[])Type.$VALUES.clone();
        }
    }

    public static final int $stable = 8;
    public final Type A;
    public final OcafeProfile B;
    public final r C;
    public final r D;
    public final r E;
    public boolean F;
    public final t G;
    public final x H;
    public final r0 r;
    public final n s;
    public final d t;
    public final c u;
    public final net.daum.android.cafe.v5.domain.usecase.user.r v;
    public final b w;
    public final net.daum.android.cafe.v5.domain.usecase.user.a x;
    public final o y;
    public final T z;

    public OcafeProfileCreateOrEditViewModel(r0 r00, n n0, d d0, c c0, net.daum.android.cafe.v5.domain.usecase.user.r r0, b b0, net.daum.android.cafe.v5.domain.usecase.user.a a0, o o0, T t0) {
        A.checkNotNullParameter(r00, "handle");
        String s3;
        String s2;
        String s1;
        OcafeCreateProfileDraft ocafeCreateProfileDraft0;
        A.checkNotNullParameter(n0, "getUseTermAgreeUseCase");
        A.checkNotNullParameter(d0, "createUserUseCase");
        A.checkNotNullParameter(c0, "createCertifiedUseCase");
        A.checkNotNullParameter(r0, "modifyProfileInfoUseCase");
        A.checkNotNullParameter(b0, "uploadUserProfileImageUseCase");
        A.checkNotNullParameter(a0, "checkToDuplicateProfileNameUseCase");
        A.checkNotNullParameter(o0, "getUserProfileRandomImageUseCase");
        A.checkNotNullParameter(t0, "ocafeUserStatusRepository");
        super(null, 1, null);
        this.r = r00;
        this.s = n0;
        this.t = d0;
        this.u = c0;
        this.v = r0;
        this.w = b0;
        this.x = a0;
        this.y = o0;
        this.z = t0;
        Object object0 = r00.get("EXTRA_TYPE");
        A.checkNotNull(object0);
        this.A = (Type)object0;
        ProfileType profileType0 = (ProfileType)r00.get("EXTRA_PROFILE_TYPE");
        OcafeProfile ocafeProfile0 = (OcafeProfile)r00.get("EXTRA_PROFILE");
        int v = 0;
        if(ocafeProfile0 == null) {
            ocafeProfile0 = null;
        }
        else if(ocafeProfile0.getStatus() == ProfileStatusModel.TEMPORARY_RESTRICTED) {
            this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.alert_cannot_edit_temporary_restricted_profile, new Object[0]), H.INSTANCE, null, false, 0, 0, 60, null));
        }
        this.B = ocafeProfile0;
        CafeFlow.Companion cafeFlow$Companion0 = CafeFlow.Companion;
        this.C = CafeFlow.Companion.sharedFlow$default(cafeFlow$Companion0, 0, 0, null, 7, null);
        this.D = CafeFlow.Companion.sharedFlow$default(cafeFlow$Companion0, 0, 0, null, 7, null);
        this.E = CafeFlow.Companion.sharedFlow$default(cafeFlow$Companion0, 0, 0, null, 7, null);
        ProfileType profileType1 = ProfileType.PUBLIC;
        if(profileType0 == profileType1 && ((Type)object0) == Type.Create) {
            v = 1;
        }
        this.F = v ^ 1;
        String s = "";
        switch(v.$EnumSwitchMapping$0[((Type)object0).ordinal()]) {
            case 1: {
                ocafeCreateProfileDraft0 = new OcafeCreateProfileDraft();
                ocafeCreateProfileDraft0.setProfileType(profileType0);
                break;
            }
            case 2: {
                ocafeCreateProfileDraft0 = new OcafeEditProfileDraft();
                if(ocafeProfile0 == null) {
                    s1 = "";
                }
                else {
                    s1 = ocafeProfile0.getProfileId();
                    if(s1 == null) {
                        s1 = "";
                    }
                }
                ((OcafeEditProfileDraft)ocafeCreateProfileDraft0).setProfileId(s1);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        if(ocafeProfile0 == null) {
            s2 = "";
        }
        else {
            s2 = ocafeProfile0.getNickname();
            if(s2 == null) {
                s2 = "";
            }
        }
        ocafeCreateProfileDraft0.setName(s2);
        if(ocafeProfile0 == null) {
            s3 = "";
        }
        else {
            s3 = ocafeProfile0.getIntroduction();
            if(s3 == null) {
                s3 = "";
            }
        }
        ocafeCreateProfileDraft0.setDescription(s3);
        if(ocafeProfile0 != null) {
            OcafeImage ocafeImage0 = ocafeProfile0.getImage();
            if(ocafeImage0 != null) {
                String s4 = ocafeImage0.getOrigin();
                if(s4 != null) {
                    s = s4;
                }
            }
        }
        ocafeCreateProfileDraft0.setProfileImageUrl(s);
        this.G = cafeFlow$Companion0.stateFlow(ocafeCreateProfileDraft0);
        if(profileType0 == profileType1 && ((Type)object0) == Type.Create) {
            CafeStateViewModel.launch$default(this, null, new OcafeProfileCreateOrEditViewModel.getUseTermAgree.1(this, null), 1, null);
        }
        this.H = new x(this);
    }

    public static final N0 access$checkDraftValidity(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0) {
        ocafeProfileCreateOrEditViewModel0.getClass();
        return CafeStateViewModel.launch$default(ocafeProfileCreateOrEditViewModel0, null, new OcafeProfileCreateOrEditViewModel.checkDraftValidity.1(ocafeProfileCreateOrEditViewModel0, null), 1, null);
    }

    public static final Object access$createCertifiedProfile(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, OcafeCreateProfileDraft ocafeCreateProfileDraft0, kotlin.coroutines.d d0) {
        ocafeProfileCreateOrEditViewModel0.getClass();
        OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0 = new OcafeProfileCreateRequestModel(ocafeCreateProfileDraft0.getName(), ocafeCreateProfileDraft0.getDescription(), ocafeCreateProfileDraft0.getProfileImageUrl());
        Object object0 = CafeAsyncStateFlow.collectWithState$default(ocafeProfileCreateOrEditViewModel0, ocafeProfileCreateOrEditViewModel0.onSuccess(ocafeProfileCreateOrEditViewModel0.onError(ocafeProfileCreateOrEditViewModel0.u.invoke(ocafeProfileCreateRequestModel0), ocafeProfileCreateOrEditViewModel0.H), new OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2(ocafeProfileCreateOrEditViewModel0, null)), null, d0, 1, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$createUser(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, OcafeCreateProfileDraft ocafeCreateProfileDraft0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.createUser.1 ocafeProfileCreateOrEditViewModel$createUser$10;
        ocafeProfileCreateOrEditViewModel0.getClass();
        if(d0 instanceof OcafeProfileCreateOrEditViewModel.createUser.1) {
            ocafeProfileCreateOrEditViewModel$createUser$10 = (OcafeProfileCreateOrEditViewModel.createUser.1)d0;
            int v = ocafeProfileCreateOrEditViewModel$createUser$10.label;
            if((v & 0x80000000) == 0) {
                ocafeProfileCreateOrEditViewModel$createUser$10 = new OcafeProfileCreateOrEditViewModel.createUser.1(ocafeProfileCreateOrEditViewModel0, d0);
            }
            else {
                ocafeProfileCreateOrEditViewModel$createUser$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeProfileCreateOrEditViewModel$createUser$10 = new OcafeProfileCreateOrEditViewModel.createUser.1(ocafeProfileCreateOrEditViewModel0, d0);
        }
        Object object0 = ocafeProfileCreateOrEditViewModel$createUser$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeProfileCreateOrEditViewModel$createUser$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0 = new OcafeProfileCreateRequestModel(ocafeCreateProfileDraft0.getName(), ocafeCreateProfileDraft0.getDescription(), ocafeCreateProfileDraft0.getProfileImageUrl());
                h h0 = ocafeProfileCreateOrEditViewModel0.onSuccess(ocafeProfileCreateOrEditViewModel0.onError(ocafeProfileCreateOrEditViewModel0.t.invoke(ocafeProfileCreateRequestModel0), ocafeProfileCreateOrEditViewModel0.H), new OcafeProfileCreateOrEditViewModel.createUser.2(ocafeProfileCreateOrEditViewModel0, null));
                ocafeProfileCreateOrEditViewModel$createUser$10.L$0 = null;
                ocafeProfileCreateOrEditViewModel$createUser$10.label = 1;
                if(CafeAsyncStateFlow.collectWithState$default(ocafeProfileCreateOrEditViewModel0, h0, null, ocafeProfileCreateOrEditViewModel$createUser$10, 1, null) != object1) {
                    goto label_26;
                }
                break;
            }
            case 1: {
                ocafeCreateProfileDraft0 = (OcafeCreateProfileDraft)ocafeProfileCreateOrEditViewModel$createUser$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_26:
                ocafeProfileCreateOrEditViewModel$createUser$10.L$0 = null;
                ocafeProfileCreateOrEditViewModel$createUser$10.label = 2;
                if(ocafeProfileCreateOrEditViewModel0.z.fetchOcafeUserState(ocafeProfileCreateOrEditViewModel$createUser$10) != object1) {
                    return L.INSTANCE;
                }
                break;
            }
            case 2: {
                OcafeCreateProfileDraft ocafeCreateProfileDraft1 = (OcafeCreateProfileDraft)ocafeProfileCreateOrEditViewModel$createUser$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final boolean access$getCafeTermsAgreed$p(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0) {
        return ocafeProfileCreateOrEditViewModel0.F;
    }

    public static final OcafeProfile access$getProfile$p(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0) {
        return ocafeProfileCreateOrEditViewModel0.B;
    }

    // 去混淆评级： 低(20)
    public static final boolean access$needUploadImage(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0) {
        return kotlin.text.T.isBlank(((OcafeProfileDraft)ocafeProfileCreateOrEditViewModel0.invoke(ocafeProfileCreateOrEditViewModel0.G)).getProfileImageUrl()) ? false : !V.isHttpScheme(((OcafeProfileDraft)ocafeProfileCreateOrEditViewModel0.invoke(ocafeProfileCreateOrEditViewModel0.G)).getProfileImageUrl());
    }

    public static final void access$setCafeTermsAgreed$p(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, boolean z) {
        ocafeProfileCreateOrEditViewModel0.F = z;
    }

    public static final Object access$updateProfileInfo(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, String s, OcafeEditProfileDraft ocafeEditProfileDraft0, kotlin.coroutines.d d0) {
        ocafeProfileCreateOrEditViewModel0.getClass();
        OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0 = new OcafeProfileCreateRequestModel(ocafeEditProfileDraft0.getName(), ocafeEditProfileDraft0.getDescription(), ocafeEditProfileDraft0.getProfileImageUrl());
        Object object0 = CafeAsyncStateFlow.collectWithState$default(ocafeProfileCreateOrEditViewModel0, ocafeProfileCreateOrEditViewModel0.onSuccess(ocafeProfileCreateOrEditViewModel0.onError(ocafeProfileCreateOrEditViewModel0.v.invoke(s, ocafeProfileCreateRequestModel0), ocafeProfileCreateOrEditViewModel0.H), new OcafeProfileCreateOrEditViewModel.updateProfileInfo.2(ocafeProfileCreateOrEditViewModel0, s, null)), null, d0, 1, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$uploadCurrentProfileImage(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1 ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10;
        ocafeProfileCreateOrEditViewModel0.getClass();
        if(d0 instanceof OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1) {
            ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10 = (OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1)d0;
            int v = ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.label;
            if((v & 0x80000000) == 0) {
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10 = new OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1(ocafeProfileCreateOrEditViewModel0, d0);
            }
            else {
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10 = new OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1(ocafeProfileCreateOrEditViewModel0, d0);
        }
        Object object0 = ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Image uploadInfoModel$Image0 = new Image(((OcafeProfileDraft)ocafeProfileCreateOrEditViewModel0.invoke(ocafeProfileCreateOrEditViewModel0.G)).getProfileImageUrl(), 0, 2, null);
                h h0 = ocafeProfileCreateOrEditViewModel0.onSuccess(ocafeProfileCreateOrEditViewModel0.w.invoke(uploadInfoModel$Image0), new OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.2(ocafeProfileCreateOrEditViewModel0, null));
                OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage..inlined.firstState.1 ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$$inlined$firstState$10 = new OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage..inlined.firstState.1(null);
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.L$0 = null;
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.L$1 = null;
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.I$0 = 0;
                ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.label = 1;
                object0 = j.first(h0, ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$$inlined$firstState$10, ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10);
                return object0 != object1 ? O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0))) : object1;
            }
            case 1: {
                h h1 = (h)ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.L$1;
                String s = (String)ocafeProfileCreateOrEditViewModel$uploadCurrentProfileImage$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0)));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final void fetchTableRandomProfileImage() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.y.invoke(), new p(null) {
            Object L$0;
            int label;

            {
                OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.fetchTableRandomProfileImage.1(OcafeProfileCreateOrEditViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeRandomImageModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OcafeRandomImageModel ocafeRandomImageModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.fetchTableRandomProfileImage.1)this.create(ocafeRandomImageModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeRandomImageModel ocafeRandomImageModel0 = (OcafeRandomImageModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Object object2 = ((OcafeProfileDraft)OcafeProfileCreateOrEditViewModel.this.invoke(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow())).copyObj();
                        A.checkNotNull(object2, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft<*>");
                        ((OcafeProfileDraft)object2).setProfileImageUrl(ocafeRandomImageModel0.getImageUrl());
                        this.L$0 = null;
                        this.label = 1;
                        return OcafeProfileCreateOrEditViewModel.this.emit(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow(), ((OcafeProfileDraft)object2), this) == object1 ? object1 : L.INSTANCE;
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

    public final net.daum.android.cafe.v5.domain.usecase.user.a getCheckToDuplicateProfileNameUseCase() {
        return this.x;
    }

    public final c getCreateCertifiedUseCase() {
        return this.u;
    }

    public final d getCreateUserUseCase() {
        return this.t;
    }

    public final r getDraftValidityEvent() {
        return this.C;
    }

    public final n getGetUseTermAgreeUseCase() {
        return this.s;
    }

    public final o getGetUserProfileRandomImageUseCase() {
        return this.y;
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final net.daum.android.cafe.v5.domain.usecase.user.r getModifyProfileInfoUseCase() {
        return this.v;
    }

    public final T getOcafeUserStatusRepository() {
        return this.z;
    }

    public final r getOnSuccessEvent() {
        return this.D;
    }

    public final t getProfileDraftFlow() {
        return this.G;
    }

    public final Type getType() {
        return this.A;
    }

    public final b getUploadUserProfileImageUseCase() {
        return this.w;
    }

    public final r isCafeTermsVisibleEvent() {
        return this.E;
    }

    public final N0 requestCreateProfile(String s, String s1) {
        A.checkNotNullParameter(s, "nickName");
        A.checkNotNullParameter(s1, "description");
        return CafeStateViewModel.launch$default(this, null, new p(s, s1, null) {
            final String $description;
            final String $nickName;
            int label;

            {
                OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
                this.$nickName = s;
                this.$description = s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.requestCreateProfile.1(OcafeProfileCreateOrEditViewModel.this, this.$nickName, this.$description, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.requestCreateProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(OcafeProfileCreateOrEditViewModel.access$needUploadImage(OcafeProfileCreateOrEditViewModel.this)) {
                            this.label = 1;
                            object0 = OcafeProfileCreateOrEditViewModel.access$uploadCurrentProfileImage(OcafeProfileCreateOrEditViewModel.this, this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_12;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                    label_12:
                        if(!((Boolean)object0).booleanValue()) {
                            return L.INSTANCE;
                        }
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.requestCreateProfile.1.1 ocafeProfileCreateOrEditViewModel$requestCreateProfile$1$10 = new l(this.$nickName, this.$description, null) {
                    final String $description;
                    final String $nickName;
                    Object L$0;
                    int label;

                    {
                        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
                        this.$nickName = s;
                        this.$description = s1;
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.requestCreateProfile.1.1(OcafeProfileCreateOrEditViewModel.this, this.$nickName, this.$description, d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.requestCreateProfile.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                Object object2 = OcafeProfileCreateOrEditViewModel.this.invoke(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow());
                                ((OcafeProfileDraft)object2).setName(kotlin.text.T.trim(this.$nickName).toString());
                                ((OcafeProfileDraft)object2).setDescription(this.$description);
                                if(!(((OcafeProfileDraft)object2) instanceof OcafeCreateProfileDraft)) {
                                    goto label_22;
                                }
                                ProfileType profileType0 = ((OcafeCreateProfileDraft)(((OcafeProfileDraft)object2))).getProfileType();
                                switch((profileType0 == null ? -1 : y.$EnumSwitchMapping$0[profileType0.ordinal()])) {
                                    case 1: {
                                        goto label_14;
                                    }
                                    case 2: {
                                        goto label_18;
                                    }
                                }
                                return L.INSTANCE;
                            label_14:
                                this.L$0 = i.nullOutSpilledVariable(((OcafeProfileDraft)object2));
                                this.label = 1;
                                if(OcafeProfileCreateOrEditViewModel.access$createUser(OcafeProfileCreateOrEditViewModel.this, ((OcafeCreateProfileDraft)(((OcafeProfileDraft)object2))), this) != object1) {
                                    net.daum.android.cafe.external.tiara.t.click$default(Section.table, Page.member_profile_create, Layer.open_done_btn, null, null, null, 56, null);
                                    return L.INSTANCE;
                                }
                                return object1;
                            label_18:
                                this.L$0 = i.nullOutSpilledVariable(((OcafeProfileDraft)object2));
                                this.label = 2;
                                if(OcafeProfileCreateOrEditViewModel.access$createCertifiedProfile(OcafeProfileCreateOrEditViewModel.this, ((OcafeCreateProfileDraft)(((OcafeProfileDraft)object2))), this) == object1) {
                                    return object1;
                                label_22:
                                    if(((OcafeProfileDraft)object2) instanceof OcafeEditProfileDraft) {
                                        String s = ((OcafeEditProfileDraft)(((OcafeProfileDraft)object2))).getProfileId();
                                        this.L$0 = i.nullOutSpilledVariable(((OcafeProfileDraft)object2));
                                        this.label = 3;
                                        if(OcafeProfileCreateOrEditViewModel.access$updateProfileInfo(OcafeProfileCreateOrEditViewModel.this, s, ((OcafeEditProfileDraft)(((OcafeProfileDraft)object2))), this) == object1) {
                                            return object1;
                                        }
                                    }
                                    return L.INSTANCE;
                                }
                                break;
                            }
                            case 1: {
                                OcafeProfileDraft ocafeProfileDraft1 = (OcafeProfileDraft)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                net.daum.android.cafe.external.tiara.t.click$default(Section.table, Page.member_profile_create, Layer.open_done_btn, null, null, null, 56, null);
                                return L.INSTANCE;
                            }
                            case 2: {
                                OcafeProfileDraft ocafeProfileDraft2 = (OcafeProfileDraft)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 3: {
                                OcafeProfileDraft ocafeProfileDraft0 = (OcafeProfileDraft)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        net.daum.android.cafe.external.tiara.t.click$default(Section.table, Page.member_profile_create, Layer.verify_done_btn, null, null, null, 56, null);
                        return L.INSTANCE;
                    }
                };
                this.label = 2;
                return CafeStateViewModel.showLoadingWith$default(OcafeProfileCreateOrEditViewModel.this, 0L, ocafeProfileCreateOrEditViewModel$requestCreateProfile$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final void updateCafeTermAgree(boolean z) {
        this.F = z;
        CafeStateViewModel.launch$default(this, null, new OcafeProfileCreateOrEditViewModel.checkDraftValidity.1(this, null), 1, null);
    }

    public final void updateDescription(String s) {
        A.checkNotNullParameter(s, "desc");
        ((OcafeProfileDraft)this.invoke(this.G)).setDescription(s);
    }

    public final void updateDraftProfileName(String s) {
        A.checkNotNullParameter(s, "name");
        ((OcafeProfileDraft)this.invoke(this.G)).setName(s);
        CafeStateViewModel.launch$default(this, null, new OcafeProfileCreateOrEditViewModel.checkDraftValidity.1(this, null), 1, null);
    }

    public final N0 updateImageUrl(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $imageUrl;
            int label;

            {
                OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
                this.$imageUrl = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.updateImageUrl.1(OcafeProfileCreateOrEditViewModel.this, this.$imageUrl, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.updateImageUrl.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Object object2 = ((OcafeProfileDraft)OcafeProfileCreateOrEditViewModel.this.invoke(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow())).copyObj();
                        A.checkNotNull(object2, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft<*>");
                        ((OcafeProfileDraft)object2).setProfileImageUrl(this.$imageUrl);
                        this.label = 1;
                        if(OcafeProfileCreateOrEditViewModel.this.emit(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow(), ((OcafeProfileDraft)object2), this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OcafeProfileCreateOrEditViewModel.access$checkDraftValidity(OcafeProfileCreateOrEditViewModel.this);
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

