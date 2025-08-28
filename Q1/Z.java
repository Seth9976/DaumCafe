package Q1;

import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

public final class z implements Callable {
    public final JsReplyProxyBoundaryInterface b;

    public z(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface0) {
        super();
        this.b = jsReplyProxyBoundaryInterface0;
    }

    @Override
    public Object call() {
        return new A(this.b);
    }
}

