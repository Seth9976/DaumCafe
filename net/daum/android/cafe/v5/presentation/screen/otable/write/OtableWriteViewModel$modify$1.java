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
import net.daum.android.cafe.v5.domain.model.request.PostModifyRequestModel;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$modify$1", f = "OtableWriteViewModel.kt", i = {}, l = {206}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.modify.1 extends SuspendLambda implements p {
    final String $content;
    final Modify $this_modify;
    final String $title;
    int label;

    public OtableWriteViewModel.modify.1(OtableWriteViewModel otableWriteViewModel0, Modify otableWriteMode$Modify0, String s, String s1, kotlin.coroutines.d d0) {
        OtableWriteViewModel.this = otableWriteViewModel0;
        this.$this_modify = otableWriteMode$Modify0;
        this.$title = s;
        this.$content = s1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteViewModel.modify.1(OtableWriteViewModel.this, this.$this_modify, this.$title, this.$content, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.modify.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.modify.1.1 otableWriteViewModel$modify$1$10 = new l(this.$this_modify, this.$title, this.$content, null) {
                    final String $content;
                    final Modify $this_modify;
                    final String $title;
                    int label;

                    {
                        OtableWriteViewModel.this = otableWriteViewModel0;
                        this.$this_modify = otableWriteMode$Modify0;
                        this.$title = s;
                        this.$content = s1;
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.modify.1.1(OtableWriteViewModel.this, this.$this_modify, this.$title, this.$content, d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.modify.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                if(OtableWriteViewModel.this.emit(OtableWriteViewModel.this.getPostProgressDialogFlow(), c.INSTANCE, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            case 2: {
                                r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        long v = this.$this_modify.getWriteTargetTable().getTableId();
                        boolean z = OtableWriteViewModel.this.getPostSetting().isCopyAllowed();
                        PhotoSize photoSize0 = OtableWriteViewModel.this.getPostSetting().getPhotoSize();
                        PostImageSizeConfigModel postImageSizeConfigModel0 = OtableWriteViewModel.access$toRequestModel(OtableWriteViewModel.this, photoSize0);
                        PostModifyRequestModel postModifyRequestModel0 = new PostModifyRequestModel(this.$title, this.$content, z, postImageSizeConfigModel0);
                        h h0 = OtableWriteViewModel.access$getModifyPostUseCase$p(OtableWriteViewModel.this).invoke(v, this.$this_modify.getPostId(), postModifyRequestModel0);
                        h h1 = OtableWriteViewModel.this.showLoading(h0);
                        ErrorHandlerList errorHandlerList0 = new ErrorHandlerList(new p[]{new p() {
                            {
                                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                return net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.modify.1.1.invokeSuspend$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
                            }
                        }});
                        h h2 = OtableWriteViewModel.this.onError(h1, errorHandlerList0);
                        h h3 = CafeAsyncStateFlow.applyCommonErrorHandling$default(OtableWriteViewModel.this, h2, null, 1, null);
                        this.label = 2;
                        object0 = OtableWriteViewModel.this.success(h3, this);
                        return object0 == object1 ? object1 : object0;
                    }

                    private static final Object invokeSuspend$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
                        return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
                    }
                };
                h h0 = OtableWriteViewModel.access$withTimer(OtableWriteViewModel.this, otableWriteViewModel$modify$1$10);
                D d0 = new D(OtableWriteViewModel.this, this.$this_modify, this.$title);
                this.label = 1;
                return h0.collect(d0, this) == object1 ? object1 : L.INSTANCE;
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

