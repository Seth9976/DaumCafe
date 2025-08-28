package B5;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;

public final class b implements Callable {
    public final FirebaseAnalytics b;

    public b(FirebaseAnalytics firebaseAnalytics0) {
        super();
        this.b = firebaseAnalytics0;
    }

    @Override
    public final Object call() {
        return this.b.a.zze();
    }
}

