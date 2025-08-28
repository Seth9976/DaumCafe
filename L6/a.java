package l6;

import com.google.firebase.messaging.reporting.MessagingClientEvent.Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent.MessageType;
import com.google.firebase.messaging.reporting.MessagingClientEvent.SDKPlatform;

public final class a {
    public long a;
    public String b;
    public String c;
    public MessagingClientEvent.MessageType d;
    public MessagingClientEvent.SDKPlatform e;
    public String f;
    public String g;
    public int h;
    public int i;
    public String j;
    public long k;
    public MessagingClientEvent.Event l;
    public String m;
    public long n;
    public String o;

    public a() {
        super();
        this.a = 0L;
        this.b = "";
        this.c = "";
        this.d = MessagingClientEvent.MessageType.UNKNOWN;
        this.e = MessagingClientEvent.SDKPlatform.UNKNOWN_OS;
        this.f = "";
        this.g = "";
        this.h = 0;
        this.i = 0;
        this.j = "";
        this.k = 0L;
        this.l = MessagingClientEvent.Event.UNKNOWN_EVENT;
        this.m = "";
        this.n = 0L;
        this.o = "";
    }

    public b build() {
        return new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    public a setAnalyticsLabel(String s) {
        this.m = s;
        return this;
    }

    public a setBulkId(long v) {
        this.k = v;
        return this;
    }

    public a setCampaignId(long v) {
        this.n = v;
        return this;
    }

    public a setCollapseKey(String s) {
        this.g = s;
        return this;
    }

    public a setComposerLabel(String s) {
        this.o = s;
        return this;
    }

    public a setEvent(MessagingClientEvent.Event messagingClientEvent$Event0) {
        this.l = messagingClientEvent$Event0;
        return this;
    }

    public a setInstanceId(String s) {
        this.c = s;
        return this;
    }

    public a setMessageId(String s) {
        this.b = s;
        return this;
    }

    public a setMessageType(MessagingClientEvent.MessageType messagingClientEvent$MessageType0) {
        this.d = messagingClientEvent$MessageType0;
        return this;
    }

    public a setPackageName(String s) {
        this.f = s;
        return this;
    }

    public a setPriority(int v) {
        this.h = v;
        return this;
    }

    public a setProjectNumber(long v) {
        this.a = v;
        return this;
    }

    public a setSdkPlatform(MessagingClientEvent.SDKPlatform messagingClientEvent$SDKPlatform0) {
        this.e = messagingClientEvent$SDKPlatform0;
        return this;
    }

    public a setTopic(String s) {
        this.j = s;
        return this;
    }

    public a setTtl(int v) {
        this.i = v;
        return this;
    }
}

