package y6;

import android.view.View;

public final class a extends g {
    public final View a;

    public a(View view0) {
        super();
        if(view0 == null) {
            throw new NullPointerException("Null view");
        }
        this.a = view0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof g) {
            View view0 = ((g)object0).view();
            return this.a.equals(view0);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return "ViewAttachAttachedEvent{view=" + this.a + "}";
    }

    @Override  // y6.i
    public View view() {
        return this.a;
    }
}

