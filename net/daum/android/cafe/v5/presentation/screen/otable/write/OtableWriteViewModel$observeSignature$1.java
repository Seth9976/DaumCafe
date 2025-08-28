package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.extension.U;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$observeSignature$1", f = "OtableWriteViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.observeSignature.1 extends SuspendLambda implements p {
    int label;

    public OtableWriteViewModel.observeSignature.1(OtableWriteViewModel otableWriteViewModel0, kotlin.coroutines.d d0) {
        OtableWriteViewModel.this = otableWriteViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteViewModel.observeSignature.1(OtableWriteViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.observeSignature.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.observeSignature.1.1 otableWriteViewModel$observeSignature$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OtableWriteViewModel.this = otableWriteViewModel0;
                        super(2, d0);
                    }

                    public static String a() {
                        return "다음카페 테이블";
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.observeSignature.1.1(OtableWriteViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(String s, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.observeSignature.1.1)this.create(s, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        String s = (String)this.L$0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                String s1 = U.ifNullOrBlank(s, new E(0));
                                this.L$0 = null;
                                this.label = 1;
                                return OtableWriteViewModel.access$getSignatureFeature$p(OtableWriteViewModel.this).set(s1, this) == object1 ? object1 : L.INSTANCE;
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

                    private static final String invokeSuspend$lambda$0() [...] // Inlined contents
                };
                this.label = 1;
                return j.collectLatest(OtableWriteViewModel.this.getTableNameFlow(), otableWriteViewModel$observeSignature$1$10, this) == object1 ? object1 : L.INSTANCE;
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

