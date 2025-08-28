package r;

import android.graphics.Typeface;
import android.widget.TextView;

public final class g0 implements Runnable {
    public final TextView b;
    public final Typeface c;
    public final int d;

    public g0(TextView textView0, Typeface typeface0, int v) {
        super();
        this.b = textView0;
        this.c = typeface0;
        this.d = v;
    }

    @Override
    public void run() {
        this.b.setTypeface(this.c, this.d);
    }
}

