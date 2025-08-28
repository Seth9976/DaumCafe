package k5;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.kakao.sdk.auth.a;
import java.util.Objects;

public class d implements g {
    public OnBackInvokedCallback a;

    public OnBackInvokedCallback a(b b0) {
        Objects.requireNonNull(b0);
        return new c(b0, 0);
    }

    @Override  // k5.g
    public void startListeningForBackCallbacks(b b0, View view0, boolean z) {
        if(this.a != null) {
            return;
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher0 = a.g(view0);
        if(onBackInvokedDispatcher0 == null) {
            return;
        }
        OnBackInvokedCallback onBackInvokedCallback0 = this.a(b0);
        this.a = onBackInvokedCallback0;
        a.m(onBackInvokedDispatcher0, (z ? 1000000 : 0), onBackInvokedCallback0);
    }

    @Override  // k5.g
    public void stopListeningForBackCallbacks(View view0) {
        OnBackInvokedDispatcher onBackInvokedDispatcher0 = a.g(view0);
        if(onBackInvokedDispatcher0 == null) {
            return;
        }
        a.n(onBackInvokedDispatcher0, this.a);
        this.a = null;
    }
}

