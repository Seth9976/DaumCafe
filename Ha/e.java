package ha;

import wd.d;

public final class e implements d {
    public final h b;

    public e(h h0) {
        super();
        this.b = h0;
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((String)object0));
    }

    public void onUpdateData(String s) {
        this.b.b(s);
    }
}

