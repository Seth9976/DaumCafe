package androidx.work.impl.model;

import androidx.room.p0;

public final class o0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
    }
}

