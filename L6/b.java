package l6;

import Y5.e;
import com.google.firebase.messaging.reporting.MessagingClientEvent.Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType;
import com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform;

public final class b {
    public final long a;
    public final String b;
    public final String c;
    public final MessagingClientEvent.MessageType d;
    public final MessagingClientEvent.SDKPlatform e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;
    public final String j;
    public final long k;
    public final MessagingClientEvent.Event l;
    public final String m;
    public final long n;
    public final String o;
    public static final b p;

    static {
        b.p = new a().build();
    }

    public b(long v, String s, String s1, MessagingClientEvent.MessageType messagingClientEvent$MessageType0, MessagingClientEvent.SDKPlatform messagingClientEvent$SDKPlatform0, String s2, String s3, int v1, int v2, String s4, long v3, MessagingClientEvent.Event messagingClientEvent$Event0, String s5, long v4, String s6) {
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
        this.d = messagingClientEvent$MessageType0;
        this.e = messagingClientEvent$SDKPlatform0;
        this.f = s2;
        this.g = s3;
        this.h = v1;
        this.i = v2;
        this.j = s4;
        this.k = v3;
        this.l = messagingClientEvent$Event0;
        this.m = s5;
        this.n = v4;
        this.o = s6;
    }

    @e(tag = 13)
    public String getAnalyticsLabel() {
        return this.m;
    }

    @e(tag = 11)
    public long getBulkId() {
        return this.k;
    }

    @e(tag = 14)
    public long getCampaignId() {
        return this.n;
    }

    @e(tag = 7)
    public String getCollapseKey() {
        return this.g;
    }

    @e(tag = 15)
    public String getComposerLabel() {
        return this.o;
    }

    public static b getDefaultInstance() {
        return b.p;
    }

    @e(tag = 12)
    public MessagingClientEvent.Event getEvent() {
        return this.l;
    }

    @e(tag = 3)
    public String getInstanceId() {
        return this.c;
    }

    @e(tag = 2)
    public String getMessageId() {
        return this.b;
    }

    @e(tag = 4)
    public MessagingClientEvent.MessageType getMessageType() {
        return this.d;
    }

    @e(tag = 6)
    public String getPackageName() {
        return this.f;
    }

    @e(tag = 8)
    public int getPriority() {
        return this.h;
    }

    @e(tag = 1)
    public long getProjectNumber() {
        return this.a;
    }

    @e(tag = 5)
    public MessagingClientEvent.SDKPlatform getSdkPlatform() {
        return this.e;
    }

    @e(tag = 10)
    public String getTopic() {
        return this.j;
    }

    @e(tag = 9)
    public int getTtl() {
        return this.i;
    }

    public static a newBuilder() {
        return new a();
    }
}

