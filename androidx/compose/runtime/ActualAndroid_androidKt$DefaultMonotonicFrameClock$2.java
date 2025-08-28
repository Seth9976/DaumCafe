package androidx.compose.runtime;

import U7.a;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/runtime/u0;", "invoke", "()Landroidx/compose/runtime/u0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ActualAndroid_androidKt.DefaultMonotonicFrameClock.2 extends Lambda implements a {
    public static final ActualAndroid_androidKt.DefaultMonotonicFrameClock.2 INSTANCE;

    static {
        ActualAndroid_androidKt.DefaultMonotonicFrameClock.2.INSTANCE = new ActualAndroid_androidKt.DefaultMonotonicFrameClock.2();
    }

    public ActualAndroid_androidKt.DefaultMonotonicFrameClock.2() {
        super(0);
    }

    public final u0 invoke() {
        return Looper.getMainLooper() != null ? DefaultChoreographerFrameClock.INSTANCE : SdkStubsFallbackFrameClock.INSTANCE;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

