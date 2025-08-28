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
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$write$1", f = "OtableWriteViewModel.kt", i = {0, 0}, l = {0x97}, m = "invokeSuspend", n = {"targetTableId", "$i$a$-let-OtableWriteViewModel$write$1$1"}, s = {"J$0", "I$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.write.1 extends SuspendLambda implements p {
    final String $content;
    final Write $this_write;
    final String $title;
    int I$0;
    long J$0;
    int label;

    public OtableWriteViewModel.write.1(Write otableWriteMode$Write0, OtableWriteViewModel otableWriteViewModel0, String s, String s1, kotlin.coroutines.d d0) {
        this.$this_write = otableWriteMode$Write0;
        OtableWriteViewModel.this = otableWriteViewModel0;
        this.$title = s;
        this.$content = s1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteViewModel.write.1(this.$this_write, OtableWriteViewModel.this, this.$title, this.$content, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.write.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                WriteTargetTable writeTargetTable0 = this.$this_write.getWriteTargetTable();
                if(writeTargetTable0 != null) {
                    long v = writeTargetTable0.getTableId();
                    net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.1 otableWriteViewModel$write$1$1$10 = new l(v, this.$title, this.$content, null) {
                        final String $content;
                        final long $targetTableId;
                        final String $title;
                        int label;

                        {
                            OtableWriteViewModel.this = otableWriteViewModel0;
                            this.$targetTableId = v;
                            this.$title = s;
                            this.$content = s1;
                            super(1, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.1(OtableWriteViewModel.this, this.$targetTableId, this.$title, this.$content, d0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((kotlin.coroutines.d)object0));
                        }

                        public final Object invoke(kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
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
                                    h h0 = OtableWriteViewModel.access$getCreatePostUseCase$p(OtableWriteViewModel.this).invoke(this.$targetTableId, postCreateRequestModel0);
                                    ErrorHandlerList errorHandlerList0 = new ErrorHandlerList(new p[]{new p() {
                                        {
                                            super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                            return net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.write.1.1.1.invokeSuspend$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
                                        }
                                    }});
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
                    h h0 = OtableWriteViewModel.access$withTimer(OtableWriteViewModel.this, otableWriteViewModel$write$1$1$10);
                    OtableWriteViewModel.write.1.1.2 otableWriteViewModel$write$1$1$20 = new OtableWriteViewModel.write.1.1.2(OtableWriteViewModel.this, v, this.$title);
                    this.J$0 = v;
                    this.I$0 = 0;
                    this.label = 1;
                    if(h0.collect(otableWriteViewModel$write$1$1$20, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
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

