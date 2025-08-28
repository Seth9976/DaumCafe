package net.daum.android.cafe.v5.presentation.screen.otable;

public final class s implements Runnable {
    public final OtableActivity b;

    public s(OtableActivity otableActivity0) {
        super();
        this.b = otableActivity0;
    }

    @Override
    public final void run() {
        OtableActivity.observeViewModel.5.invokeSuspend$lambda$0(this.b);
    }
}

