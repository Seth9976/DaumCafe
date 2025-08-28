package net.daum.android.cafe.v5.presentation.screen.otable.write;

import U7.l;
import U7.p;
import androidx.lifecycle.r0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.feature.o;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;
import net.daum.android.cafe.v5.domain.usecase.TimerUseCase;
import net.daum.android.cafe.v5.domain.usecase.post.a;
import net.daum.android.cafe.v5.domain.usecase.post.d;
import net.daum.android.cafe.v5.domain.usecase.post.h;
import net.daum.android.cafe.v5.domain.usecase.readunread.g;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.n;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

@Metadata(d1 = {"\u0000\u00F6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 j2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0002jkB[\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\b\u0001\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\b\u0010E\u001A\u00020DH\u0002J\f\u0010F\u001A\u00020>*\u00020GH\u0002J\u0016\u0010H\u001A\u00020>2\u0006\u0010%\u001A\u00020$H\u0082@\u00A2\u0006\u0002\u0010IJ\u000E\u0010J\u001A\u00020>2\u0006\u0010%\u001A\u00020$J\u0006\u0010K\u001A\u00020DJ\u0016\u0010L\u001A\u00020>2\u0006\u0010M\u001A\u00020$2\u0006\u0010%\u001A\u00020$J\u001C\u0010L\u001A\u00020D*\u00020N2\u0006\u0010M\u001A\u00020$2\u0006\u0010%\u001A\u00020$H\u0002J\u001C\u0010O\u001A\u00020D*\u00020P2\u0006\u0010M\u001A\u00020$2\u0006\u0010%\u001A\u00020$H\u0002J\u001C\u0010Q\u001A\u00020D*\u00020G2\u0006\u0010M\u001A\u00020$2\u0006\u0010%\u001A\u00020$H\u0002J\f\u0010R\u001A\u00020S*\u00020TH\u0002J;\u0010U\u001A\b\u0012\u0004\u0012\u0002HW0V\"\b\b\u0000\u0010W*\u00020X2\u001C\u0010Y\u001A\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HW0[\u0012\u0006\u0012\u0004\u0018\u00010X0ZH\u0002\u00A2\u0006\u0002\u0010\\J&\u0010]\u001A\u00020>2\f\u0010^\u001A\b\u0012\u0004\u0012\u00020`0_2\u0010\u0010a\u001A\f\u0012\u0004\u0012\u00020>0bj\u0002`cJ\u0006\u0010d\u001A\u00020DJ\u000E\u0010e\u001A\u00020>2\u0006\u0010f\u001A\u00020gJ1\u0010O\u001A\u00020>2\u0006\u0010M\u001A\u00020$2!\u0010L\u001A\u001D\u0012\u0013\u0012\u00110$\u00A2\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020>0ZR\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR$\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001D\u001A\u00020\u001E8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010%\u001A\u0004\u0018\u00010$2\b\u0010\u001D\u001A\u0004\u0018\u00010$8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R(\u0010*\u001A\u0004\u0018\u00010$2\b\u0010\u001D\u001A\u0004\u0018\u00010$8B@BX\u0082\u000E\u00A2\u0006\f\u001A\u0004\b+\u0010\'\"\u0004\b,\u0010)R\u0019\u0010-\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010$0.\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0017\u00101\u001A\b\u0012\u0004\u0012\u00020$0.\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00100R\u0017\u00103\u001A\b\u0012\u0004\u0012\u00020$04\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00106R\u0017\u00107\u001A\b\u0012\u0004\u0012\u00020804\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u00106R\u0017\u0010:\u001A\b\u0012\u0004\u0012\u00020;0.\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u00100R\u0017\u0010=\u001A\b\u0012\u0004\u0012\u00020>04\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u00106R\u0014\u0010@\u001A\u00020A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b@\u0010BR\u0010\u0010C\u001A\u0004\u0018\u00010DX\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006l"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getPostForModifyUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetPostForModifyUseCase;", "createPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/CreatePostUseCase;", "modifyPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/ModifyPostUseCase;", "timerUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/TimerUseCase;", "keFilesUploadUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/upload/keditor/KeFilesUploadUseCase;", "updateReadPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostUseCase;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "signatureFeature", "Lnet/daum/android/cafe/v5/domain/feature/SignatureFeature;", "mode", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/post/GetPostForModifyUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/CreatePostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/ModifyPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/TimerUseCase;Lnet/daum/android/cafe/v5/domain/usecase/upload/keditor/KeFilesUploadUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostUseCase;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;Lnet/daum/android/cafe/v5/domain/feature/SignatureFeature;Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;)V", "getMode", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode;", "value", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;", "postSetting", "getPostSetting", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;", "setPostSetting", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;)V", "", "content", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "contentForDebug", "getContentForDebug", "setContentForDebug", "tableNameFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "getTableNameFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "titleFlow", "getTitleFlow", "contentFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "getContentFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "uiEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteEvent;", "getUiEvent", "postProgressDialogFlow", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtablePostProgressDialogStatus;", "getPostProgressDialogFlow", "selectTableEvent", "", "getSelectTableEvent", "isShowingUploadProgress", "", "()Z", "uploadJob", "Lkotlinx/coroutines/Job;", "observeSignature", "getPostForModify", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Modify;", "setContentEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyForDebug", "pasteForDebug", "write", "title", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$Write;", "writeWithTable", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteMode$WriteWithTable;", "modify", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "withTimer", "Lkotlinx/coroutines/flow/Flow;", "T", "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "uploadItems", "items", "", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "onComplete", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "cancelProgress", "setSelectedTable", "targetTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteTargetTable;", "Lkotlin/ParameterName;", "name", "Companion", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteViewModel extends CafeStateViewModel {
    public static final int $stable;
    public final t A;
    public final t B;
    public final r C;
    public static final A Companion;
    public final r D;
    public final t E;
    public final r F;
    public N0 G;
    public final r0 r;
    public final a s;
    public final h t;
    public final TimerUseCase u;
    public final KeFilesUploadUseCase v;
    public final g w;
    public final OcafeUserStatusController x;
    public final o y;
    public final OtableWriteMode z;

    static {
        OtableWriteViewModel.Companion = new A(null);
        OtableWriteViewModel.$stable = 8;
    }

    public OtableWriteViewModel(r0 r00, d d0, a a0, h h0, TimerUseCase timerUseCase0, KeFilesUploadUseCase keFilesUploadUseCase0, g g0, OcafeUserStatusController ocafeUserStatusController0, o o0, OtableWriteMode otableWriteMode0) {
        kotlin.jvm.internal.A.checkNotNullParameter(r00, "handle");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "getPostForModifyUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "createPostUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(h0, "modifyPostUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(timerUseCase0, "timerUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(keFilesUploadUseCase0, "keFilesUploadUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "updateReadPostUseCase");
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        kotlin.jvm.internal.A.checkNotNullParameter(o0, "signatureFeature");
        kotlin.jvm.internal.A.checkNotNullParameter(otableWriteMode0, "mode");
        super(null, 1, null);
        this.r = r00;
        this.s = a0;
        this.t = h0;
        this.u = timerUseCase0;
        this.v = keFilesUploadUseCase0;
        this.w = g0;
        this.x = ocafeUserStatusController0;
        this.y = o0;
        this.z = otableWriteMode0;
        WriteTargetTable writeTargetTable0 = otableWriteMode0.getWriteTargetTable();
        this.A = CafeFlow.Companion.stateFlow((writeTargetTable0 == null ? null : writeTargetTable0.getTableName()));
        this.B = CafeFlow.Companion.stateFlow("");
        this.C = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.D = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.E = CafeFlow.Companion.stateFlow(c.INSTANCE);
        this.F = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        CafeStateViewModel.launch$default(this, null, new OtableWriteViewModel.observeSignature.1(this, null), 1, null);
        if(otableWriteMode0 instanceof Modify) {
            CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(d0.invoke(((Modify)otableWriteMode0).getWriteTargetTable().getTableId(), ((Modify)otableWriteMode0).getPostId()), new OtableWriteViewModel.getPostForModify.1(this, null)), null, 1, null);
        }
    }

    public static final String access$getContentForDebug(OtableWriteViewModel otableWriteViewModel0) {
        return (String)otableWriteViewModel0.r.get("POST_CONTENT_DEBUG");
    }

    public static final a access$getCreatePostUseCase$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.s;
    }

    public static final h access$getModifyPostUseCase$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.t;
    }

    public static final OcafeUserStatusController access$getOcafeUserStatusController$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.x;
    }

    public static final o access$getSignatureFeature$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.y;
    }

    public static final TimerUseCase access$getTimerUseCase$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.u;
    }

    public static final g access$getUpdateReadPostUseCase$p(OtableWriteViewModel otableWriteViewModel0) {
        return otableWriteViewModel0.w;
    }

    public static final boolean access$isShowingUploadProgress(OtableWriteViewModel otableWriteViewModel0) {
        return !kotlin.jvm.internal.A.areEqual(((i)otableWriteViewModel0.E).getValue(), c.INSTANCE);
    }

    public static final Object access$setContentEvent(OtableWriteViewModel otableWriteViewModel0, String s, kotlin.coroutines.d d0) {
        otableWriteViewModel0.setContent(s);
        Object object0 = otableWriteViewModel0.emit(otableWriteViewModel0.C, s, d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final PostImageSizeConfigModel access$toRequestModel(OtableWriteViewModel otableWriteViewModel0, PhotoSize photoSize0) {
        otableWriteViewModel0.getClass();
        switch(C.$EnumSwitchMapping$0[photoSize0.ordinal()]) {
            case 1: {
                return PostImageSizeConfigModel.STANDARD;
            }
            case 2: {
                return PostImageSizeConfigModel.ORIGIN;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final kotlinx.coroutines.flow.h access$withTimer(OtableWriteViewModel otableWriteViewModel0, l l0) {
        otableWriteViewModel0.getClass();
        return j.callbackFlow(new OtableWriteViewModel.withTimer.1(otableWriteViewModel0, l0, null));
    }

    public final N0 cancelProgress() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableWriteViewModel.this = otableWriteViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.cancelProgress.1(OtableWriteViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.cancelProgress.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        N0 n00 = OtableWriteViewModel.this.G;
                        if(n00 != null) {
                            this.label = 1;
                            if(Q0.cancelAndJoin(n00, this) == object1) {
                                return object1;
                            }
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
                OtableWriteViewModel.this.G = null;
                OtableWriteViewModel.this.tryEmit(OtableWriteViewModel.this.getPostProgressDialogFlow(), c.INSTANCE);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void copyForDebug(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "content");
        this.r.set("POST_CONTENT_DEBUG", s);
    }

    public final String getContent() {
        return (String)this.r.get("POST_CONTENT");
    }

    public final r getContentFlow() {
        return this.C;
    }

    public final OtableWriteMode getMode() {
        return this.z;
    }

    public final t getPostProgressDialogFlow() {
        return this.E;
    }

    public final PostSetting getPostSetting() {
        PostSetting postSetting0 = (PostSetting)this.r.get("POST_SETTING");
        return postSetting0 == null ? new PostSetting(SettingManager.isWriteCopySetting(), SettingManager.getWriteAttachImageSetting()) : postSetting0;
    }

    public final r getSelectTableEvent() {
        return this.F;
    }

    public final t getTableNameFlow() {
        return this.A;
    }

    public final t getTitleFlow() {
        return this.B;
    }

    public final r getUiEvent() {
        return this.D;
    }

    public final N0 pasteForDebug() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int I$0;
            Object L$0;
            int label;

            {
                OtableWriteViewModel.this = otableWriteViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.pasteForDebug.1(OtableWriteViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.pasteForDebug.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = OtableWriteViewModel.access$getContentForDebug(OtableWriteViewModel.this);
                        if(s != null) {
                            this.L$0 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            if(OtableWriteViewModel.access$setContentEvent(OtableWriteViewModel.this, s, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        String s1 = (String)this.L$0;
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

    public final void setContent(String s) {
        this.r.set("POST_CONTENT", s);
    }

    public final void setPostSetting(PostSetting postSetting0) {
        kotlin.jvm.internal.A.checkNotNullParameter(postSetting0, "value");
        this.r.set("POST_SETTING", postSetting0);
    }

    public final void setSelectedTable(WriteTargetTable writeTargetTable0) {
        kotlin.jvm.internal.A.checkNotNullParameter(writeTargetTable0, "targetTable");
        Write otableWriteMode$Write0 = this.z instanceof Write ? ((Write)this.z) : null;
        if(otableWriteMode$Write0 != null) {
            otableWriteMode$Write0.setWriteTargetTable(writeTargetTable0);
            this.tryEmit(this.A, writeTargetTable0.getTableName());
        }
    }

    public final void uploadItems(List list0, U7.a a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "items");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "onComplete");
        WriteTargetTable writeTargetTable0 = this.z.getWriteTargetTable();
        if(writeTargetTable0 != null) {
            this.G = CafeStateViewModel.launch$default(this, null, new p(list0, writeTargetTable0.getTableId(), a0, null) {
                final List $items;
                final U7.a $onComplete;
                final long $targetTableId;
                int label;

                {
                    OtableWriteViewModel.this = otableWriteViewModel0;
                    this.$items = list0;
                    this.$targetTableId = v;
                    this.$onComplete = a0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.uploadItems.1.1(OtableWriteViewModel.this, this.$items, this.$targetTableId, this.$onComplete, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.uploadItems.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            if(OtableWriteViewModel.access$isShowingUploadProgress(OtableWriteViewModel.this)) {
                                return L.INSTANCE;
                            }
                            PhotoSize photoSize0 = OtableWriteViewModel.this.getPostSetting().getPhotoSize();
                            n n0 = new n(this.$targetTableId);
                            this.label = 1;
                            object0 = OtableWriteViewModel.this.v.uploadFiles(this.$items, photoSize0, n0, this);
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
                            kotlin.r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    OtableWriteViewModel.uploadItems.1.1.1 otableWriteViewModel$uploadItems$1$1$10 = new OtableWriteViewModel.uploadItems.1.1.1(OtableWriteViewModel.this, this.$onComplete);
                    this.label = 2;
                    return ((kotlinx.coroutines.flow.h)object0).collect(otableWriteViewModel$uploadItems$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                }
            }, 1, null);
        }
    }

    public final void write(String s, String s1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "title");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "content");
        this.setContent(s1);
        OtableWriteMode otableWriteMode0 = this.z;
        if(otableWriteMode0 instanceof Write) {
            CafeStateViewModel.launch$default(this, null, new OtableWriteViewModel.write.1(((Write)otableWriteMode0), this, s, s1, null), 1, null);
            return;
        }
        if(otableWriteMode0 instanceof WriteWithTable) {
            CafeStateViewModel.launch$default(this, null, new OtableWriteViewModel.writeWithTable.1(this, ((WriteWithTable)otableWriteMode0), s, s1, null), 1, null);
            return;
        }
        if(!(otableWriteMode0 instanceof Modify)) {
            throw new NoWhenBranchMatchedException();
        }
        CafeStateViewModel.launch$default(this, null, new OtableWriteViewModel.modify.1(this, ((Modify)otableWriteMode0), s, s1, null), 1, null);
    }

    public final void writeWithTable(String s, l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "title");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "write");
        WriteTargetTable writeTargetTable0 = this.z.getWriteTargetTable();
        if(writeTargetTable0 != null) {
            writeTargetTable0.getTableId();
            l0.invoke(s);
            return;
        }
        this.tryEmit(this.F, L.INSTANCE);
    }
}

