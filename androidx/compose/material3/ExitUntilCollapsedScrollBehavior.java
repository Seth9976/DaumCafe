package androidx.compose.material3;

import U7.a;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class ExitUntilCollapsedScrollBehavior implements U2 {
    public final W2 a;
    public final e b;
    public final z c;
    public final a d;
    public androidx.compose.ui.input.nestedscroll.a e;

    public ExitUntilCollapsedScrollBehavior(W2 w20, e e0, z z0, a a0) {
        super();
        this.a = w20;
        this.b = e0;
        this.c = z0;
        this.d = a0;
        this.e = new ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1(this);
    }

    public ExitUntilCollapsedScrollBehavior(W2 w20, e e0, z z0, a a0, int v, s s0) {
        if((v & 8) != 0) {
            a0 = androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1.INSTANCE;
        }
        this(w20, e0, z0, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1.INSTANCE = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1();
            }

            public androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1() {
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
        return this.d;
    }

    @Override  // androidx.compose.material3.U2
    public z getFlingAnimationSpec() {
        return this.c;
    }

    @Override  // androidx.compose.material3.U2
    public androidx.compose.ui.input.nestedscroll.a getNestedScrollConnection() {
        return this.e;
    }

    @Override  // androidx.compose.material3.U2
    public e getSnapAnimationSpec() {
        return this.b;
    }

    @Override  // androidx.compose.material3.U2
    public W2 getState() {
        return this.a;
    }

    @Override  // androidx.compose.material3.U2
    public boolean isPinned() {
        return false;
    }

    public void setNestedScrollConnection(androidx.compose.ui.input.nestedscroll.a a0) {
        this.e = a0;
    }
}

