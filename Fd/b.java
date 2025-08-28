package Fd;

import android.graphics.Bitmap;
import java.util.function.Consumer;

public final class b implements Consumer {
    public final int b;
    public final d c;

    public b(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        if(this.b != 0) {
            Exception exception0 = (Exception)object0;
            this.c.b.commentWriterAttachImageProgress.setProgressing(false);
            return;
        }
        Bitmap bitmap0 = (Bitmap)object0;
        this.c.b.commentWriterAttachImageProgress.setProgressing(false);
    }
}

