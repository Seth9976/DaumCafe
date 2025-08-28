package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.Log;
import androidx.collection.f;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Map;
import k6.A;
import k6.B;
import k6.i;
import k6.y;
import v4.b;

public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN;
    public final Bundle b;
    public f c;
    public A d;

    static {
        RemoteMessage.CREATOR = new B();
    }

    public RemoteMessage(Bundle bundle0) {
        super();
        this.b = bundle0;
    }

    public String getCollapseKey() {
        return this.b.getString("collapse_key");
    }

    public Map getData() {
        if(this.c == null) {
            this.c = i.extractDeveloperDefinedPayload(this.b);
        }
        return this.c;
    }

    public String getFrom() {
        return this.b.getString("from");
    }

    public String getMessageId() {
        String s = this.b.getString("google.message_id");
        return s == null ? this.b.getString("message_id") : s;
    }

    public String getMessageType() {
        return this.b.getString("message_type");
    }

    public A getNotification() {
        if(this.d == null) {
            Bundle bundle0 = this.b;
            if(y.isNotification(bundle0)) {
                this.d = new A(new y(bundle0));
            }
        }
        return this.d;
    }

    public int getOriginalPriority() {
        Bundle bundle0 = this.b;
        String s = bundle0.getString("google.original_priority");
        if(s == null) {
            s = bundle0.getString("google.priority");
        }
        if("high".equals(s)) {
            return 1;
        }
        return "normal".equals(s) ? 2 : 0;
    }

    public int getPriority() {
        Bundle bundle0 = this.b;
        String s = bundle0.getString("google.delivered_priority");
        if(s == null) {
            if("1".equals(bundle0.getString("google.priority_reduced"))) {
                return 2;
            }
            s = bundle0.getString("google.priority");
        }
        if("high".equals(s)) {
            return 1;
        }
        return "normal".equals(s) ? 2 : 0;
    }

    public byte[] getRawData() {
        return this.b.getByteArray("rawData");
    }

    public String getSenderId() {
        return this.b.getString("google.c.sender.id");
    }

    public long getSentTime() {
        Object object0 = this.b.get("google.sent_time");
        if(object0 instanceof Long) {
            return (long)(((Long)object0));
        }
        if(object0 instanceof String) {
            try {
                return Long.parseLong(((String)object0));
            }
            catch(NumberFormatException unused_ex) {
                Log.w("FirebaseMessaging", "Invalid sent time: " + object0);
            }
        }
        return 0L;
    }

    public String getTo() {
        return this.b.getString("google.to");
    }

    public int getTtl() {
        Object object0 = this.b.get("google.ttl");
        if(object0 instanceof Integer) {
            return (int)(((Integer)object0));
        }
        if(object0 instanceof String) {
            try {
                return Integer.parseInt(((String)object0));
            }
            catch(NumberFormatException unused_ex) {
                Log.w("FirebaseMessaging", "Invalid TTL: " + object0);
            }
        }
        return 0;
    }

    public Intent toIntent() {
        Intent intent0 = new Intent();
        intent0.putExtras(this.b);
        return intent0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeBundle(parcel0, 2, this.b, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

