package androidx.core.widget;

public final class i implements Runnable {
    public final int b;
    public final ContentLoadingProgressBar c;

    public i(ContentLoadingProgressBar contentLoadingProgressBar0, int v) {
        this.b = v;
        this.c = contentLoadingProgressBar0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                this.c.c = false;
                this.c.b = -1L;
                this.c.setVisibility(8);
                return;
            }
            case 1: {
                ContentLoadingProgressBar contentLoadingProgressBar1 = this.c;
                contentLoadingProgressBar1.d = false;
                if(!contentLoadingProgressBar1.e) {
                    contentLoadingProgressBar1.b = System.currentTimeMillis();
                    contentLoadingProgressBar1.setVisibility(0);
                }
                return;
            }
            case 2: {
                ContentLoadingProgressBar contentLoadingProgressBar2 = this.c;
                contentLoadingProgressBar2.b = -1L;
                contentLoadingProgressBar2.e = false;
                contentLoadingProgressBar2.removeCallbacks(contentLoadingProgressBar2.f);
                contentLoadingProgressBar2.c = false;
                if(!contentLoadingProgressBar2.d) {
                    contentLoadingProgressBar2.postDelayed(contentLoadingProgressBar2.g, 500L);
                    contentLoadingProgressBar2.d = true;
                }
                return;
            }
            default: {
                ContentLoadingProgressBar contentLoadingProgressBar0 = this.c;
                contentLoadingProgressBar0.e = true;
                contentLoadingProgressBar0.removeCallbacks(contentLoadingProgressBar0.g);
                contentLoadingProgressBar0.d = false;
                long v = System.currentTimeMillis() - contentLoadingProgressBar0.b;
                if(v >= 500L || contentLoadingProgressBar0.b == -1L) {
                    contentLoadingProgressBar0.setVisibility(8);
                }
                else if(!contentLoadingProgressBar0.c) {
                    contentLoadingProgressBar0.postDelayed(contentLoadingProgressBar0.f, 500L - v);
                    contentLoadingProgressBar0.c = true;
                }
            }
        }
    }
}

