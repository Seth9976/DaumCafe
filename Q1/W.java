package Q1;

import java.util.List;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;

public final class w {
    public final WebViewCookieManagerBoundaryInterface a;

    public w(WebViewCookieManagerBoundaryInterface webViewCookieManagerBoundaryInterface0) {
        super();
        this.a = webViewCookieManagerBoundaryInterface0;
    }

    public List getCookieInfo(String s) {
        return this.a.getCookieInfo(s);
    }
}

