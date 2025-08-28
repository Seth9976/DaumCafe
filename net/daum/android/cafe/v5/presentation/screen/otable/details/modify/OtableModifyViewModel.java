package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import Kc.h;
import Kc.i;
import Lc.a;
import U7.l;
import U7.p;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeRandomImageModel;
import net.daum.android.cafe.v5.domain.model.OtableIdModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OtableModify;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CannotUseIllegalityFilming;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u00019B=\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\b\u0001\u0010\r\u001A\u00020\u000E\u0012\b\b\u0001\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000E\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020 J\u000E\u0010-\u001A\u00020+2\u0006\u0010.\u001A\u00020 J\u000E\u0010/\u001A\u00020+2\u0006\u00100\u001A\u00020 J\u0006\u00101\u001A\u00020+J\b\u00102\u001A\u00020\'H\u0002J\u000E\u00103\u001A\u00020\'H\u0082@\u00A2\u0006\u0002\u00104J\u0006\u00105\u001A\u000206J&\u00107\u001A\u0002062\b\b\u0002\u0010,\u001A\u00020 2\b\b\u0002\u0010.\u001A\u00020 2\b\b\u0002\u00100\u001A\u00020 H\u0002J\u0006\u00108\u001A\u00020+R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00100\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020 0\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001ER\u0017\u0010\"\u001A\b\u0012\u0004\u0012\u00020 0#\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0017\u0010&\u001A\b\u0012\u0004\u0012\u00020\'0\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001ER\u0017\u0010(\u001A\b\u0012\u0004\u0012\u00020\u00100#\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010%\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/modify/OtableModifyViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "modifyOtableDetailsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/ModifyOtableDetailsUseCase;", "uploadTableProfileImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;", "getOtableRandomProfileImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;", "tableId", "", "originOtableModify", "Lnet/daum/android/cafe/v5/presentation/model/OtableModify;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/otable/ModifyOtableDetailsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;JLnet/daum/android/cafe/v5/presentation/model/OtableModify;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "getModifyOtableDetailsUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/otable/ModifyOtableDetailsUseCase;", "getUploadTableProfileImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/upload/otable/UploadOtableProfileImageUseCase;", "getGetOtableRandomProfileImageUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableRandomProfileImageUseCase;", "otableModifyLiveData", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "getOtableModifyLiveData", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "otableModifyDescriptionFlow", "", "getOtableModifyDescriptionFlow", "goToOtableEditNameEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "getGoToOtableEditNameEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "isReadyToSaveLiveData", "", "setOtableModifyEvent", "getSetOtableModifyEvent", "updateImageUrl", "Lkotlinx/coroutines/Job;", "imageUrl", "updateTableName", "tableName", "updateDescription", "description", "modify", "needUploadImage", "uploadCurrentProfileImage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestEditName", "", "checkToSave", "requestRandomTableImage", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableModifyViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final t A;
    public final r B;
    public final r0 r;
    public final i s;
    public final a t;
    public final h u;
    public final long v;
    public final OtableModify w;
    public final t x;
    public final t y;
    public final r z;

    public OtableModifyViewModel(r0 r00, i i0, a a0, h h0, long v, OtableModify otableModify0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(i0, "modifyOtableDetailsUseCase");
        A.checkNotNullParameter(a0, "uploadTableProfileImageUseCase");
        A.checkNotNullParameter(h0, "getOtableRandomProfileImageUseCase");
        A.checkNotNullParameter(otableModify0, "originOtableModify");
        super(null, 1, null);
        this.r = r00;
        this.s = i0;
        this.t = a0;
        this.u = h0;
        this.v = v;
        this.w = otableModify0;
        OtableModify otableModify1 = otableModify0.copyObj();
        t t0 = CafeFlow.Companion.stateFlow(otableModify1);
        this.x = t0;
        String s = ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)t0).getValue()).getDescription();
        this.y = CafeFlow.Companion.stateFlow(s);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.B = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public static final boolean access$needUploadImage(OtableModifyViewModel otableModifyViewModel0) {
        return !V.isHttpScheme(((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue()).getImageUrl());
    }

    public static final Object access$uploadCurrentProfileImage(OtableModifyViewModel otableModifyViewModel0, d d0) {
        OtableModifyViewModel.uploadCurrentProfileImage.1 otableModifyViewModel$uploadCurrentProfileImage$10;
        otableModifyViewModel0.getClass();
        if(d0 instanceof OtableModifyViewModel.uploadCurrentProfileImage.1) {
            otableModifyViewModel$uploadCurrentProfileImage$10 = (OtableModifyViewModel.uploadCurrentProfileImage.1)d0;
            int v = otableModifyViewModel$uploadCurrentProfileImage$10.label;
            if((v & 0x80000000) == 0) {
                otableModifyViewModel$uploadCurrentProfileImage$10 = new OtableModifyViewModel.uploadCurrentProfileImage.1(otableModifyViewModel0, d0);
            }
            else {
                otableModifyViewModel$uploadCurrentProfileImage$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableModifyViewModel$uploadCurrentProfileImage$10 = new OtableModifyViewModel.uploadCurrentProfileImage.1(otableModifyViewModel0, d0);
        }
        Object object0 = otableModifyViewModel$uploadCurrentProfileImage$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(otableModifyViewModel$uploadCurrentProfileImage$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Image uploadInfoModel$Image0 = new Image(((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue()).getImageUrl(), 0, 2, null);
                kotlinx.coroutines.flow.h h0 = otableModifyViewModel0.onSuccess(otableModifyViewModel0.t.invoke(uploadInfoModel$Image0), new OtableModifyViewModel.uploadCurrentProfileImage.2(otableModifyViewModel0, null));
                OtableModifyViewModel.uploadCurrentProfileImage..inlined.firstState.1 otableModifyViewModel$uploadCurrentProfileImage$$inlined$firstState$10 = new OtableModifyViewModel.uploadCurrentProfileImage..inlined.firstState.1(null);
                otableModifyViewModel$uploadCurrentProfileImage$10.L$0 = null;
                otableModifyViewModel$uploadCurrentProfileImage$10.I$0 = 0;
                otableModifyViewModel$uploadCurrentProfileImage$10.label = 1;
                object0 = j.first(h0, otableModifyViewModel$uploadCurrentProfileImage$$inlined$firstState$10, otableModifyViewModel$uploadCurrentProfileImage$10);
                return object0 != object1 ? O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0))) : object1;
            }
            case 1: {
                kotlinx.coroutines.flow.h h1 = (kotlinx.coroutines.flow.h)otableModifyViewModel$uploadCurrentProfileImage$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return O7.a.boxBoolean(CafeAsyncStateKt.isSuccess(((CafeAsyncState)object0)));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static void b(OtableModifyViewModel otableModifyViewModel0, String s, String s1, String s2, int v) {
        boolean z;
        if((v & 1) != 0) {
            s = ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue()).getImageUrl();
        }
        if((v & 2) != 0) {
            s1 = ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue()).getTableName();
        }
        if((v & 4) != 0) {
            s2 = ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue()).getDescription();
        }
        otableModifyViewModel0.getClass();
        if(s.length() <= 0 || s1.length() <= 0 || s2.length() <= 0) {
            z = false;
        }
        else {
            Object object0 = ((net.daum.android.cafe.v5.presentation.base.i)otableModifyViewModel0.x).getValue();
            z = A.areEqual(otableModifyViewModel0.w, object0) ? false : true;
        }
        otableModifyViewModel0.tryEmit(otableModifyViewModel0.A, Boolean.valueOf(z));
    }

    public final h getGetOtableRandomProfileImageUseCase() {
        return this.u;
    }

    public final r getGoToOtableEditNameEvent() {
        return this.z;
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final i getModifyOtableDetailsUseCase() {
        return this.s;
    }

    public final t getOtableModifyDescriptionFlow() {
        return this.y;
    }

    public final t getOtableModifyLiveData() {
        return this.x;
    }

    public final r getSetOtableModifyEvent() {
        return this.B;
    }

    public final a getUploadTableProfileImageUseCase() {
        return this.t;
    }

    public final t isReadyToSaveLiveData() {
        return this.A;
    }

    public final N0 modify() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableModifyViewModel.this = otableModifyViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1(OtableModifyViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1 otableModifyViewModel$modify$1$10 = new l(null) {
                            Object L$0;
                            int label;

                            {
                                OtableModifyViewModel.this = otableModifyViewModel0;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1(OtableModifyViewModel.this, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((d)object0));
                            }

                            public final Object invoke(d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        if(OtableModifyViewModel.access$needUploadImage(OtableModifyViewModel.this)) {
                                            this.label = 1;
                                            object0 = OtableModifyViewModel.access$uploadCurrentProfileImage(OtableModifyViewModel.this, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                            goto label_13;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                    label_13:
                                        if(!((Boolean)object0).booleanValue()) {
                                            return L.INSTANCE;
                                        }
                                        break;
                                    }
                                    case 2: {
                                        OtableModify otableModify0 = (OtableModify)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                OtableModify otableModify1 = (OtableModify)((net.daum.android.cafe.v5.presentation.base.i)OtableModifyViewModel.this.getOtableModifyLiveData()).getValue();
                                kotlinx.coroutines.flow.h h0 = OtableModifyViewModel.this.getModifyOtableDetailsUseCase().invoke(OtableModifyViewModel.this.v, otableModify1.toRequestModel());
                                net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.1 otableModifyViewModel$modify$1$1$10 = new p(null) {
                                    Object L$0;
                                    int label;

                                    {
                                        OtableModifyViewModel.this = otableModifyViewModel0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.1(OtableModifyViewModel.this, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((Api)object0), ((d)object1));
                                    }

                                    public final Object invoke(Api ocafeError$Api0, d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Api ocafeError$Api0 = (Api)this.L$0;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        kotlin.r.throwOnFailure(object0);
                                        if(ocafeError$Api0.getErrorCode() instanceof CannotUseIllegalityFilming) {
                                            OtableModifyViewModel.this.updateImageUrl("");
                                        }
                                        return O7.a.boxBoolean(false);
                                    }
                                };
                                kotlinx.coroutines.flow.h h1 = OtableModifyViewModel.this.onError(h0, otableModifyViewModel$modify$1$1$10);
                                net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.2 otableModifyViewModel$modify$1$1$20 = new p(otableModify1, null) {
                                    final OtableModify $otableModify;
                                    Object L$0;
                                    int label;

                                    {
                                        OtableModifyViewModel.this = otableModifyViewModel0;
                                        this.$otableModify = otableModify0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.2(OtableModifyViewModel.this, this.$otableModify, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((OtableIdModel)object0), ((d)object1));
                                    }

                                    public final Object invoke(OtableIdModel otableIdModel0, d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.modify.1.1.2)this.create(otableIdModel0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        OtableIdModel otableIdModel0 = (OtableIdModel)this.L$0;
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                kotlin.r.throwOnFailure(object0);
                                                if(OtableModifyViewModel.this.v == otableIdModel0.getTableId()) {
                                                    this.L$0 = null;
                                                    this.label = 1;
                                                    if(OtableModifyViewModel.this.emit(OtableModifyViewModel.this.getSetOtableModifyEvent(), this.$otableModify, this) == object1) {
                                                        return object1;
                                                    }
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
                                        this.L$0 = null;
                                        this.label = 2;
                                        return OtableModifyViewModel.this.emit(OtableModifyViewModel.this.isReadyToSaveLiveData(), O7.a.boxBoolean(false), this) == object1 ? object1 : L.INSTANCE;
                                    }
                                };
                                kotlinx.coroutines.flow.h h2 = OtableModifyViewModel.this.onSuccess(h1, otableModifyViewModel$modify$1$1$20);
                                this.L$0 = null;
                                this.label = 2;
                                return CafeAsyncStateFlow.collectWithState$default(OtableModifyViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OtableModifyViewModel.this, 0L, otableModifyViewModel$modify$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final void requestEditName() {
        String s = ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)this.x).getValue()).getTableName();
        this.tryEmit(this.z, s);
    }

    public final N0 requestRandomTableImage() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableModifyViewModel.this = otableModifyViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.requestRandomTableImage.1(OtableModifyViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.requestRandomTableImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OtableModifyViewModel.this.getGetOtableRandomProfileImageUseCase().invoke();
                        net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.requestRandomTableImage.1.1 otableModifyViewModel$requestRandomTableImage$1$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                OtableModifyViewModel.this = otableModifyViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.requestRandomTableImage.1.1(OtableModifyViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OcafeRandomImageModel)object0), ((d)object1));
                            }

                            public final Object invoke(OcafeRandomImageModel ocafeRandomImageModel0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.requestRandomTableImage.1.1)this.create(ocafeRandomImageModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OcafeRandomImageModel ocafeRandomImageModel0 = (OcafeRandomImageModel)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                OtableModifyViewModel.this.updateImageUrl(ocafeRandomImageModel0.getImageUrl());
                                return L.INSTANCE;
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = OtableModifyViewModel.this.onSuccess(h0, otableModifyViewModel$requestRandomTableImage$1$10);
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableModifyViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final N0 updateDescription(String s) {
        A.checkNotNullParameter(s, "description");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $description;
            int label;

            {
                OtableModifyViewModel.this = otableModifyViewModel0;
                this.$description = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateDescription.1(OtableModifyViewModel.this, this.$description, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateDescription.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                ((OtableModify)((net.daum.android.cafe.v5.presentation.base.i)OtableModifyViewModel.this.getOtableModifyLiveData()).getValue()).setDescription(this.$description);
                OtableModifyViewModel.b(OtableModifyViewModel.this, null, null, this.$description, 3);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateImageUrl(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $imageUrl;
            int label;

            {
                OtableModifyViewModel.this = otableModifyViewModel0;
                this.$imageUrl = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateImageUrl.1(OtableModifyViewModel.this, this.$imageUrl, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateImageUrl.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateImageUrl.1.1 otableModifyViewModel$updateImageUrl$1$10 = new p(null) {
                            final String $imageUrl;
                            private Object L$0;
                            int label;

                            {
                                this.$imageUrl = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateImageUrl.1.1(this.$imageUrl, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtableModify)object0), ((d)object1));
                            }

                            public final Object invoke(OtableModify otableModify0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateImageUrl.1.1)this.create(otableModify0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtableModify otableModify0 = (OtableModify)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                otableModify0.setImageUrl(this.$imageUrl);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(OtableModifyViewModel.this.update(OtableModifyViewModel.this.getOtableModifyLiveData(), otableModifyViewModel$updateImageUrl$1$10, this) == object1) {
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
                OtableModifyViewModel.b(OtableModifyViewModel.this, this.$imageUrl, null, null, 6);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateTableName(String s) {
        A.checkNotNullParameter(s, "tableName");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $tableName;
            int label;

            {
                OtableModifyViewModel.this = otableModifyViewModel0;
                this.$tableName = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateTableName.1(OtableModifyViewModel.this, this.$tableName, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateTableName.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateTableName.1.1 otableModifyViewModel$updateTableName$1$10 = new p(null) {
                            final String $tableName;
                            private Object L$0;
                            int label;

                            {
                                this.$tableName = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateTableName.1.1(this.$tableName, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtableModify)object0), ((d)object1));
                            }

                            public final Object invoke(OtableModify otableModify0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel.updateTableName.1.1)this.create(otableModify0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtableModify otableModify0 = (OtableModify)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                otableModify0.setTableName(this.$tableName);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(OtableModifyViewModel.this.update(OtableModifyViewModel.this.getOtableModifyLiveData(), otableModifyViewModel$updateTableName$1$10, this) == object1) {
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
                OtableModifyViewModel.b(OtableModifyViewModel.this, null, this.$tableName, null, 5);
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

