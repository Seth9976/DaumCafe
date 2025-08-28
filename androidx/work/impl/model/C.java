package androidx.work.impl.model;

import androidx.room.n;

public final class c extends n {
    public void bind(C1.n n0, a a0) {
        if(a0.getWorkSpecId() == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, a0.getWorkSpecId());
        }
        if(a0.getPrerequisiteId() == null) {
            n0.bindNull(2);
            return;
        }
        n0.bindString(2, a0.getPrerequisiteId());
    }

    @Override  // androidx.room.n
    public void bind(C1.n n0, Object object0) {
        this.bind(n0, ((a)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
    }
}

