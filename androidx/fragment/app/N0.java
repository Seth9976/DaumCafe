package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;

public final class n0 implements c {
    public final A0 b;

    public n0(A0 a00) {
        super();
        this.b = a00;
    }

    public void onActivityResult(ActivityResult activityResult0) {
        A0 a00 = this.b;
        FragmentManager.LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo0 = (FragmentManager.LaunchedFragmentInfo)a00.H.pollFirst();
        if(fragmentManager$LaunchedFragmentInfo0 == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String s = fragmentManager$LaunchedFragmentInfo0.b;
        J j0 = a00.c.c(s);
        if(j0 == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + s);
            return;
        }
        j0.onActivityResult(fragmentManager$LaunchedFragmentInfo0.c, activityResult0.getResultCode(), activityResult0.getData());
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        this.onActivityResult(((ActivityResult)object0));
    }
}

