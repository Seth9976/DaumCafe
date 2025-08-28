package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.Log;
import androidx.collection.f;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Map;
import r4.c;
import r4.h;
import v4.b;

public final class CloudMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN;
    public final Intent b;
    public f c;

    static {
        CloudMessage.CREATOR = new h();
    }

    public CloudMessage(Intent intent0) {
        super();
        this.b = intent0;
    }

    public String getCollapseKey() {
        return this.b.getStringExtra("collapse_key");
    }

    public Map getData() {
        __monitor_enter(this);
        try {
            if(this.c == null) {
                Bundle bundle0 = this.b.getExtras();
                f f0 = new f();
                if(bundle0 != null) {
                    for(Object object0: bundle0.keySet()) {
                        String s = (String)object0;
                        Object object1 = bundle0.get(s);
                        if(object1 instanceof String && !s.startsWith("google.") && !s.equals("from") && !s.equals("message_type") && !s.equals("collapse_key")) {
                            f0.put(s, ((String)object1));
                        }
                    }
                }
                this.c = f0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.c;
    }

    public String getFrom() {
        return this.b.getStringExtra("from");
    }

    public Intent getIntent() {
        return this.b;
    }

    public String getMessageId() {
        String s = this.b.getStringExtra("google.message_id");
        return s == null ? this.b.getStringExtra("message_id") : s;
    }

    public String getMessageType() {
        return this.b.getStringExtra("message_type");
    }

    public int getOriginalPriority() {
        Intent intent0 = this.b;
        String s = intent0.getStringExtra("google.original_priority");
        if(s == null) {
            s = intent0.getStringExtra("google.priority");
        }
        if(c.zza(s, "high")) {
            return 1;
        }
        return c.zza(s, "normal") ? 2 : 0;
    }

    public int getPriority() {
        Intent intent0 = this.b;
        String s = intent0.getStringExtra("google.delivered_priority");
        if(s == null) {
            if(c.zza(intent0.getStringExtra("google.priority_reduced"), "1")) {
                return 2;
            }
            s = intent0.getStringExtra("google.priority");
        }
        if(c.zza(s, "high")) {
            return 1;
        }
        return c.zza(s, "normal") ? 2 : 0;
    }

    public byte[] getRawData() {
        return this.b.getByteArrayExtra("rawData");
    }

    public String getSenderId() {
        return this.b.getStringExtra("google.c.sender.id");
    }

    public long getSentTime() {
        Bundle bundle0 = this.b.getExtras();
        Object object0 = bundle0 == null ? null : bundle0.get("google.sent_time");
        if(object0 instanceof Long) {
            return (long)(((Long)object0));
        }
        if(object0 instanceof String) {
            try {
                return Long.parseLong(((String)object0));
            }
            catch(NumberFormatException unused_ex) {
                Log.w("CloudMessage", "Invalid sent time: " + object0);
            }
        }
        return 0L;
    }

    public String getTo() {
        return this.b.getStringExtra("google.to");
    }

    public int getTtl() {
        Bundle bundle0 = this.b.getExtras();
        Object object0 = bundle0 == null ? null : bundle0.get("google.ttl");
        if(object0 instanceof Integer) {
            return (int)(((Integer)object0));
        }
        if(object0 instanceof String) {
            try {
                return Integer.parseInt(((String)object0));
            }
            catch(NumberFormatException unused_ex) {
                Log.w("CloudMessage", "Invalid TTL: " + object0);
            }
        }
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeParcelable(parcel0, 1, this.b, v, false);
        b.finishObjectHeader(parcel0, v1);
    }
}

