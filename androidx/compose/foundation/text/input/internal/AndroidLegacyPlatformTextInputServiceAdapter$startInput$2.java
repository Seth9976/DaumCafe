package androidx.compose.foundation.text.input.internal;

import O7.d;
import U7.l;
import U7.p;
import androidx.compose.foundation.text.handwriting.b;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.platform.b1;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.z;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;

@d(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {0x7B}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/b1;", "", "<anonymous>", "(Landroidx/compose/ui/platform/b1;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
final class AndroidLegacyPlatformTextInputServiceAdapter.startInput.2 extends SuspendLambda implements p {
    final l $initializeRequest;
    final U $node;
    private Object L$0;
    int label;

    public AndroidLegacyPlatformTextInputServiceAdapter.startInput.2(l l0, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter0, U u0, kotlin.coroutines.d d0) {
        this.$initializeRequest = l0;
        AndroidLegacyPlatformTextInputServiceAdapter.this = androidLegacyPlatformTextInputServiceAdapter0;
        this.$node = u0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new AndroidLegacyPlatformTextInputServiceAdapter.startInput.2(this.$initializeRequest, AndroidLegacyPlatformTextInputServiceAdapter.this, this.$node, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(b1 b10, kotlin.coroutines.d d0) {
        return ((AndroidLegacyPlatformTextInputServiceAdapter.startInput.2)this.create(b10, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((b1)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1 androidLegacyPlatformTextInputServiceAdapter$startInput$2$10 = new p(this.$initializeRequest, AndroidLegacyPlatformTextInputServiceAdapter.this, this.$node, null) {
                    final b1 $$this$launchTextInputSession;
                    final l $initializeRequest;
                    final U $node;
                    private Object L$0;
                    int label;

                    {
                        this.$$this$launchTextInputSession = b10;
                        this.$initializeRequest = l0;
                        AndroidLegacyPlatformTextInputServiceAdapter.this = androidLegacyPlatformTextInputServiceAdapter0;
                        this.$node = u0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1(this.$$this$launchTextInputSession, this.$initializeRequest, AndroidLegacyPlatformTextInputServiceAdapter.this, this.$node, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                V v0 = (V)this.L$0;
                                P p0 = (P)W.getInputMethodManagerFactory().invoke(this.$$this$launchTextInputSession.getView());
                                LegacyTextInputMethodRequest legacyTextInputMethodRequest0 = new LegacyTextInputMethodRequest(this.$$this$launchTextInputSession.getView(), new l() {
                                    final U $node;

                                    {
                                        this.$node = u0;
                                        super(1, z.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-58bKbWc(((I0)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-58bKbWc(float[] arr_f) {
                                        AndroidLegacyPlatformTextInputServiceAdapter.access$startInput$localToScreen(this.$node, arr_f);
                                    }
                                }, p0);
                                if(b.isStylusHandwritingSupported()) {
                                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(p0, null) {
                                        final P $inputMethodManager;
                                        int label;

                                        {
                                            AndroidLegacyPlatformTextInputServiceAdapter.this = androidLegacyPlatformTextInputServiceAdapter0;
                                            this.$inputMethodManager = p0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                            return new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1(AndroidLegacyPlatformTextInputServiceAdapter.this, this.$inputMethodManager, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                            return ((androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    if(MonotonicFrameClockKt.withFrameMillis(androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1.INSTANCE, this) == object1) {
                                                        return object1;
                                                    }
                                                    goto label_8;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                label_8:
                                                    O o0 = AndroidLegacyPlatformTextInputServiceAdapter.access$getStylusHandwritingTrigger(AndroidLegacyPlatformTextInputServiceAdapter.this);
                                                    if(o0 != null) {
                                                        androidx.compose.foundation.text.input.internal.a a0 = new androidx.compose.foundation.text.input.internal.a(this.$inputMethodManager);
                                                        this.label = 2;
                                                        if(o0.collect(a0, this) != object1) {
                                                            throw new KotlinNothingValueException();
                                                        }
                                                        return object1;
                                                    }
                                                    return L.INSTANCE;
                                                }
                                                case 2: {
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            r.throwOnFailure(object0);
                                            throw new KotlinNothingValueException();

                                            @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                            final class androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1 extends Lambda implements l {
                                                public static final androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1 INSTANCE;

                                                static {
                                                    androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1.INSTANCE = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1();
                                                }

                                                public androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.startInput.2.1.1.1() {
                                                    super(1);
                                                }

                                                @Override  // U7.l
                                                public Object invoke(Object object0) {
                                                    this.invoke(((Number)object0).longValue());
                                                    return L.INSTANCE;
                                                }

                                                public final void invoke(long v) {
                                                }
                                            }

                                        }
                                    }, 3, null);
                                }
                                l l0 = this.$initializeRequest;
                                if(l0 != null) {
                                    l0.invoke(legacyTextInputMethodRequest0);
                                }
                                AndroidLegacyPlatformTextInputServiceAdapter.access$setCurrentRequest$p(AndroidLegacyPlatformTextInputServiceAdapter.this, legacyTextInputMethodRequest0);
                                try {
                                    this.label = 1;
                                    if(this.$$this$launchTextInputSession.startInputMethod(legacyTextInputMethodRequest0, this) == object1) {
                                        return object1;
                                    label_16:
                                        r.throwOnFailure(object0);
                                    }
                                    throw new KotlinNothingValueException();
                                }
                                catch(Throwable throwable0) {
                                    break;
                                }
                            }
                            case 1: {
                                goto label_16;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        AndroidLegacyPlatformTextInputServiceAdapter.access$setCurrentRequest$p(AndroidLegacyPlatformTextInputServiceAdapter.this, null);
                        throw throwable0;
                    }
                };
                this.label = 1;
                if(kotlinx.coroutines.W.coroutineScope(androidLegacyPlatformTextInputServiceAdapter$startInput$2$10, this) == object1) {
                    return object1;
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
        throw new KotlinNothingValueException();
    }
}

