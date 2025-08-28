package androidx.work.impl.model;

import androidx.room.n;

public final class z extends n {
    public void bind(C1.n n0, x x0) {
        if(x0.getName() == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, x0.getName());
        }
        if(x0.getWorkSpecId() == null) {
            n0.bindNull(2);
            return;
        }
        n0.bindString(2, x0.getWorkSpecId());
    }

    @Override  // androidx.room.n
    public void bind(C1.n n0, Object object0) {
        this.bind(n0, ((x)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
    }
}

