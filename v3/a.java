package V3;

import h4.J;

public final class a implements n {
    public a() {
        super();
    }

    @Override  // V3.n
    public J createPlaylistParser() {
        return new m();
    }

    @Override  // V3.n
    public J createPlaylistParser(h h0) {
        return new m(h0);
    }
}

