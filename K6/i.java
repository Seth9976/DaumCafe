package k6;

import android.os.Bundle;
import androidx.collection.f;

public abstract class i {
    public static final String COLLAPSE_KEY = "collapse_key";
    public static final String DELIVERED_PRIORITY = "google.delivered_priority";
    public static final String FROM = "from";
    public static final String MESSAGE_TYPE = "message_type";
    public static final String MSGID = "google.message_id";
    public static final String MSGID_SERVER = "message_id";
    public static final String ORIGINAL_PRIORITY = "google.original_priority";
    public static final String PRIORITY_REDUCED_V19 = "google.priority_reduced";
    public static final String PRIORITY_V19 = "google.priority";
    public static final String PRODUCT_ID = "google.product_id";
    public static final String RAW_DATA = "rawData";
    public static final String RESERVED_CLIENT_LIB_PREFIX = "google.c.";
    public static final String RESERVED_PREFIX = "google.";
    public static final String SENDER_ID = "google.c.sender.id";
    public static final String SENT_TIME = "google.sent_time";
    public static final String TO = "google.to";
    public static final String TTL = "google.ttl";

    public static f extractDeveloperDefinedPayload(Bundle bundle0) {
        f f0 = new f();
        for(Object object0: bundle0.keySet()) {
            String s = (String)object0;
            Object object1 = bundle0.get(s);
            if(object1 instanceof String && !s.startsWith("google.") && !s.startsWith("gcm.") && !s.equals("from") && !s.equals("message_type") && !s.equals("collapse_key")) {
                f0.put(s, ((String)object1));
            }
        }
        return f0;
    }
}

