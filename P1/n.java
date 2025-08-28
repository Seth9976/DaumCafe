package P1;

import Q1.O;
import Q1.S;
import Q1.V;
import Q1.h;
import Q1.o;
import Q1.p;
import Q1.t;
import android.webkit.WebSettings;
import java.util.Set;

public abstract class n {
    public static final int ATTRIBUTION_BEHAVIOR_APP_SOURCE_AND_APP_TRIGGER = 3;
    public static final int ATTRIBUTION_BEHAVIOR_APP_SOURCE_AND_WEB_TRIGGER = 1;
    public static final int ATTRIBUTION_BEHAVIOR_DISABLED = 0;
    public static final int ATTRIBUTION_BEHAVIOR_WEB_SOURCE_AND_WEB_TRIGGER = 2;
    @Deprecated
    public static final int DARK_STRATEGY_PREFER_WEB_THEME_OVER_USER_AGENT_DARKENING = 2;
    @Deprecated
    public static final int DARK_STRATEGY_USER_AGENT_DARKENING_ONLY = 0;
    @Deprecated
    public static final int DARK_STRATEGY_WEB_THEME_DARKENING_ONLY = 1;
    @Deprecated
    public static final int FORCE_DARK_AUTO = 1;
    @Deprecated
    public static final int FORCE_DARK_OFF = 0;
    @Deprecated
    public static final int FORCE_DARK_ON = 2;

    public static O a(WebSettings webSettings0) {
        return V.getCompatConverter().convertSettings(webSettings0);
    }

    public static int getAttributionRegistrationBehavior(WebSettings webSettings0) {
        if(!S.ATTRIBUTION_REGISTRATION_BEHAVIOR.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getAttributionRegistrationBehavior();
    }

    public static int getDisabledActionModeMenuItems(WebSettings webSettings0) {
        return o.getDisabledActionModeMenuItems(webSettings0);
    }

    public static boolean getEnterpriseAuthenticationAppLinkPolicyEnabled(WebSettings webSettings0) {
        if(!S.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getEnterpriseAuthenticationAppLinkPolicyEnabled();
    }

    @Deprecated
    public static int getForceDark(WebSettings webSettings0) {
        h h0 = S.FORCE_DARK;
        if(h0.isSupportedByFramework()) {
            return t.getForceDark(webSettings0);
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getForceDark();
    }

    @Deprecated
    public static int getForceDarkStrategy(WebSettings webSettings0) {
        if(!S.FORCE_DARK_STRATEGY.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getForceDark();
    }

    public static boolean getOffscreenPreRaster(WebSettings webSettings0) {
        return Q1.n.getOffscreenPreRaster(webSettings0);
    }

    public static Set getRequestedWithHeaderOriginAllowList(WebSettings webSettings0) {
        if(!S.REQUESTED_WITH_HEADER_ALLOW_LIST.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getRequestedWithHeaderOriginAllowList();
    }

    public static boolean getSafeBrowsingEnabled(WebSettings webSettings0) {
        return p.getSafeBrowsingEnabled(webSettings0);
    }

    public static j getUserAgentMetadata(WebSettings webSettings0) {
        if(!S.USER_AGENT_METADATA.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getUserAgentMetadata();
    }

    public static P1.t getWebViewMediaIntegrityApiStatus(WebSettings webSettings0) {
        if(!S.WEBVIEW_MEDIA_INTEGRITY_API_STATUS.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).getWebViewMediaIntegrityApiStatus();
    }

    public static boolean isAlgorithmicDarkeningAllowed(WebSettings webSettings0) {
        if(!S.ALGORITHMIC_DARKENING.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return n.a(webSettings0).isAlgorithmicDarkeningAllowed();
    }

    public static void setAlgorithmicDarkeningAllowed(WebSettings webSettings0, boolean z) {
        if(!S.ALGORITHMIC_DARKENING.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setAlgorithmicDarkeningAllowed(z);
    }

    public static void setAttributionRegistrationBehavior(WebSettings webSettings0, int v) {
        if(!S.ATTRIBUTION_REGISTRATION_BEHAVIOR.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setAttributionRegistrationBehavior(v);
    }

    public static void setDisabledActionModeMenuItems(WebSettings webSettings0, int v) {
        o.setDisabledActionModeMenuItems(webSettings0, v);
    }

    public static void setEnterpriseAuthenticationAppLinkPolicyEnabled(WebSettings webSettings0, boolean z) {
        if(!S.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setEnterpriseAuthenticationAppLinkPolicyEnabled(z);
    }

    @Deprecated
    public static void setForceDark(WebSettings webSettings0, int v) {
        h h0 = S.FORCE_DARK;
        if(h0.isSupportedByFramework()) {
            t.setForceDark(webSettings0, v);
            return;
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setForceDark(v);
    }

    @Deprecated
    public static void setForceDarkStrategy(WebSettings webSettings0, int v) {
        if(!S.FORCE_DARK_STRATEGY.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setForceDarkStrategy(v);
    }

    public static void setOffscreenPreRaster(WebSettings webSettings0, boolean z) {
        Q1.n.setOffscreenPreRaster(webSettings0, z);
    }

    public static void setRequestedWithHeaderOriginAllowList(WebSettings webSettings0, Set set0) {
        if(!S.REQUESTED_WITH_HEADER_ALLOW_LIST.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setRequestedWithHeaderOriginAllowList(set0);
    }

    public static void setSafeBrowsingEnabled(WebSettings webSettings0, boolean z) {
        p.setSafeBrowsingEnabled(webSettings0, z);
    }

    public static void setUserAgentMetadata(WebSettings webSettings0, j j0) {
        if(!S.USER_AGENT_METADATA.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setUserAgentMetadata(j0);
    }

    public static void setWebViewMediaIntegrityApiStatus(WebSettings webSettings0, P1.t t0) {
        if(!S.WEBVIEW_MEDIA_INTEGRITY_API_STATUS.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        n.a(webSettings0).setWebViewMediaIntegrityApiStatus(t0);
    }
}

