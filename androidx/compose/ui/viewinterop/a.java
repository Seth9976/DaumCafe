package androidx.compose.ui.viewinterop;

public final class a implements Runnable {
    public final int b;
    public final U7.a c;

    public a(U7.a a0, int v) {
        this.b = v;
        this.c = a0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.invoke();
            return;
        }
        AndroidViewHolder.Companion.OnCommitAffectingUpdate.1.invoke$lambda$0(this.c);
    }
}

