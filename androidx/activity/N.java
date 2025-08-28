package androidx.activity;

import android.view.View;
import java.util.concurrent.Executor;

public interface n extends Executor {
    void activityDestroyed();

    void viewCreated(View arg1);
}

