package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.content.internal.e;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.v;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.O;

public abstract class AndroidTextInputSession_androidKt {
    public static final boolean TIA_DEBUG = false;
    public static final String[] a;

    static {
        AndroidTextInputSession_androidKt.a = new String[]{"*/*", "image/*", "video/*"};
    }

    public static void getTIA_DEBUG$annotations() {
    }

    public static final Object platformSpecificTextInputSession(b1 b10, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, v v0, e e0, l l0, r r0, O o0, F1 f10, d d0) {
        androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.2 androidTextInputSession_androidKt$platformSpecificTextInputSession$20;
        if(d0 instanceof androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.2) {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$20 = (androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.2)d0;
            int v1 = androidTextInputSession_androidKt$platformSpecificTextInputSession$20.label;
            if((v1 & 0x80000000) == 0) {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$20 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, null, this);
                    }
                };
            }
            else {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$20.label = v1 ^ 0x80000000;
            }
        }
        else {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$20 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, null, this);
                }
            };
        }
        Object object0 = androidTextInputSession_androidKt$platformSpecificTextInputSession$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidTextInputSession_androidKt$platformSpecificTextInputSession$20.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3 androidTextInputSession_androidKt$platformSpecificTextInputSession$30 = new p(o0, transformedTextFieldState0, textLayoutState0, r0, b10, v0, e0, l0, f10, null) {
                    final r $composeImm;
                    final v $imeOptions;
                    final TextLayoutState $layoutState;
                    final l $onImeAction;
                    final e $receiveContentConfiguration;
                    final TransformedTextFieldState $state;
                    final O $stylusHandwritingTrigger;
                    final b1 $this_platformSpecificTextInputSession;
                    final F1 $viewConfiguration;
                    private Object L$0;
                    int label;

                    {
                        this.$stylusHandwritingTrigger = o0;
                        this.$state = transformedTextFieldState0;
                        this.$layoutState = textLayoutState0;
                        this.$composeImm = r0;
                        this.$this_platformSpecificTextInputSession = b10;
                        this.$imeOptions = v0;
                        this.$receiveContentConfiguration = e0;
                        this.$onImeAction = l0;
                        this.$viewConfiguration = f10;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3(this.$stylusHandwritingTrigger, this.$state, this.$layoutState, this.$composeImm, this.$this_platformSpecificTextInputSession, this.$imeOptions, this.$receiveContentConfiguration, this.$onImeAction, this.$viewConfiguration, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                V v0 = (V)this.L$0;
                                androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.1 androidTextInputSession_androidKt$platformSpecificTextInputSession$3$10 = new p(this.$composeImm, null) {
                                    final r $composeImm;
                                    final TransformedTextFieldState $state;
                                    int label;

                                    {
                                        this.$state = transformedTextFieldState0;
                                        this.$composeImm = r0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.1(this.$state, this.$composeImm, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                kotlin.r.throwOnFailure(object0);
                                                androidx.compose.foundation.text.input.internal.d d0 = new androidx.compose.foundation.text.input.internal.d(this.$composeImm);
                                                this.label = 1;
                                                if(this.$state.collectImeNotifications(d0, this) == object1) {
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
                                        throw new KotlinNothingValueException();
                                    }

                                    private static final void invokeSuspend$lambda$0(r r0, androidx.compose.foundation.text.input.l l0, androidx.compose.foundation.text.input.l l1, boolean z) {
                                        long v = l0.getSelection-d9O1mEE();
                                        long v1 = l1.getSelection-d9O1mEE();
                                        h0 h00 = l0.getComposition-MzsxiRA();
                                        h0 h01 = l1.getComposition-MzsxiRA();
                                        if(z && l0.getComposition-MzsxiRA() != null && !l0.contentEquals(l1)) {
                                            ((s)r0).restartInput();
                                            return;
                                        }
                                        if(!h0.equals-impl0(v, v1) || !A.areEqual(h00, h01)) {
                                            int v2 = h0.getMin-impl(v1);
                                            int v3 = h0.getMax-impl(v1);
                                            int v4 = -1;
                                            int v5 = h01 == null ? -1 : h0.getMin-impl(h01.unbox-impl());
                                            if(h01 != null) {
                                                v4 = h0.getMax-impl(h01.unbox-impl());
                                            }
                                            ((s)r0).updateSelection(v2, v3, v5, v4);
                                        }
                                    }
                                };
                                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, androidTextInputSession_androidKt$platformSpecificTextInputSession$3$10, 1, null);
                                O o0 = this.$stylusHandwritingTrigger;
                                if(o0 != null) {
                                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(this.$composeImm, null) {
                                        final r $composeImm;
                                        final O $it;
                                        int label;

                                        {
                                            this.$it = o0;
                                            this.$composeImm = r0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1(this.$it, this.$composeImm, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    kotlin.r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    if(MonotonicFrameClockKt.withFrameMillis(androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1.INSTANCE, this) == object1) {
                                                        return object1;
                                                    }
                                                    goto label_8;
                                                }
                                                case 1: {
                                                    kotlin.r.throwOnFailure(object0);
                                                label_8:
                                                    androidx.compose.foundation.text.input.internal.e e0 = new androidx.compose.foundation.text.input.internal.e(this.$composeImm);
                                                    this.label = 2;
                                                    if(this.$it.collect(e0, this) == object1) {
                                                        return object1;
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    kotlin.r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            throw new KotlinNothingValueException();

                                            @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                            final class androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1 extends Lambda implements l {
                                                public static final androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1 INSTANCE;

                                                static {
                                                    androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1.INSTANCE = new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1();
                                                }

                                                public androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.2.1.1() {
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
                                C c0 = new C(this.$state, this.$layoutState, this.$composeImm, v0);
                                c c1 = new c(this.$state, this.$imeOptions, this.$receiveContentConfiguration, this.$composeImm, this.$onImeAction, c0, this.$layoutState, this.$viewConfiguration);
                                this.label = 1;
                                if(this.$this_platformSpecificTextInputSession.startInputMethod(c1, this) == object1) {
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
                        throw new KotlinNothingValueException();

                        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                        final class androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.3.1 extends Lambda implements U7.a {
                            final TransformedTextFieldState $state;

                            public androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.3.1(TransformedTextFieldState transformedTextFieldState0) {
                                this.$state = transformedTextFieldState0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final String invoke() {
                                return "createInputConnection(value=\"" + this.$state.getVisualText() + "\")";
                            }
                        }

                    }

                    private static final InputConnection invokeSuspend$lambda$2(TransformedTextFieldState transformedTextFieldState0, v v0, e e0, r r0, l l0, C c0, TextLayoutState textLayoutState0, F1 f10, EditorInfo editorInfo0) {
                        new androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.3.1(transformedTextFieldState0);
                        f f0 = new f(transformedTextFieldState0, r0, l0, e0, c0, textLayoutState0, f10);
                        I.update-pLxbY9I(editorInfo0, transformedTextFieldState0.getVisualText(), transformedTextFieldState0.getVisualText().getSelection-d9O1mEE(), v0, (e0 == null ? null : AndroidTextInputSession_androidKt.a));
                        return new StatelessInputConnection(f0, editorInfo0);
                    }
                };
                androidTextInputSession_androidKt$platformSpecificTextInputSession$20.label = 1;
                if(W.coroutineScope(androidTextInputSession_androidKt$platformSpecificTextInputSession$30, androidTextInputSession_androidKt$platformSpecificTextInputSession$20) == object1) {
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
        throw new KotlinNothingValueException();
    }

    public static final Object platformSpecificTextInputSession(b1 b10, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, v v0, e e0, l l0, O o0, F1 f10, d d0) {
        androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.1 androidTextInputSession_androidKt$platformSpecificTextInputSession$10;
        if(d0 instanceof androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.1) {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$10 = (androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.1)d0;
            int v1 = androidTextInputSession_androidKt$platformSpecificTextInputSession$10.label;
            if((v1 & 0x80000000) == 0) {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, this);
                    }
                };
            }
            else {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, this);
                }
            };
        }
        Object object0 = androidTextInputSession_androidKt$platformSpecificTextInputSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidTextInputSession_androidKt$platformSpecificTextInputSession$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                r r0 = x.ComposeInputMethodManager(b10.getView());
                androidTextInputSession_androidKt$platformSpecificTextInputSession$10.label = 1;
                if(AndroidTextInputSession_androidKt.platformSpecificTextInputSession(b10, transformedTextFieldState0, textLayoutState0, v0, e0, l0, r0, o0, f10, androidTextInputSession_androidKt$platformSpecificTextInputSession$10) == object1) {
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
        throw new KotlinNothingValueException();
    }

    public static Object platformSpecificTextInputSession$default(b1 b10, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, v v0, e e0, l l0, O o0, F1 f10, d d0, int v1, Object object0) {
        O o1 = (v1 & 0x20) == 0 ? o0 : null;
        return (v1 & 0x40) == 0 ? AndroidTextInputSession_androidKt.platformSpecificTextInputSession(b10, transformedTextFieldState0, textLayoutState0, v0, e0, l0, o1, f10, d0) : AndroidTextInputSession_androidKt.platformSpecificTextInputSession(b10, transformedTextFieldState0, textLayoutState0, v0, e0, l0, o1, null, d0);
    }
}

