package C5;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

public interface d {
    void clearConditionalUserProperty(String arg1, String arg2, Bundle arg3);

    List getConditionalUserProperties(String arg1, String arg2);

    int getMaxUserProperties(String arg1);

    Map getUserProperties(boolean arg1);

    void logEvent(String arg1, String arg2, Bundle arg3);

    a registerAnalyticsConnectorListener(String arg1, b arg2);

    void setConditionalUserProperty(c arg1);

    void setUserProperty(String arg1, String arg2, Object arg3);
}

