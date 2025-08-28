package Q1;

import P1.f;
import android.os.Looper;
import android.webkit.TracingConfig.Builder;
import android.webkit.TracingController;
import android.webkit.WebView;
import java.io.OutputStream;
import java.util.concurrent.Executor;

public abstract class r {
    public static TracingController getTracingControllerInstance() {
        return TracingController.getInstance();
    }

    public static ClassLoader getWebViewClassLoader() {
        return WebView.getWebViewClassLoader();
    }

    public static Looper getWebViewLooper(WebView webView0) {
        return webView0.getWebViewLooper();
    }

    public static boolean isTracing(TracingController tracingController0) {
        return tracingController0.isTracing();
    }

    public static void setDataDirectorySuffix(String s) {
        WebView.setDataDirectorySuffix(s);
    }

    public static void start(TracingController tracingController0, f f0) {
        tracingController0.start(new TracingConfig.Builder().addCategories(new int[]{f0.getPredefinedCategories()}).addCategories(f0.getCustomIncludedCategories()).setTracingMode(f0.getTracingMode()).build());
    }

    public static boolean stop(TracingController tracingController0, OutputStream outputStream0, Executor executor0) {
        return tracingController0.stop(outputStream0, executor0);
    }
}

