package androidx.work.impl.model;

import androidx.room.n;

public final class u0 extends n {
    public void bind(C1.n n0, r0 r00) {
        if(r00.getTag() == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, r00.getTag());
        }
        if(r00.getWorkSpecId() == null) {
            n0.bindNull(2);
            return;
        }
        n0.bindString(2, r00.getWorkSpecId());
    }

    @Override  // androidx.room.n
    public void bind(C1.n n0, Object object0) {
        this.bind(n0, ((r0)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
    }
}

