package p6;

import java.util.Set;

public final class e extends h {
    public final Set a;

    public e(Set set0) {
        super();
        if(set0 == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.a = set0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof h) {
            Set set0 = ((h)object0).getRolloutAssignments();
            return this.a.equals(set0);
        }
        return false;
    }

    @Override  // p6.h
    public Set getRolloutAssignments() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.a + "}";
    }
}

