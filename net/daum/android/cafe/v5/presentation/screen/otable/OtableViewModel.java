package net.daum.android.cafe.v5.presentation.screen.otable;

import Kc.a;
import Kc.e;
import Kc.f;
import O7.d;
import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.data.repository.x;
import net.daum.android.cafe.v5.domain.feature.o;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OtableDetailsModel;
import net.daum.android.cafe.v5.domain.model.OtableHomeModel;
import net.daum.android.cafe.v5.domain.model.OtableReadHomeModel;
import net.daum.android.cafe.v5.domain.usecase.home.JoinTableUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.g;
import net.daum.android.cafe.v5.domain.usecase.user.h;
import net.daum.android.cafe.v5.domain.usecase.user.u;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.H;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Certified;
import net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Public;
import net.daum.android.cafe.v5.presentation.model.JoinedProfileType;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OtableDetails;
import net.daum.android.cafe.v5.presentation.model.OtableDetailsKt;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.OtableReadHome;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserStatus;
import net.daum.android.cafe.v5.presentation.model.UserTableSettings;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.AdminDeletedTableAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.NoLoginUserAccessCertifiedTable;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TableNotFound;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TemporaryRestrictedTableAccess;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.UserNotJoinedCertifiedTable;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;
import net.daum.android.cafe.v5.presentation.screen.otable.enter.b;
import net.daum.android.cafe.v5.presentation.screen.otable.enter.c;
import net.daum.android.cafe.v5.presentation.screen.view.s;

@Metadata(d1 = {"\u0000\u00A4\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005BY\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0019\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0006\u0010R\u001A\u00020IJ\u0010\u0010V\u001A\u00020W2\b\b\u0002\u0010X\u001A\u00020FJ\f\u0010Y\u001A\u00020W*\u00020ZH\u0002J\u0006\u0010[\u001A\u00020WJ\u000E\u0010\\\u001A\u00020\u001E2\u0006\u0010J\u001A\u00020IJ\u0010\u0010]\u001A\u00020W2\u0006\u0010J\u001A\u00020IH\u0002J\u0010\u0010^\u001A\u00020\u001E2\u0006\u00108\u001A\u000209H\u0002J\u0006\u0010_\u001A\u00020WJ\u0010\u0010`\u001A\u0004\u0018\u00010IH\u0082@\u00A2\u0006\u0002\u0010aJ\u000E\u0010b\u001A\u00020W2\u0006\u0010c\u001A\u00020dJ\u0010\u0010e\u001A\u00020W2\u0006\u0010c\u001A\u00020dH\u0002J\u0016\u0010f\u001A\u00020\u001E2\u0006\u0010c\u001A\u00020dH\u0082@\u00A2\u0006\u0002\u0010gJ\u0010\u0010h\u001A\u00020F2\u0006\u0010i\u001A\u00020jH\u0016J$\u0010k\u001A\u00020\u001E2\u001C\u0010l\u001A\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001E0mj\b\u0012\u0004\u0012\u00020#`nJ&\u0010o\u001A\u00020\u001E2\u001C\u0010p\u001A\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001E0mj\b\u0012\u0004\u0012\u00020#`nH\u0002J\u0006\u0010q\u001A\u00020\u001EJ\u0006\u0010r\u001A\u00020WJ\u000E\u0010s\u001A\u00020\u001E2\u0006\u0010t\u001A\u00020\'J\u0010\u0010u\u001A\u00020\u001E2\b\u0010v\u001A\u0004\u0018\u00010wJ\u0006\u0010x\u001A\u00020wJ\u0018\u0010y\u001A\u00020\u001E2\u0010\u0010z\u001A\f\u0012\u0004\u0012\u00020\u001E0{j\u0002`|J\u0018\u0010}\u001A\u00020\u001E2\u0010\u0010z\u001A\f\u0012\u0004\u0012\u00020\u001E0{j\u0002`|J2\u0010~\u001A\u00020\u001E2\"\u0010z\u001A\u001E\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001E0\u007F\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010mj\u0003`\u0081\u0001H\u0002\u00A2\u0006\u0003\u0010\u0082\u0001J\u0006\u0010)\u001A\u00020\u001EJ2\u0010\u0083\u0001\u001A\u00020\u001E2\b\u0010\u0084\u0001\u001A\u00030\u0085\u00012\u001C\u0010p\u001A\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001E0mj\b\u0012\u0004\u0012\u00020#`nH\u0096\u0001J\u000F\u0010\u0086\u0001\u001A\u00020\u001EH\u0096A\u00A2\u0006\u0002\u0010aJ\u000F\u0010\u0087\u0001\u001A\u00020FH\u0096A\u00A2\u0006\u0002\u0010aJ\u0014\u0010\u0088\u0001\u001A\u00020\u001E2\b\u0010\u0084\u0001\u001A\u00030\u0085\u0001H\u0096\u0001J\"\u0010\u0089\u0001\u001A\u00020\u001E2\u0016\u0010\u008A\u0001\u001A\u0011\u0012\u0005\u0012\u00030\u008B\u0001\u0012\u0004\u0012\u00020\u001E\u0018\u00010mH\u0096\u0001R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0019\u0010!\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0017\u0010&\u001A\b\u0012\u0004\u0012\u00020\'0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010 R\u0017\u0010)\u001A\b\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010 R\u0016\u0010+\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"X\u0082\u0004\u00A2\u0006\u0002\n\u0000R!\u0010,\u001A\b\u0012\u0004\u0012\u00020.0-8VX\u0096\u0084\u0002\u00A2\u0006\f\n\u0004\b1\u00102\u001A\u0004\b/\u00100R\u001B\u00103\u001A\u0002048FX\u0086\u0084\u0002\u00A2\u0006\f\n\u0004\b7\u00102\u001A\u0004\b5\u00106R\u001B\u00108\u001A\u0002098FX\u0086\u0084\u0002\u00A2\u0006\f\n\u0004\b<\u00102\u001A\u0004\b:\u0010;R\u0011\u0010=\u001A\u00020>8F\u00A2\u0006\u0006\u001A\u0004\b?\u0010@R\u0011\u0010A\u001A\u00020B8F\u00A2\u0006\u0006\u001A\u0004\bC\u0010DR\u0011\u0010E\u001A\u00020F8F\u00A2\u0006\u0006\u001A\u0004\bE\u0010GR(\u0010J\u001A\u0004\u0018\u00010I2\b\u0010H\u001A\u0004\u0018\u00010I8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010O\u001A\b\u0012\u0004\u0012\u00020P0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\bQ\u0010 R\u0017\u0010S\u001A\b\u0012\u0004\u0012\u00020T0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\bU\u0010 R\u001B\u0010\u008C\u0001\u001A\t\u0012\u0005\u0012\u00030\u008B\u00010\"X\u0096\u0005\u00A2\u0006\u0007\u001A\u0005\b\u008D\u0001\u0010%\u00A8\u0006\u008E\u0001"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getOtableHomeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableHomeUseCase;", "getOtableDetailsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableDetailsUseCase;", "getIsTableEnteredUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetIsTableEnteredUseCase;", "setIsTableEnteredUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/SetIsTableEnteredUseCase;", "addLatestVisitedTableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/AddLatestVisitedTableUseCase;", "getOcafeCertifiedProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeCertifiedProfileUseCase;", "joinTableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/JoinTableUseCase;", "signatureFeature", "Lnet/daum/android/cafe/v5/domain/feature/SignatureFeature;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableHomeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableDetailsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetIsTableEnteredUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/SetIsTableEnteredUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/AddLatestVisitedTableUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeCertifiedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/JoinTableUseCase;Lnet/daum/android/cafe/v5/domain/feature/SignatureFeature;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "goToProfileSelectEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getGoToProfileSelectEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "reloadProfileDataEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "getReloadProfileDataEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "setDrawerLockModeEvent", "", "getSetDrawerLockModeEvent", "requestIdentityVerificationEvent", "getRequestIdentityVerificationEvent", "tableLocalProfileFlow", "representProfileFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeRepresentationProfile;", "getRepresentProfileFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "representProfileFlow$delegate", "Lkotlin/Lazy;", "startFragmentData", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType;", "getStartFragmentData", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableFragmentType;", "startFragmentData$delegate", "tableId", "", "getTableId", "()J", "tableId$delegate", "table", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "isOtableHomeFetched", "", "()Z", "value", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "otableHome", "getOtableHome", "()Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "setOtableHome", "(Lnet/daum/android/cafe/v5/presentation/model/OtableHome;)V", "otableEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableEvent;", "getOtableEvent", "requireOtableHome", "otableEnterEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/enter/OtableEnterAction;", "getOtableEnterEvent", "fetchOtableHome", "Lkotlinx/coroutines/Job;", "syncDigitalCard", "fetchIsTableEntered", "Lnet/daum/android/cafe/v5/presentation/screen/otable/enter/OtableEnterType$CanEnter;", "setTableEntered", "onEnter", "setSignature", "addLatestVisitedTable", "fetchOtableDetails", "loadOtableHomeWithUserSettingsIfNeeded", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestJoinTable", "profileId", "", "requestCertifiedProfile", "fetchCertifiedProfile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAuthError", "ocafeError", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "checkProfile", "doOnNext", "Lkotlin/Function1;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "checkCertifiedProfile", "doOnCompletedWithProfile", "requestProfileData", "updateJoinedProfile", "setDrawerLockMode", "lockMode", "setFavoriteState", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getFavoriteState", "canWritePostAndDoNext", "doNext", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "canWriteCommentAndDoNext", "canIdentifyVerificationAndDoNext", "Lkotlin/coroutines/Continuation;", "", "Lnet/daum/android/cafe/extension/CafeSuspendAction;", "(Lkotlin/jvm/functions/Function1;)V", "checkPublicProfile", "param", "Lnet/daum/android/cafe/v5/data/repository/CheckProfileParam;", "fetchOcafeUserState", "hasNotProfile", "postUserStatusEvent", "requestPublicProfile", "doIfNeedProfile", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "userStatusFlow", "getUserStatusFlow", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableViewModel extends CafeStateViewModel implements T {
    public static final int $stable = 8;
    public final OcafeUserStatusController A;
    public final r B;
    public final t C;
    public final r D;
    public final r E;
    public final t F;
    public final l G;
    public final l H;
    public final l I;
    public final r J;
    public final r K;
    public final r0 r;
    public final f s;
    public final e t;
    public final g u;
    public final u v;
    public final a w;
    public final h x;
    public final JoinTableUseCase y;
    public final o z;

    public OtableViewModel(r0 r00, f f0, e e0, g g0, u u0, a a0, h h0, JoinTableUseCase joinTableUseCase0, o o0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(f0, "getOtableHomeUseCase");
        A.checkNotNullParameter(e0, "getOtableDetailsUseCase");
        A.checkNotNullParameter(g0, "getIsTableEnteredUseCase");
        A.checkNotNullParameter(u0, "setIsTableEnteredUseCase");
        A.checkNotNullParameter(a0, "addLatestVisitedTableUseCase");
        A.checkNotNullParameter(h0, "getOcafeCertifiedProfileUseCase");
        A.checkNotNullParameter(joinTableUseCase0, "joinTableUseCase");
        A.checkNotNullParameter(o0, "signatureFeature");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super(null, 1, null);
        this.r = r00;
        this.s = f0;
        this.t = e0;
        this.u = g0;
        this.v = u0;
        this.w = a0;
        this.x = h0;
        this.y = joinTableUseCase0;
        this.z = o0;
        this.A = ocafeUserStatusController0;
        this.B = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.C = CafeFlow.Companion.stateFlow();
        this.D = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.E = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.F = CafeFlow.Companion.stateFlow();
        this.G = n.lazy(new M(this, 0));
        this.H = n.lazy(new M(this, 3));
        this.I = n.lazy(new M(this, 4));
        this.J = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.K = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);

        @d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel$representProfileFlow$2$1", f = "OtableViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeRepresentationProfile;", "userStatus", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "localProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.representProfileFlow.2.1 extends SuspendLambda implements q {
            Object L$0;
            Object L$1;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.representProfileFlow.2.1(kotlin.coroutines.d d0) {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((UserStatus)object0), ((OcafeProfile)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(UserStatus userStatus0, OcafeProfile ocafeProfile0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.representProfileFlow.2.1 otableViewModel$representProfileFlow$2$10 = new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.representProfileFlow.2.1(d0);
                otableViewModel$representProfileFlow$2$10.L$0 = userStatus0;
                otableViewModel$representProfileFlow$2$10.L$1 = ocafeProfile0;
                return otableViewModel$representProfileFlow$2$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                UserStatus userStatus0 = (UserStatus)this.L$0;
                OcafeProfile ocafeProfile0 = (OcafeProfile)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return net.daum.android.cafe.v5.presentation.screen.view.t.Companion.from(userStatus0, ocafeProfile0);
            }
        }

    }

    public static final Object access$fetchCertifiedProfile(OtableViewModel otableViewModel0, String s, kotlin.coroutines.d d0) {
        OcafeProfile ocafeProfile0 = (OcafeProfile)((i)otableViewModel0.F).getValue();
        if(A.areEqual((ocafeProfile0 == null ? null : ocafeProfile0.getProfileId()), s)) {
            return L.INSTANCE;
        }
        Object object0 = CafeAsyncStateFlow.collectWithState$default(otableViewModel0, otableViewModel0.onSuccess(otableViewModel0.x.invoke(s), new OtableViewModel.fetchCertifiedProfile.2(otableViewModel0, null)), null, d0, 1, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final N0 access$fetchIsTableEntered(OtableViewModel otableViewModel0, net.daum.android.cafe.v5.presentation.screen.otable.enter.h h0) {
        otableViewModel0.getClass();
        return CafeStateViewModel.launch$default(otableViewModel0, null, new OtableViewModel.fetchIsTableEntered.1(otableViewModel0, h0, null), 1, null);
    }

    public static final g access$getGetIsTableEnteredUseCase$p(OtableViewModel otableViewModel0) {
        return otableViewModel0.u;
    }

    public static final o access$getSignatureFeature$p(OtableViewModel otableViewModel0) {
        return otableViewModel0.z;
    }

    public static final t access$getTableLocalProfileFlow$p(OtableViewModel otableViewModel0) {
        return otableViewModel0.F;
    }

    public static final Object access$loadOtableHomeWithUserSettingsIfNeeded(OtableViewModel otableViewModel0, kotlin.coroutines.d d0) {
        OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1 otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10;
        otableViewModel0.getClass();
        if(d0 instanceof OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1) {
            otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10 = (OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1)d0;
            int v = otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.label;
            if((v & 0x80000000) == 0) {
                otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10 = new OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1(otableViewModel0, d0);
            }
            else {
                otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10 = new OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1(otableViewModel0, d0);
        }
        Object object0 = otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                OtableHome otableHome0 = otableViewModel0.getOtableHome();
                if((otableHome0 == null ? null : otableHome0.getUserTableSettings()) == null) {
                    long v1 = otableViewModel0.getTableId();
                    kotlinx.coroutines.flow.h h0 = otableViewModel0.t.invoke(v1);
                    OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded..inlined.firstState.1 otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$$inlined$firstState$10 = new OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded..inlined.firstState.1(null);
                    otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.L$0 = null;
                    otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.I$0 = 0;
                    otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.label = 1;
                    object0 = j.first(h0, otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$$inlined$firstState$10, otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_28;
                }
                break;
            }
            case 1: {
                kotlinx.coroutines.flow.h h1 = (kotlinx.coroutines.flow.h)otableViewModel$loadOtableHomeWithUserSettingsIfNeeded$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_28:
                if(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0))) {
                    otableViewModel0.setOtableHome(OtableDetails.Companion.from(((OtableDetailsModel)((Success)(((CafeAsyncState)object0))).getData())).toOtableHome());
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return otableViewModel0.getOtableHome();
    }

    public static final N0 access$requestCertifiedProfile(OtableViewModel otableViewModel0, String s) {
        otableViewModel0.getClass();
        return CafeStateViewModel.launch$default(otableViewModel0, null, new OtableViewModel.requestCertifiedProfile.1(otableViewModel0, s, null), 1, null);
    }

    public final void canWriteCommentAndDoNext(U7.a a0) {
        A.checkNotNullParameter(a0, "doNext");
        this.checkProfile(new net.daum.android.cafe.v5.presentation.screen.otable.L(this, new U7.l(a0, null) {
            final U7.a $doNext;
            Object L$0;
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                this.$doNext = a0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.canWriteCommentAndDoNext.1(OtableViewModel.this, this.$doNext, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.canWriteCommentAndDoNext.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = OtableViewModel.access$loadOtableHomeWithUserSettingsIfNeeded(OtableViewModel.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        OtableHome otableHome0 = (OtableHome)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(((OtableHome)object0) == null) {
                    return L.INSTANCE;
                }
                if(((OtableHome)object0).getCanWriteIfNotSuspended()) {
                    this.$doNext.invoke();
                }
                else {
                    E e0 = new E(OcafeError.Companion.message(Z0.OtableDetailsFragment_alert_message_only_unsuspended_profile, new Object[0]), null, null, false, 0, 0, 62, null);
                    this.L$0 = O7.i.nullOutSpilledVariable(((OtableHome)object0));
                    this.label = 2;
                    if(OtableViewModel.this.emit(OtableViewModel.this.getShowAlertMessageEvent(), e0, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 0));
    }

    public final void canWritePostAndDoNext(U7.a a0) {
        A.checkNotNullParameter(a0, "doNext");
        this.checkProfile(new net.daum.android.cafe.v5.presentation.screen.otable.L(this, new U7.l(a0, null) {
            final U7.a $doNext;
            Object L$0;
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                this.$doNext = a0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.canWritePostAndDoNext.1(OtableViewModel.this, this.$doNext, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.canWritePostAndDoNext.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object2 = OtableViewModel.access$loadOtableHomeWithUserSettingsIfNeeded(OtableViewModel.this, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        object2 = object0;
                        break;
                    }
                    case 2: 
                    case 3: {
                        OtableHome otableHome0 = (OtableHome)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(((OtableHome)object2) == null) {
                    return L.INSTANCE;
                }
                if(!((OtableHome)object2).getCanWriteIfNotSuspended()) {
                    E e0 = new E(OcafeError.Companion.message(Z0.OtableDetailsFragment_alert_message_only_unsuspended_profile, new Object[0]), null, null, false, 0, 0, 62, null);
                    this.L$0 = O7.i.nullOutSpilledVariable(((OtableHome)object2));
                    this.label = 2;
                    if(OtableViewModel.this.emit(OtableViewModel.this.getShowAlertMessageEvent(), e0, this) == object1) {
                        return object1;
                    }
                }
                else if(!((OtableHome)object2).getCanWriteDependingOnTableType()) {
                    E e1 = new E(OcafeError.Companion.message(Z0.OtableDetailsFragment_alert_message_only_table_creator, new Object[0]), null, null, false, 0, 0, 62, null);
                    this.L$0 = O7.i.nullOutSpilledVariable(((OtableHome)object2));
                    this.label = 3;
                    if(OtableViewModel.this.emit(OtableViewModel.this.getShowAlertMessageEvent(), e1, this) == object1) {
                        return object1;
                    }
                }
                else {
                    this.$doNext.invoke();
                }
                return L.INSTANCE;
            }
        }, 0));
    }

    public final void checkProfile(U7.l l0) {
        A.checkNotNullParameter(l0, "doOnNext");
        if(this.requireOtableHome().needCertifiedProfile()) {
            this.postUserStatusEvent(new x(false, null, new net.daum.android.cafe.v5.presentation.screen.otable.L(this, l0, 1), null, 11, null));
            return;
        }
        T.checkPublicProfile$default(this, null, l0, 1, null);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void checkPublicProfile(x x0, U7.l l0) {
        A.checkNotNullParameter(x0, "param");
        A.checkNotNullParameter(l0, "doOnCompletedWithProfile");
        this.A.checkPublicProfile(x0, l0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public Object fetchOcafeUserState(kotlin.coroutines.d d0) {
        return this.A.fetchOcafeUserState(d0);
    }

    public final N0 fetchOtableDetails() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableDetails.1(OtableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableDetails.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                kotlinx.coroutines.flow.h h0 = OtableViewModel.this.t.invoke(OtableViewModel.this.getTableId());
                net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableDetails.1.1 otableViewModel$fetchOtableDetails$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OtableViewModel.this = otableViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableDetails.1.1(OtableViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((OtableDetailsModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(OtableDetailsModel otableDetailsModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableDetails.1.1)this.create(otableDetailsModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        OtableDetailsModel otableDetailsModel0 = (OtableDetailsModel)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        OtableHome otableHome0 = OtableDetails.Companion.from(otableDetailsModel0).toOtableHome();
                        OtableViewModel.this.setOtableHome(otableHome0);
                        return L.INSTANCE;
                    }
                };
                kotlinx.coroutines.flow.h h1 = OtableViewModel.this.onSuccess(h0, otableViewModel$fetchOtableDetails$1$10);
                CafeStateViewModel.launchInScopeWithState$default(OtableViewModel.this, h1, null, 1, null);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 fetchOtableHome(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $syncDigitalCard;
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                this.$syncDigitalCard = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1(OtableViewModel.this, this.$syncDigitalCard, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1 otableViewModel$fetchOtableHome$1$10 = new U7.l(this.$syncDigitalCard, null) {
                            final boolean $syncDigitalCard;
                            int label;

                            {
                                OtableViewModel.this = otableViewModel0;
                                this.$syncDigitalCard = z;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1(OtableViewModel.this, this.$syncDigitalCard, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        kotlinx.coroutines.flow.h h0 = OtableViewModel.this.s.invoke(OtableViewModel.this.getTableId(), this.$syncDigitalCard);
                                        ErrorHandlerList errorHandlerList0 = new ErrorHandlerList(new p[]{new p() {
                                            {
                                                super(2, object0, OtableViewModel.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                                return net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.invokeSuspend$handleAuthError(((OtableViewModel)this.receiver), ocafeError$Api0, d0);
                                            }
                                        }}).then(new p(null) {
                                            Object L$0;
                                            int label;

                                            {
                                                OtableViewModel.this = otableViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.2(OtableViewModel.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Api ocafeError$Api0 = (Api)this.L$0;
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                kotlin.r.throwOnFailure(object0);
                                                OcafeErrorCode ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
                                                if(A.areEqual(ocafeErrorCode0, TableNotFound.INSTANCE)) {
                                                    E e0 = new E(ocafeError$Api0, H.INSTANCE, null, false, 0, 0, 60, null);
                                                    OtableViewModel.this.tryEmit(OtableViewModel.this.getShowAlertMessageEvent(), e0);
                                                    return O7.a.boxBoolean(true);
                                                }
                                                if(A.areEqual(ocafeErrorCode0, NoLoginUserAccessCertifiedTable.INSTANCE)) {
                                                    OtableViewModel.this.tryEmit(OtableViewModel.this.getOtableEnterEvent(), b.INSTANCE);
                                                    return O7.a.boxBoolean(true);
                                                }
                                                if(A.areEqual(ocafeErrorCode0, TemporaryRestrictedTableAccess.INSTANCE)) {
                                                    c c0 = new c(TableRestrictedType.TEMPORARY_RESTRICTED);
                                                    OtableViewModel.this.tryEmit(OtableViewModel.this.getOtableEnterEvent(), c0);
                                                    return O7.a.boxBoolean(true);
                                                }
                                                if(A.areEqual(ocafeErrorCode0, AdminDeletedTableAccess.INSTANCE)) {
                                                    c c1 = new c(TableRestrictedType.ADMIN_DELETED);
                                                    OtableViewModel.this.tryEmit(OtableViewModel.this.getOtableEnterEvent(), c1);
                                                    return O7.a.boxBoolean(true);
                                                }
                                                E e1 = new E(ocafeError$Api0, H.INSTANCE, null, false, 0, 0, 60, null);
                                                OtableViewModel.this.tryEmit(OtableViewModel.this.getShowAlertMessageEvent(), e1);
                                                return O7.a.boxBoolean(true);
                                            }
                                        });
                                        kotlinx.coroutines.flow.h h1 = OtableViewModel.this.onError(h0, errorHandlerList0);
                                        net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.3 otableViewModel$fetchOtableHome$1$1$30 = new p(null) {
                                            Object L$0;
                                            int label;

                                            {
                                                OtableViewModel.this = otableViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.3(OtableViewModel.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((OtableReadHomeModel)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(OtableReadHomeModel otableReadHomeModel0, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.fetchOtableHome.1.1.3)this.create(otableReadHomeModel0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                OtableReadHomeModel otableReadHomeModel0 = (OtableReadHomeModel)this.L$0;
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                kotlin.r.throwOnFailure(object0);
                                                OtableReadHome otableReadHome0 = OtableReadHome.Companion.from(otableReadHomeModel0);
                                                OtableViewModel otableViewModel0 = OtableViewModel.this;
                                                net.daum.android.cafe.v5.presentation.screen.otable.enter.n n0 = net.daum.android.cafe.v5.presentation.screen.otable.enter.n.Companion.validate(otableReadHome0);
                                                if(n0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.enter.h) {
                                                    OtableViewModel.access$fetchIsTableEntered(otableViewModel0, ((net.daum.android.cafe.v5.presentation.screen.otable.enter.h)n0));
                                                    return L.INSTANCE;
                                                }
                                                otableViewModel0.tryEmit(otableViewModel0.getOtableEnterEvent(), n0.toAction());
                                                return L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.flow.h h2 = OtableViewModel.this.onSuccess(h1, otableViewModel$fetchOtableHome$1$1$30);
                                        this.label = 1;
                                        return CafeAsyncStateFlow.collectWithState$default(OtableViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

                            private static final Object invokeSuspend$handleAuthError(OtableViewModel otableViewModel0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                return O7.a.boxBoolean(otableViewModel0.handleAuthError(ocafeError$Api0));
                            }
                        };
                        this.label = 1;
                        return OtableViewModel.this.showLoadingWith(1000L, otableViewModel$fetchOtableHome$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    public static N0 fetchOtableHome$default(OtableViewModel otableViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return otableViewModel0.fetchOtableHome(z);
    }

    public final FavoriteState getFavoriteState() {
        OtableHome otableHome0 = this.getOtableHome();
        if(otableHome0 != null) {
            UserTableSettings userTableSettings0 = otableHome0.getUserTableSettings();
            if(userTableSettings0 != null) {
                FavoriteState favoriteState0 = userTableSettings0.getFavoriteState();
                if(favoriteState0 != null) {
                    return favoriteState0;
                }
            }
        }
        return None.INSTANCE;
    }

    public final r getGoToProfileSelectEvent() {
        return this.B;
    }

    public final r getOtableEnterEvent() {
        return this.K;
    }

    public final r getOtableEvent() {
        return this.J;
    }

    public final OtableHome getOtableHome() {
        return (OtableHome)this.r.get("TABLE_HOME");
    }

    public final t getReloadProfileDataEvent() {
        return this.C;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public e0 getRepresentProfileFlow() {
        return (e0)this.G.getValue();
    }

    public final r getRequestIdentityVerificationEvent() {
        return this.E;
    }

    public final r getSetDrawerLockModeEvent() {
        return this.D;
    }

    public final F getStartFragmentData() {
        return (F)this.H.getValue();
    }

    public final OtableSimplified getTable() {
        return this.requireOtableHome().getTable();
    }

    public final long getTableId() {
        return ((Number)this.I.getValue()).longValue();
    }

    public final TableType getTableType() {
        return this.getTable().getTableType();
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public t getUserStatusFlow() {
        return this.A.getUserStatusFlow();
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public boolean handleAuthError(Api ocafeError$Api0) {
        A.checkNotNullParameter(ocafeError$Api0, "ocafeError");
        if(this.A.handleAuthError(ocafeError$Api0)) {
            return true;
        }
        if(A.areEqual(ocafeError$Api0.getErrorCode(), UserNotJoinedCertifiedTable.INSTANCE)) {
            this.tryEmit(this.getShowAlertMessageEvent(), new E(ocafeError$Api0, new net.daum.android.cafe.v5.presentation.base.F(new M(this, 1)), null, true, 0, 0, 52, null));
            return true;
        }
        return false;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public Object hasNotProfile(kotlin.coroutines.d d0) {
        return this.A.hasNotProfile(d0);
    }

    public final boolean isOtableHomeFetched() {
        return this.getOtableHome() != null;
    }

    public final void onEnter(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        this.setOtableHome(otableHome0);
        long v = otableHome0.getTable().getTableId();
        CafeStateViewModel.launchInScopeWithState$default(this, this.ignoreCommonError(this.w.invoke(v)), null, 1, null);
        CafeStateViewModel.launch$default(this, null, new OtableViewModel.setSignature.1(this, otableHome0, null), 1, null);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void postUserStatusEvent(x x0) {
        A.checkNotNullParameter(x0, "param");
        this.A.postUserStatusEvent(x0);
    }

    public final void requestIdentityVerificationEvent() {
        this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.OtableHomeFragment_require_real_name_message, new Object[0]), new net.daum.android.cafe.v5.presentation.base.F(new M(this, 2)), I.INSTANCE, false, 0, 0, 56, null));
    }

    public final N0 requestJoinTable(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $profileId;
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.requestJoinTable.1(OtableViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.requestJoinTable.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OtableViewModel.this.y.invoke(OtableViewModel.this.getTableId(), this.$profileId);
                        net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.requestJoinTable.1.1 otableViewModel$requestJoinTable$1$10 = new p(this.$profileId, null) {
                            final String $profileId;
                            Object L$0;
                            int label;

                            {
                                OtableViewModel.this = otableViewModel0;
                                this.$profileId = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.requestJoinTable.1.1(OtableViewModel.this, this.$profileId, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtableReadHomeModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(OtableReadHomeModel otableReadHomeModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.requestJoinTable.1.1)this.create(otableReadHomeModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtableReadHomeModel otableReadHomeModel0 = (OtableReadHomeModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        OtableHomeModel otableHomeModel0 = otableReadHomeModel0.getTableHome();
                                        if(otableHomeModel0 != null) {
                                            OtableHome otableHome0 = OtableHome.Companion.from(otableHomeModel0);
                                            OtableViewModel.this.setOtableHome(otableHome0);
                                        }
                                        this.L$0 = null;
                                        this.label = 1;
                                        return OtableViewModel.access$fetchCertifiedProfile(OtableViewModel.this, this.$profileId, this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        kotlinx.coroutines.flow.h h1 = OtableViewModel.this.onSuccess(h0, otableViewModel$requestJoinTable$1$10);
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final void requestProfileData() {
        Object object0 = this.getRepresentProfileFlow().getValue();
        s s0 = object0 instanceof s ? ((s)object0) : null;
        if(s0 != null) {
            this.tryEmit(this.C, s0.getProfile());
        }
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void requestPublicProfile(U7.l l0) {
        this.A.requestPublicProfile(l0);
    }

    public final OtableHome requireOtableHome() {
        OtableHome otableHome0 = this.getOtableHome();
        A.checkNotNull(otableHome0);
        return otableHome0;
    }

    public final void setDrawerLockMode(int v) {
        this.tryEmit(this.D, v);
    }

    public final void setFavoriteState(FavoriteState favoriteState0) {
        OtableHome otableHome0 = this.getOtableHome();
        if(otableHome0 != null) {
            UserTableSettings userTableSettings0 = otableHome0.getUserTableSettings();
            if(userTableSettings0 != null) {
                if(favoriteState0 == null) {
                    favoriteState0 = None.INSTANCE;
                }
                userTableSettings0.setFavoriteState(favoriteState0);
            }
        }
    }

    public final void setOtableHome(OtableHome otableHome0) {
        this.r.set("TABLE_HOME", otableHome0);
        A.checkNotNull(otableHome0);
        net.daum.android.cafe.v5.presentation.screen.otable.A a0 = new net.daum.android.cafe.v5.presentation.screen.otable.A(otableHome0);
        this.tryEmit(this.J, a0);
    }

    public final N0 setTableEntered() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.setTableEntered.1(OtableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.setTableEntered.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = LoginFacade.INSTANCE.getUserId();
                        long v = OtableViewModel.this.getTableId();
                        this.label = 1;
                        return OtableViewModel.this.v.invoke(s, v, true, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 updateJoinedProfile() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            int label;

            {
                OtableViewModel.this = otableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.updateJoinedProfile.1(OtableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel.updateJoinedProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        JoinedProfileType joinedProfileType0 = OtableDetailsKt.joinedProfileId(OtableViewModel.this.requireOtableHome().getUserTableSettings());
                        if(joinedProfileType0 instanceof Public) {
                            this.L$0 = null;
                            this.label = 1;
                            object0 = OtableViewModel.this.hasNotProfile(this);
                            if(object0 != object1) {
                                goto label_17;
                            }
                            return object1;
                        }
                        else if(joinedProfileType0 instanceof Certified) {
                            String s = ((Certified)joinedProfileType0).getProfileId();
                            OtableViewModel.access$requestCertifiedProfile(OtableViewModel.this, s);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    case 1: {
                        JoinedProfileType joinedProfileType1 = (JoinedProfileType)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                    label_17:
                        if(((Boolean)object0).booleanValue()) {
                            T.requestPublicProfile$default(OtableViewModel.this, null, 1, null);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

