package Q9;

import android.view.View;
import android.widget.ImageView;
import com.google.android.material.internal.V;
import java.io.InputStream;
import kotlin.jvm.internal.A;
import w2.j;

public final class i implements Runnable {
    public final int b;
    public final boolean c;
    public final Object d;

    public i(InputStream inputStream0, boolean z) {
        this.b = 1;
        super();
        this.c = z;
        this.d = inputStream0;
    }

    public i(Object object0, boolean z, int v) {
        this.b = v;
        this.d = object0;
        this.c = z;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                ImageView imageView0 = ((k)this.d).b.ivAttachMoviePlay;
                A.checkNotNullExpressionValue(imageView0, "ivAttachMoviePlay");
                k.a(imageView0, this.c);
                return;
            }
            case 1: {
                if(this.c) {
                    j.closeQuietly(((InputStream)this.d));
                }
                return;
            }
            default: {
                V.showKeyboard(((View)this.d), this.c);
            }
        }
    }
}

