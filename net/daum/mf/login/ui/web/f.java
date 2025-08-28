package net.daum.mf.login.ui.web;

import android.webkit.WebView;
import androidx.activity.G;

public final class f extends G {
    public final DaumLoginMailCreationActivity a;

    public f(DaumLoginMailCreationActivity daumLoginMailCreationActivity0) {
        this.a = daumLoginMailCreationActivity0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        DaumLoginMailCreationActivity daumLoginMailCreationActivity0 = this.a;
        if(n.isLoadingUiVisible(((m)DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).getUiState().getValue()))) {
            return;
        }
        WebView webView0 = daumLoginMailCreationActivity0.o;
        if(webView0 != null && webView0.canGoBack()) {
            WebView webView1 = daumLoginMailCreationActivity0.o;
            if(webView1 != null) {
                webView1.goBack();
            }
        }
    }
}

