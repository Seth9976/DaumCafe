package androidx.privacysandbox.ads.adservices.topics;

import B.e;
import androidx.compose.ui.contentcapture.a;

public final class c {
    public final long a;
    public final long b;
    public final int c;

    public c(long v, long v1, int v2) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? this.a == ((c)object0).a && this.b == ((c)object0).b && this.c == ((c)object0).c : false;
    }

    public final long getModelVersion() {
        return this.b;
    }

    public final long getTaxonomyVersion() {
        return this.a;
    }

    public final int getTopicId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c + a.c(Long.hashCode(this.a) * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TaxonomyVersion=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", ModelVersion=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", TopicCode=");
        return a.D("Topic { ", e.l(this.c, " }", stringBuilder0));
    }
}

