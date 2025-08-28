package B5;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;

public final class e implements Callable {
    public final FirebaseAnalytics b;

    public e(FirebaseAnalytics firebaseAnalytics0) {
        super();
        this.b = firebaseAnalytics0;
    }

    @Override
    public final Object call() {
        return this.b.a.zzc();
    }
}

