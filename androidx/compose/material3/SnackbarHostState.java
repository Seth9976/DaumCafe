package androidx.compose.material3;

import O7.f;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class SnackbarHostState {
    public static final int $stable;
    public final b a;
    public final D0 b;

    public SnackbarHostState() {
        super();
        this.a = MutexKt.Mutex$default(false, 1, null);
        this.b = S1.mutableStateOf$default(null, null, 2, null);
    }

    public static final void access$setCurrentSnackbarData(SnackbarHostState snackbarHostState0, p2 p20) {
        snackbarHostState0.b.setValue(p20);
    }

    public final p2 getCurrentSnackbarData() {
        return (p2)this.b.getValue();
    }

    public final Object showSnackbar(u2 u20, d d0) {
        b b2;
        Throwable throwable1;
        SnackbarHostState snackbarHostState1;
        Object object2;
        SnackbarHostState snackbarHostState0;
        b b0;
        androidx.compose.material3.SnackbarHostState.showSnackbar.2 snackbarHostState$showSnackbar$20;
        if(d0 instanceof androidx.compose.material3.SnackbarHostState.showSnackbar.2) {
            snackbarHostState$showSnackbar$20 = (androidx.compose.material3.SnackbarHostState.showSnackbar.2)d0;
            int v = snackbarHostState$showSnackbar$20.label;
            if((v & 0x80000000) == 0) {
                snackbarHostState$showSnackbar$20 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        SnackbarHostState.this = snackbarHostState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SnackbarHostState.this.showSnackbar(null, this);
                    }
                };
            }
            else {
                snackbarHostState$showSnackbar$20.label = v ^ 0x80000000;
            }
        }
        else {
            snackbarHostState$showSnackbar$20 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    SnackbarHostState.this = snackbarHostState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SnackbarHostState.this.showSnackbar(null, this);
                }
            };
        }
        Object object0 = snackbarHostState$showSnackbar$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(snackbarHostState$showSnackbar$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                snackbarHostState$showSnackbar$20.L$0 = this;
                snackbarHostState$showSnackbar$20.L$1 = u20;
                b0 = this.a;
                snackbarHostState$showSnackbar$20.L$2 = b0;
                snackbarHostState$showSnackbar$20.label = 1;
                if(b0.lock(null, snackbarHostState$showSnackbar$20) == object1) {
                    return object1;
                }
                snackbarHostState0 = this;
                goto label_29;
            }
            case 1: {
                b b1 = (b)snackbarHostState$showSnackbar$20.L$2;
                u2 u21 = (u2)snackbarHostState$showSnackbar$20.L$1;
                snackbarHostState0 = (SnackbarHostState)snackbarHostState$showSnackbar$20.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                u20 = u21;
                try {
                label_29:
                    snackbarHostState$showSnackbar$20.L$0 = snackbarHostState0;
                    snackbarHostState$showSnackbar$20.L$1 = u20;
                    snackbarHostState$showSnackbar$20.L$2 = b0;
                    snackbarHostState$showSnackbar$20.L$3 = snackbarHostState$showSnackbar$20;
                    snackbarHostState$showSnackbar$20.label = 2;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(snackbarHostState$showSnackbar$20), 1);
                    s0.initCancellability();
                    SnackbarHostState.access$setCurrentSnackbarData(snackbarHostState0, new s2(u20, s0));
                    object2 = s0.getResult();
                    if(object2 == a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(snackbarHostState$showSnackbar$20);
                    }
                }
                catch(Throwable throwable0) {
                    snackbarHostState1 = snackbarHostState0;
                    throwable1 = throwable0;
                    b2 = b0;
                    goto label_59;
                }
                if(object2 == object1) {
                    return object1;
                }
                snackbarHostState1 = snackbarHostState0;
                object0 = object2;
                b2 = b0;
                goto label_61;
            }
            case 2: {
                androidx.compose.material3.SnackbarHostState.showSnackbar.2 snackbarHostState$showSnackbar$21 = (androidx.compose.material3.SnackbarHostState.showSnackbar.2)snackbarHostState$showSnackbar$20.L$3;
                b2 = (b)snackbarHostState$showSnackbar$20.L$2;
                u2 u22 = (u2)snackbarHostState$showSnackbar$20.L$1;
                snackbarHostState1 = (SnackbarHostState)snackbarHostState$showSnackbar$20.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_61;
                }
                catch(Throwable throwable1) {
                }
                try {
                label_59:
                    snackbarHostState1.b.setValue(null);
                    throw throwable1;
                label_61:
                    snackbarHostState1.b.setValue(null);
                    goto label_66;
                }
                catch(Throwable throwable2) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        throw throwable2;
    label_66:
        b2.unlock(null);
        return object0;
    }

    public final Object showSnackbar(String s, String s1, boolean z, SnackbarDuration snackbarDuration0, d d0) {
        return this.showSnackbar(new t2(s, s1, z, snackbarDuration0), d0);
    }

    public static Object showSnackbar$default(SnackbarHostState snackbarHostState0, String s, String s1, boolean z, SnackbarDuration snackbarDuration0, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            return s1 == null ? snackbarHostState0.showSnackbar(s, null, z, SnackbarDuration.Short, d0) : snackbarHostState0.showSnackbar(s, s1, z, SnackbarDuration.Indefinite, d0);
        }
        return snackbarHostState0.showSnackbar(s, s1, z, snackbarDuration0, d0);
    }
}

