package androidx.navigation;

public final class e {
    public int a;
    public int b;
    public int c;
    public int d;

    public e() {
        super();
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.d = -1;
    }

    public final int getEnter() {
        return this.a;
    }

    public final int getExit() {
        return this.b;
    }

    public final int getPopEnter() {
        return this.c;
    }

    public final int getPopExit() {
        return this.d;
    }

    public final void setEnter(int v) {
        this.a = v;
    }

    public final void setExit(int v) {
        this.b = v;
    }

    public final void setPopEnter(int v) {
        this.c = v;
    }

    public final void setPopExit(int v) {
        this.d = v;
    }
}

