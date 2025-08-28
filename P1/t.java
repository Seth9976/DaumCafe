package P1;

import java.util.Map;

public final class t {
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_DISABLED = 0;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED = 2;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED_WITHOUT_APP_IDENTITY = 1;
    public final int a;
    public final Map b;

    public t(s s0) {
        super();
        this.a = s0.a;
        this.b = s0.b;
    }

    public int getDefaultStatus() {
        return this.a;
    }

    public Map getOverrideRules() {
        return this.b;
    }
}

