package androidx.compose.ui.platform;

import O7.f;
import U7.l;
import U7.p;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.text.input.a0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.s;

public final class AndroidPlatformTextInputSession implements c1, V {
    public static final int $stable = 8;
    public final View b;
    public final a0 c;
    public final V d;
    public final AtomicReference e;

    public AndroidPlatformTextInputSession(View view0, a0 a00, V v0) {
        super();
        this.b = view0;
        this.c = a00;
        this.d = v0;
        this.e = SessionMutex.constructor-impl();
    }

    public final InputConnection createInputConnection(EditorInfo editorInfo0) {
        InputMethodSession inputMethodSession0 = (InputMethodSession)SessionMutex.getCurrentSession-impl(this.e);
        return inputMethodSession0 == null ? null : inputMethodSession0.createInputConnection(editorInfo0);
    }

    @Override  // androidx.compose.ui.platform.c1, kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.d.getCoroutineContext();
    }

    @Override  // androidx.compose.ui.platform.c1
    public View getView() {
        return this.b;
    }

    public final boolean isReadyForConnection() {
        InputMethodSession inputMethodSession0 = (InputMethodSession)SessionMutex.getCurrentSession-impl(this.e);
        return inputMethodSession0 != null && inputMethodSession0.isActive();
    }

    @Override  // androidx.compose.ui.platform.c1
    public Object startInputMethod(Z0 z00, d d0) {
        androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.1 androidPlatformTextInputSession$startInputMethod$10;
        if(d0 instanceof androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.1) {
            androidPlatformTextInputSession$startInputMethod$10 = (androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.1)d0;
            int v = androidPlatformTextInputSession$startInputMethod$10.label;
            if((v & 0x80000000) == 0) {
                androidPlatformTextInputSession$startInputMethod$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidPlatformTextInputSession.this.startInputMethod(null, this);
                    }
                };
            }
            else {
                androidPlatformTextInputSession$startInputMethod$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidPlatformTextInputSession$startInputMethod$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidPlatformTextInputSession.this.startInputMethod(null, this);
                }
            };
        }
        Object object0 = androidPlatformTextInputSession$startInputMethod$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidPlatformTextInputSession$startInputMethod$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.2 androidPlatformTextInputSession$startInputMethod$20 = new l(this) {
                    final Z0 $request;

                    {
                        this.$request = z00;
                        AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                        super(1);
                    }

                    public final InputMethodSession invoke(V v0) {
                        androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.2.1 androidPlatformTextInputSession$startInputMethod$2$10 = new U7.a() {
                            {
                                AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                W.cancel$default(AndroidPlatformTextInputSession.this.d, null, 1, null);
                            }
                        };
                        return new InputMethodSession(this.$request, androidPlatformTextInputSession$startInputMethod$2$10);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((V)object0));
                    }
                };
                androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.3 androidPlatformTextInputSession$startInputMethod$30 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.3(AndroidPlatformTextInputSession.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(InputMethodSession inputMethodSession0, d d0) {
                        return ((androidx.compose.ui.platform.AndroidPlatformTextInputSession.startInputMethod.3)this.create(inputMethodSession0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((InputMethodSession)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                InputMethodSession inputMethodSession0 = (InputMethodSession)this.L$0;
                                this.L$0 = inputMethodSession0;
                                this.L$1 = AndroidPlatformTextInputSession.this;
                                this.label = 1;
                                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                                s0.initCancellability();
                                AndroidPlatformTextInputSession.this.c.startInput();
                                s0.invokeOnCancellation(new l(AndroidPlatformTextInputSession.this) {
                                    final InputMethodSession $methodSession;

                                    {
                                        this.$methodSession = inputMethodSession0;
                                        AndroidPlatformTextInputSession.this = androidPlatformTextInputSession0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((Throwable)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(Throwable throwable0) {
                                        this.$methodSession.dispose();
                                        AndroidPlatformTextInputSession.this.c.stopInput();
                                    }
                                });
                                Object object2 = s0.getResult();
                                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                                    f.probeCoroutineSuspended(this);
                                }
                                if(object2 == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                AndroidPlatformTextInputSession androidPlatformTextInputSession0 = (AndroidPlatformTextInputSession)this.L$1;
                                InputMethodSession inputMethodSession1 = (InputMethodSession)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        throw new KotlinNothingValueException();
                    }
                };
                androidPlatformTextInputSession$startInputMethod$10.label = 1;
                if(SessionMutex.withSessionCancellingPrevious-impl(this.e, androidPlatformTextInputSession$startInputMethod$20, androidPlatformTextInputSession$startInputMethod$30, androidPlatformTextInputSession$startInputMethod$10) == object1) {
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

