package androidx.privacysandbox.ads.adservices.topics;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.A;

public final class b {
    public final List a;

    public b(List list0) {
        A.checkNotNullParameter(list0, "topics");
        super();
        this.a = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return this.a.size() == ((b)object0).a.size() ? A.areEqual(new HashSet(this.a), new HashSet(((b)object0).a)) : false;
    }

    public final List getTopics() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.a});
    }

    @Override
    public String toString() {
        return "Topics=" + this.a;
    }
}

