package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Ic.b;
import Ic.c;
import Ic.h;
import O7.a;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.OcafeModifyCommentResponseModel;
import net.daum.android.cafe.v5.domain.model.OcafeWriteCommentResponseModel;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CannotUseIllegalityFilming;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CommentExceededWriteRateLimit;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CommentWriteRequireTerm;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001=B=\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\b\u0001\u0010\r\u001A\u00020\u000E\u0012\b\b\u0001\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000E\u00101\u001A\u00020+2\u0006\u00102\u001A\u000203J\u0016\u00104\u001A\u00020+2\u0006\u00105\u001A\u00020\u00102\u0006\u00102\u001A\u000203J\u000E\u00106\u001A\u00020+2\u0006\u00105\u001A\u00020(J*\u00107\u001A\u00020+2\u0010\u00108\u001A\f\u0012\u0004\u0012\u00020+09j\u0002`:2\u0010\u0010;\u001A\f\u0012\u0004\u0012\u00020+09j\u0002`:J\u0010\u0010<\u001A\u00020+2\u0006\u00105\u001A\u00020(H\u0002R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0017\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R#\u0010\"\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010!R\u0017\u0010\'\u001A\b\u0012\u0004\u0012\u00020(0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010!R\u0017\u0010*\u001A\b\u0012\u0004\u0012\u00020+0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010!R\u001D\u0010-\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010!\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "createCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/CreateCommentUseCase;", "modifyCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/ModifyCommentUseCase;", "deleteCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOcafeCommentUseCase;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "tableId", "", "postId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/comment/CreateCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/ModifyCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOcafeCommentUseCase;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;JLjava/lang/String;)V", "getCreateCommentUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/comment/CreateCommentUseCase;", "getModifyCommentUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/comment/ModifyCommentUseCase;", "getDeleteCommentUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOcafeCommentUseCase;", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "onCreatedCommentEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/CreatedCommentData;", "getOnCreatedCommentEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "onUpdatedCommentEvent", "Lkotlin/Pair;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "", "getOnUpdatedCommentEvent", "onDeletedCommentEvent", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "getOnDeletedCommentEvent", "onErrorUpdatedComment", "", "getOnErrorUpdatedComment", "onDetectBlackImagesEvent", "", "Lnet/daum/android/cafe/v5/domain/model/error/BlackImageModel;", "getOnDetectBlackImagesEvent", "create", "requestModel", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "modify", "commentId", "delete", "showReplyTargetChangedAlert", "doOnOk", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "doOnCancel", "launchDelete", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteCommentViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r A;
    public final r B;
    public final b r;
    public final h s;
    public final c t;
    public final OcafeUserStatusController u;
    public final long v;
    public final String w;
    public final r x;
    public final r y;
    public final r z;

    public OtableWriteCommentViewModel(b b0, h h0, c c0, OcafeUserStatusController ocafeUserStatusController0, long v, String s) {
        A.checkNotNullParameter(b0, "createCommentUseCase");
        A.checkNotNullParameter(h0, "modifyCommentUseCase");
        A.checkNotNullParameter(c0, "deleteCommentUseCase");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        A.checkNotNullParameter(s, "postId");
        super(null, 1, null);
        this.r = b0;
        this.s = h0;
        this.t = c0;
        this.u = ocafeUserStatusController0;
        this.v = v;
        this.w = s;
        this.x = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.B = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public static final Object access$create$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, d d0) {
        return a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    public static final Object access$modify$handleAuthError$0(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, d d0) {
        return a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    public final void create(CommentRequest commentRequest0) {
        A.checkNotNullParameter(commentRequest0, "requestModel");
        CommentCreateRequestModel commentCreateRequestModel0 = commentRequest0.toRequestModel();
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.r.invoke(this.v, this.w, commentCreateRequestModel0), new p(commentRequest0, null) {
            final CommentRequest $requestModel;
            Object L$0;
            int label;

            {
                OtableWriteCommentViewModel.this = otableWriteCommentViewModel0;
                this.$requestModel = commentRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.create.1(OtableWriteCommentViewModel.this, this.$requestModel, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeWriteCommentResponseModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeWriteCommentResponseModel ocafeWriteCommentResponseModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.create.1)this.create(ocafeWriteCommentResponseModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeWriteCommentResponseModel ocafeWriteCommentResponseModel0 = (OcafeWriteCommentResponseModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.comment.a a0 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.a(((OtablePostComment)net.daum.android.cafe.v5.presentation.base.b.from$default(OtablePostComment.Companion, ocafeWriteCommentResponseModel0.getComment(), null, 2, null)), this.$requestModel);
                        this.L$0 = null;
                        this.label = 1;
                        return OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnCreatedCommentEvent(), a0, this) == object1 ? object1 : L.INSTANCE;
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
        }), new ErrorHandlerList(new p[]{new p() {
            {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return OtableWriteCommentViewModel.access$create$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }}).then(new p(null) {
            Object L$0;
            int label;

            {
                OtableWriteCommentViewModel.this = otableWriteCommentViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.create.3(OtableWriteCommentViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.create.3)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OcafeErrorCode ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
                        if(!(ocafeErrorCode0 instanceof CannotUseIllegalityFilming)) {
                            goto label_14;
                        }
                        List list0 = ((CannotUseIllegalityFilming)ocafeError$Api0.getErrorCode()).getBlackImages();
                        this.L$0 = ocafeError$Api0;
                        this.label = 1;
                        if(OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnDetectBlackImagesEvent(), list0, this) == object1) {
                            return object1;
                        label_14:
                            if(!(ocafeErrorCode0 instanceof CommentWriteRequireTerm) && !(ocafeErrorCode0 instanceof CommentExceededWriteRateLimit)) {
                                this.L$0 = null;
                                this.label = 2;
                                return OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnErrorUpdatedComment(), L.INSTANCE, this) == object1 ? object1 : a.boxBoolean(false);
                            }
                            E e0 = new E(ocafeError$Api0, null, null, true, 0, 0, 54, null);
                            return a.boxBoolean(OtableWriteCommentViewModel.this.tryEmit(OtableWriteCommentViewModel.this.getShowAlertMessageEvent(), e0));
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return a.boxBoolean(false);
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                E e1 = new E(ocafeError$Api0, null, null, true, 0, 0, 54, null);
                OtableWriteCommentViewModel.this.tryEmit(OtableWriteCommentViewModel.this.getShowAlertMessageEvent(), e1);
                return a.boxBoolean(true);
            }
        })), null, 1, null);
    }

    public final void delete(OtableRequestCommentId otableRequestCommentId0) {
        A.checkNotNullParameter(otableRequestCommentId0, "commentId");
        this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.comment_delete_title, new Object[0]), new F(new U(1, this, otableRequestCommentId0)), I.INSTANCE, true, Z0.comment_delete_confirm, Z0.cancel));
    }

    public final b getCreateCommentUseCase() {
        return this.r;
    }

    public final c getDeleteCommentUseCase() {
        return this.t;
    }

    public final h getModifyCommentUseCase() {
        return this.s;
    }

    public final r getOnCreatedCommentEvent() {
        return this.x;
    }

    public final r getOnDeletedCommentEvent() {
        return this.z;
    }

    public final r getOnDetectBlackImagesEvent() {
        return this.B;
    }

    public final r getOnErrorUpdatedComment() {
        return this.A;
    }

    public final r getOnUpdatedCommentEvent() {
        return this.y;
    }

    public final String getPostId() {
        return this.w;
    }

    public final long getTableId() {
        return this.v;
    }

    public final void modify(String s, CommentRequest commentRequest0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(commentRequest0, "requestModel");
        CommentCreateRequestModel commentCreateRequestModel0 = commentRequest0.toRequestModel();
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.s.invoke(this.v, this.w, s, commentCreateRequestModel0), new p(commentRequest0, null) {
            final CommentRequest $requestModel;
            Object L$0;
            int label;

            {
                OtableWriteCommentViewModel.this = otableWriteCommentViewModel0;
                this.$requestModel = commentRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.modify.1(OtableWriteCommentViewModel.this, this.$requestModel, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeModifyCommentResponseModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeModifyCommentResponseModel ocafeModifyCommentResponseModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.modify.1)this.create(ocafeModifyCommentResponseModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeModifyCommentResponseModel ocafeModifyCommentResponseModel0 = (OcafeModifyCommentResponseModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Pair pair0 = new Pair(net.daum.android.cafe.v5.presentation.base.b.from$default(OtablePostComment.Companion, ocafeModifyCommentResponseModel0.getComment(), null, 2, null), a.boxBoolean(this.$requestModel.isBest()));
                        this.L$0 = null;
                        this.label = 1;
                        return OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnUpdatedCommentEvent(), pair0, this) == object1 ? object1 : L.INSTANCE;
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
        }), new ErrorHandlerList(new p[]{new p() {
            {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return OtableWriteCommentViewModel.access$modify$handleAuthError$0(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }}).then(new p(null) {
            int label;

            {
                OtableWriteCommentViewModel.this = otableWriteCommentViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.modify.3(OtableWriteCommentViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel.modify.3)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnErrorUpdatedComment(), L.INSTANCE, this) == object1 ? object1 : a.boxBoolean(true);
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return a.boxBoolean(true);
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        })), null, 1, null);
    }

    public final void showReplyTargetChangedAlert(U7.a a0, U7.a a1) {
        A.checkNotNullParameter(a0, "doOnOk");
        A.checkNotNullParameter(a1, "doOnCancel");
        this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.AlertDialog_comment_change_reply_target, new Object[0]), new F(a0), new F(a1), false, 0, 0, 56, null));
    }
}

