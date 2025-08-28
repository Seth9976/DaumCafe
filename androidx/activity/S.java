package androidx.activity;

public final class s implements Runnable {
    public final ComponentActivity b;
    public final OnBackPressedDispatcher c;

    public s(ComponentActivity componentActivity0, OnBackPressedDispatcher onBackPressedDispatcher0) {
        super();
        this.b = componentActivity0;
        this.c = onBackPressedDispatcher0;
    }

    @Override
    public final void run() {
        androidx.activity.ComponentActivity.onBackPressedDispatcher.2.invoke$lambda$2$lambda$1(this.b, this.c);
    }
}

