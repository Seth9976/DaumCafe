package androidx.work.impl.model;

import androidx.room.n;

public final class g extends n {
    public void bind(C1.n n0, e e0) {
        if(e0.getKey() == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, e0.getKey());
        }
        if(e0.getValue() == null) {
            n0.bindNull(2);
            return;
        }
        n0.bindLong(2, ((long)e0.getValue()));
    }

    @Override  // androidx.room.n
    public void bind(C1.n n0, Object object0) {
        this.bind(n0, ((e)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }
}

