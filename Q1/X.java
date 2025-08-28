package Q1;

import P1.d;
import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

public final class x extends ServiceWorkerClient {
    public final d a;

    public x(d d0) {
        super();
        this.a = d0;
    }

    @Override  // android.webkit.ServiceWorkerClient
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest0) {
        return this.a.shouldInterceptRequest(webResourceRequest0);
    }
}

