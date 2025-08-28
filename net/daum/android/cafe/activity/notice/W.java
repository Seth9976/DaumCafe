package net.daum.android.cafe.activity.notice;

public final class w implements Runnable {
    public final int b;
    public final MyNoticeFragment c;
    public final MyNoticeTab d;

    public w(MyNoticeFragment myNoticeFragment0, MyNoticeTab myNoticeTab0, int v) {
        this.b = v;
        this.c = myNoticeFragment0;
        this.d = myNoticeTab0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            MyNoticeFragment.observeViewModel.1.invokeSuspend$lambda$1(this.c, this.d);
            return;
        }
        MyNoticeFragment.observeViewModel.1.invokeSuspend$lambda$0(this.c, this.d);
    }
}

