package androidx.work.impl.model;

import androidx.room.p0;

public final class j0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE workspec SET state=? WHERE id=?";
    }
}

