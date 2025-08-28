package kotlinx.coroutines;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.a;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlinx.coroutines.selects.e;

public final class e1 extends a implements N0 {
    public static final e1 INSTANCE;

    static {
        e1.INSTANCE = new e1(N0.Key);  // 初始化器: Lkotlin/coroutines/a;-><init>(Lkotlin/coroutines/l;)V
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public x attachChild(z z0) {
        return f1.INSTANCE;
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public void cancel() {
        L0.cancel(this);
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public void cancel(CancellationException cancellationException0) {
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public boolean cancel(Throwable throwable0) {
        return false;
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override  // kotlinx.coroutines.N0
    public t getChildren() {
        return SequencesKt__SequencesKt.emptySequence();
    }

    @f
    public static void getChildren$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    public e getOnJoin() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @f
    public static void getOnJoin$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    public N0 getParent() {
        return null;
    }

    @f
    public static void getParent$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public l0 invokeOnCompletion(l l0) {
        return f1.INSTANCE;
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public l0 invokeOnCompletion(boolean z, boolean z1, l l0) {
        return f1.INSTANCE;
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isActive() {
        return true;
    }

    @f
    public static void isActive$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isCancelled() {
        return false;
    }

    @f
    public static void isCancelled$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isCompleted() {
        return false;
    }

    @f
    public static void isCompleted$annotations() {
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public Object join(d d0) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public N0 plus(N0 n00) {
        return n00;
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public boolean start() {
        return false;
    }

    @Override
    public String toString() {
        return "NonCancellable";
    }
}

