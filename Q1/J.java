package Q1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import ne.b;

public abstract class j implements v {
    public final String a;
    public final String b;
    public static final HashSet c;

    static {
        j.c = new HashSet();
    }

    public j(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
        j.c.add(this);
    }

    @Override  // Q1.v
    public String getPublicFeatureName() {
        return this.a;
    }

    public static Set getWebViewApkFeaturesForTesting() {
        return a.a;
    }

    // 去混淆评级： 低(20)
    @Override  // Q1.v
    public boolean isSupported() {
        return this.isSupportedByFramework() || this.isSupportedByWebView();
    }

    public abstract boolean isSupportedByFramework();

    public boolean isSupportedByWebView() {
        return b.containsFeature(a.a, this.b);
    }

    public static Set values() {
        return Collections.unmodifiableSet(j.c);
    }
}

