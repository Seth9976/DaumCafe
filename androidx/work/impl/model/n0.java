package androidx.work.impl.model;

import androidx.room.p0;

public final class n0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
    }
}

