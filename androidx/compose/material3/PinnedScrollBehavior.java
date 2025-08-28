package androidx.compose.material3;

import U7.a;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class PinnedScrollBehavior implements U2 {
    public final W2 a;
    public final a b;
    public final boolean c;
    public androidx.compose.ui.input.nestedscroll.a d;

    public PinnedScrollBehavior(W2 w20, a a0) {
        super();
        this.a = w20;
        this.b = a0;
        this.c = true;
        this.d = new E1(this);
    }

    public PinnedScrollBehavior(W2 w20, a a0, int v, s s0) {
        if((v & 2) != 0) {
            a0 = androidx.compose.material3.PinnedScrollBehavior.1.INSTANCE;
        }
        this(w20, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.PinnedScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.PinnedScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.PinnedScrollBehavior.1.INSTANCE = new androidx.compose.material3.PinnedScrollBehavior.1();
            }

            public androidx.compose.material3.PinnedScrollBehavior.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final a getCanScroll() {
        return this.b;
    }

    @Override  // androidx.compose.material3.U2
    public z getFlingAnimationSpec() {
        return null;
    }

    @Override  // androidx.compose.material3.U2
    public androidx.compose.ui.input.nestedscroll.a getNestedScrollConnection() {
        return this.d;
    }

    @Override  // androidx.compose.material3.U2
    public e getSnapAnimationSpec() {
        return null;
    }

    @Override  // androidx.compose.material3.U2
    public W2 getState() {
        return this.a;
    }

    @Override  // androidx.compose.material3.U2
    public boolean isPinned() {
        return this.c;
    }

    public void setNestedScrollConnection(androidx.compose.ui.input.nestedscroll.a a0) {
        this.d = a0;
    }
}

