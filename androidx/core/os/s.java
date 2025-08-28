package androidx.core.os;

import T1.a;
import android.os.OutcomeReceiver;
import kotlin.coroutines.d;

public abstract class s {
    public static final OutcomeReceiver asOutcomeReceiver(d d0) {
        return a.h(new ContinuationOutcomeReceiver(d0));
    }
}

