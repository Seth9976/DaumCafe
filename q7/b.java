package Q7;

import java.util.List;
import kotlin.collections.G;
import kotlin.jvm.internal.A;

public class b extends P7.b {
    public b() {
        super();
    }

    @Override  // P7.b
    public void addSuppressed(Throwable throwable0, Throwable throwable1) {
        A.checkNotNullParameter(throwable0, "cause");
        A.checkNotNullParameter(throwable1, "exception");
        if(a.sdkVersion != null && ((int)a.sdkVersion) < 19) {
            super.addSuppressed(throwable0, throwable1);
            return;
        }
        throwable0.addSuppressed(throwable1);
    }

    @Override  // P7.b
    public List getSuppressed(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "exception");
        if(a.sdkVersion != null && ((int)a.sdkVersion) < 19) {
            return super.getSuppressed(throwable0);
        }
        Throwable[] arr_throwable = throwable0.getSuppressed();
        A.checkNotNullExpressionValue(arr_throwable, "getSuppressed(...)");
        return G.asList(arr_throwable);
    }
}

