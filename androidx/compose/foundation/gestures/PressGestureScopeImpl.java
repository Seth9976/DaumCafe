package androidx.compose.foundation.gestures;

import O.l;
import g0.e;
import g0.o;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class PressGestureScopeImpl implements H, e {
    public static final int $stable;
    public final e b;
    public boolean c;
    public boolean d;
    public final b e;

    public PressGestureScopeImpl(e e0) {
        super();
        this.b = e0;
        this.e = MutexKt.Mutex(false);
    }

    @Override  // androidx.compose.foundation.gestures.H
    public Object awaitRelease(d d0) {
        androidx.compose.foundation.gestures.PressGestureScopeImpl.awaitRelease.1 pressGestureScopeImpl$awaitRelease$10;
        if(d0 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl.awaitRelease.1) {
            pressGestureScopeImpl$awaitRelease$10 = (androidx.compose.foundation.gestures.PressGestureScopeImpl.awaitRelease.1)d0;
            int v = pressGestureScopeImpl$awaitRelease$10.label;
            if((v & 0x80000000) == 0) {
                pressGestureScopeImpl$awaitRelease$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        PressGestureScopeImpl.this = pressGestureScopeImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PressGestureScopeImpl.this.awaitRelease(this);
                    }
                };
            }
            else {
                pressGestureScopeImpl$awaitRelease$10.label = v ^ 0x80000000;
            }
        }
        else {
            pressGestureScopeImpl$awaitRelease$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    PressGestureScopeImpl.this = pressGestureScopeImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PressGestureScopeImpl.this.awaitRelease(this);
                }
            };
        }
        Object object0 = pressGestureScopeImpl$awaitRelease$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pressGestureScopeImpl$awaitRelease$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pressGestureScopeImpl$awaitRelease$10.label = 1;
                object0 = this.tryAwaitRelease(pressGestureScopeImpl$awaitRelease$10);
                if(object0 == object1) {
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
        if(!((Boolean)object0).booleanValue()) {
            throw new GestureCancellationException("The press gesture was canceled.");
        }
        return L.INSTANCE;
    }

    public final void cancel() {
        this.d = true;
        kotlinx.coroutines.sync.a.unlock$default(this.e, null, 1, null);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float getFontScale() {
        return this.b.getFontScale();
    }

    public final void release() {
        this.c = true;
        kotlinx.coroutines.sync.a.unlock$default(this.e, null, 1, null);
    }

    public final Object reset(d d0) {
        PressGestureScopeImpl pressGestureScopeImpl0;
        androidx.compose.foundation.gestures.PressGestureScopeImpl.reset.1 pressGestureScopeImpl$reset$10;
        if(d0 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl.reset.1) {
            pressGestureScopeImpl$reset$10 = (androidx.compose.foundation.gestures.PressGestureScopeImpl.reset.1)d0;
            int v = pressGestureScopeImpl$reset$10.label;
            if((v & 0x80000000) == 0) {
                pressGestureScopeImpl$reset$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        PressGestureScopeImpl.this = pressGestureScopeImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PressGestureScopeImpl.this.reset(this);
                    }
                };
            }
            else {
                pressGestureScopeImpl$reset$10.label = v ^ 0x80000000;
            }
        }
        else {
            pressGestureScopeImpl$reset$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    PressGestureScopeImpl.this = pressGestureScopeImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PressGestureScopeImpl.this.reset(this);
                }
            };
        }
        Object object0 = pressGestureScopeImpl$reset$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pressGestureScopeImpl$reset$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pressGestureScopeImpl$reset$10.L$0 = this;
                pressGestureScopeImpl$reset$10.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(this.e, null, pressGestureScopeImpl$reset$10, 1, null) == object1) {
                    return object1;
                }
                pressGestureScopeImpl0 = this;
                break;
            }
            case 1: {
                pressGestureScopeImpl0 = (PressGestureScopeImpl)pressGestureScopeImpl$reset$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        pressGestureScopeImpl0.c = false;
        pressGestureScopeImpl0.d = false;
        return L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public int roundToPx--R2X_6o(long v) {
        return this.b.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public int roundToPx-0680j_4(float f) {
        return this.b.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float toDp-GaN1DYA(long v) {
        return this.b.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float toDp-u2uoSUM(float f) {
        return this.b.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float toDp-u2uoSUM(int v) {
        return this.b.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public long toDpSize-k-rfVVM(long v) {
        return this.b.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float toPx--R2X_6o(long v) {
        return this.b.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public float toPx-0680j_4(float f) {
        return this.b.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public l toRect(o o0) {
        return this.b.toRect(o0);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public long toSize-XkaWNTQ(long v) {
        return this.b.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public long toSp-0xMU5do(float f) {
        return this.b.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public long toSp-kPz2Gy4(float f) {
        return this.b.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.foundation.gestures.H, g0.e
    public long toSp-kPz2Gy4(int v) {
        return this.b.toSp-kPz2Gy4(v);
    }

    @Override  // androidx.compose.foundation.gestures.H
    public Object tryAwaitRelease(d d0) {
        PressGestureScopeImpl pressGestureScopeImpl0;
        androidx.compose.foundation.gestures.PressGestureScopeImpl.tryAwaitRelease.1 pressGestureScopeImpl$tryAwaitRelease$10;
        if(d0 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl.tryAwaitRelease.1) {
            pressGestureScopeImpl$tryAwaitRelease$10 = (androidx.compose.foundation.gestures.PressGestureScopeImpl.tryAwaitRelease.1)d0;
            int v = pressGestureScopeImpl$tryAwaitRelease$10.label;
            if((v & 0x80000000) == 0) {
                pressGestureScopeImpl$tryAwaitRelease$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        PressGestureScopeImpl.this = pressGestureScopeImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PressGestureScopeImpl.this.tryAwaitRelease(this);
                    }
                };
            }
            else {
                pressGestureScopeImpl$tryAwaitRelease$10.label = v ^ 0x80000000;
            }
        }
        else {
            pressGestureScopeImpl$tryAwaitRelease$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    PressGestureScopeImpl.this = pressGestureScopeImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PressGestureScopeImpl.this.tryAwaitRelease(this);
                }
            };
        }
        Object object0 = pressGestureScopeImpl$tryAwaitRelease$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pressGestureScopeImpl$tryAwaitRelease$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!this.c && !this.d) {
                    pressGestureScopeImpl$tryAwaitRelease$10.L$0 = this;
                    pressGestureScopeImpl$tryAwaitRelease$10.label = 1;
                    if(kotlinx.coroutines.sync.a.lock$default(this.e, null, pressGestureScopeImpl$tryAwaitRelease$10, 1, null) == object1) {
                        return object1;
                    }
                    pressGestureScopeImpl0 = this;
                    break;
                }
                return O7.a.boxBoolean(this.c);
            }
            case 1: {
                pressGestureScopeImpl0 = (PressGestureScopeImpl)pressGestureScopeImpl$tryAwaitRelease$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        kotlinx.coroutines.sync.a.unlock$default(pressGestureScopeImpl0.e, null, 1, null);
        return O7.a.boxBoolean(pressGestureScopeImpl0.c);
    }
}

