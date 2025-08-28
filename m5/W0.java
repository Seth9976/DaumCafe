package M5;

import java.util.List;

public final class w0 extends x1 {
    public List a;

    @Override  // M5.x1
    public y1 build() {
        String s = this.a == null ? " rolloutAssignments" : "";
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new x0(this.a);
    }

    @Override  // M5.x1
    public x1 setRolloutAssignments(List list0) {
        if(list0 == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.a = list0;
        return this;
    }
}

