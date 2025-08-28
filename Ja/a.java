package ja;

import kotlin.jvm.internal.A;
import v.F;
import v.G;

public final class a extends F {
    public final U7.a a;

    public a(U7.a a0) {
        this.a = a0;
        super();
    }

    @Override  // v.F
    public void onAuthenticationSucceeded(G g0) {
        A.checkNotNullParameter(g0, "result");
        super.onAuthenticationSucceeded(g0);
        this.a.invoke();
    }
}

