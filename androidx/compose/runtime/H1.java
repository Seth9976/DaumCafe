package androidx.compose.runtime;

import U7.p;

public final class h1 {
    public final z a;
    public final p b;

    public h1(z z0) {
        super();
        this.a = z0;
        this.b = z0.getComposable();
    }

    public final void clearContent() {
        z z0 = this.a;
        if(z0.isRoot()) {
            z0.setContent(j.INSTANCE.getLambda-1$runtime_release());
        }
    }

    public final void recompose() {
        z z0 = this.a;
        if(z0.isRoot()) {
            z0.setContent(this.b);
        }
    }

    public final void resetContent() {
        this.a.setComposable(this.b);
    }
}

