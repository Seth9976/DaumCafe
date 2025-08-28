package V3;

import P3.b;
import h4.J;
import java.util.List;

public final class e implements n {
    public final n a;
    public final List b;

    public e(n n0, List list0) {
        super();
        this.a = n0;
        this.b = list0;
    }

    @Override  // V3.n
    public J createPlaylistParser() {
        return new b(this.a.createPlaylistParser(), this.b);
    }

    @Override  // V3.n
    public J createPlaylistParser(h h0) {
        return new b(this.a.createPlaylistParser(h0), this.b);
    }
}

