package n3;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;
import i3.b;

public interface c {
    b loadClientMetrics();

    void recordLogEventDropped(long arg1, LogEventDropped.Reason arg2, String arg3);

    void resetClientMetrics();
}

