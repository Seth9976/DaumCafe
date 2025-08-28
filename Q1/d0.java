package Q1;

import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

public final class d0 implements Callable {
    public final WebViewRendererBoundaryInterface b;

    public d0(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface0) {
        super();
        this.b = webViewRendererBoundaryInterface0;
    }

    @Override
    public Object call() {
        return new e0(this.b);
    }
}

