package androidx.compose.animation;

import U7.a;
import U7.l;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SharedTransitionScopeKt.SharedTransitionObserver.2 extends Lambda implements a {
    public static final SharedTransitionScopeKt.SharedTransitionObserver.2 INSTANCE;

    static {
        SharedTransitionScopeKt.SharedTransitionObserver.2.INSTANCE = new SharedTransitionScopeKt.SharedTransitionObserver.2();
    }

    public SharedTransitionScopeKt.SharedTransitionObserver.2() {
        super(0);
    }

    public final SnapshotStateObserver invoke() {
        SnapshotStateObserver snapshotStateObserver0 = new SnapshotStateObserver(androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1.INSTANCE);
        snapshotStateObserver0.start();
        return snapshotStateObserver0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "it", "invoke", "(LU7/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1 extends Lambda implements l {
            public static final androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1 INSTANCE;

            static {
                androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1.INSTANCE = new androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1();
            }

            public androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver.2.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                a0.invoke();
            }
        }

    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

