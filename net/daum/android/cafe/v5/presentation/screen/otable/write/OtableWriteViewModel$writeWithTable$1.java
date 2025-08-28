package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;
import net.daum.android.cafe.v5.domain.model.request.PostCreateRequestModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.PostExceededWriteRateLimit;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.PostWriteRequireTerm;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$writeWithTable$1", f = "OtableWriteViewModel.kt", i = {}, l = {0xB6}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.writeWithTable.1 extends SuspendLambda implements p {
    final String $content;
    final WriteWithTable $this_writeWithTable;
    final String $title;
    int label;

    public OtableWriteViewModel.writeWithTable.1(OtableWriteViewModel otableWriteViewModel0, WriteWithTable otableWriteMode$WriteWithTable0, String s, String s1, kotlin.coroutines.d d0) {
        OtableWriteViewModel.this = otableWriteViewModel0;
        this.$this_writeWithTable = otableWriteMode$WriteWithTable0;
        this.$title = s;
        this.$content = s1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteViewModel.writeWithTable.1(OtableWriteViewModel.this, this.$this_writeWithTable, this.$title, this.$content, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.writeWithTable.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1 otableWriteViewModel$writeWithTable$1$10 = new l(this.$this_writeWithTable, this.$title, this.$content, null) {
                    final String $content;
                    final WriteWithTable $this_writeWithTable;
                    final String $title;
                    int label;

                    {
                        OtableWriteViewModel.this = otableWriteViewModel0;
                        this.$this_writeWithTable = otableWriteMode$WriteWithTable0;
                        this.$title = s;
                        this.$content = s1;
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1(OtableWriteViewModel.this, this.$this_writeWithTable, this.$title, this.$content, d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                boolean z = OtableWriteViewModel.this.getPostSetting().isCopyAllowed();
                                PhotoSize photoSize0 = OtableWriteViewModel.this.getPostSetting().getPhotoSize();
                                PostImageSizeConfigModel postImageSizeConfigModel0 = OtableWriteViewModel.access$toRequestModel(OtableWriteViewModel.this, photoSize0);
                                PostCreateRequestModel postCreateRequestModel0 = new PostCreateRequestModel(this.$title, this.$content, z, postImageSizeConfigModel0);
                                h h0 = OtableWriteViewModel.access$getCreatePostUseCase$p(OtableWriteViewModel.this).invoke(this.$this_writeWithTable.getWriteTargetTable().getTableId(), postCreateRequestModel0);
                                ErrorHandlerList errorHandlerList0 = new ErrorHandlerList(new p[]{new p() {
                                    {
                                        super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                        return net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1.invokeSuspend$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
                                    }
                                }}).then(new p(null) {
                                    Object L$0;
                                    int label;

                                    {
                                        OtableWriteViewModel.this = otableWriteViewModel0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1.2(OtableWriteViewModel.this, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.writeWithTable.1.1.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Api ocafeError$Api0 = (Api)this.L$0;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        OcafeErrorCode ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
                                        if(!(ocafeErrorCode0 instanceof PostExceededWriteRateLimit) && !(ocafeErrorCode0 instanceof PostWriteRequireTerm)) {
                                            return O7.a.boxBoolean(false);
                                        }
                                        E e0 = new E(ocafeError$Api0, null, null, true, 0, 0, 54, null);
                                        return O7.a.boxBoolean(OtableWriteViewModel.this.tryEmit(OtableWriteViewModel.this.getShowAlertMessageEvent(), e0));
                                    }
                                });
                                h h1 = OtableWriteViewModel.this.onError(h0, errorHandlerList0);
                                h h2 = CafeAsyncStateFlow.applyCommonErrorHandling$default(OtableWriteViewModel.this, h1, null, 1, null);
                                this.label = 1;
                                object0 = OtableWriteViewModel.this.success(h2, this);
                                return object0 == object1 ? object1 : object0;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }

                    private static final Object invokeSuspend$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
                        return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
                    }
                };
                h h0 = OtableWriteViewModel.access$withTimer(OtableWriteViewModel.this, otableWriteViewModel$writeWithTable$1$10);
                OtableWriteViewModel.writeWithTable.1.2 otableWriteViewModel$writeWithTable$1$20 = new OtableWriteViewModel.writeWithTable.1.2(OtableWriteViewModel.this, this.$this_writeWithTable, this.$title);
                this.label = 1;
                return h0.collect(otableWriteViewModel$writeWithTable$1$20, this) == object1 ? object1 : L.INSTANCE;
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
}

