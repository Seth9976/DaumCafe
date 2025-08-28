package v;

import android.widget.TextView;
import androidx.lifecycle.Y;

public final class b0 implements Y {
    public final e0 b;

    public b0(e0 e00) {
        super();
        this.b = e00;
    }

    public void onChanged(CharSequence charSequence0) {
        e0 e00 = this.b;
        v.Y y0 = e00.c;
        e00.b.removeCallbacks(y0);
        TextView textView0 = e00.h;
        if(textView0 != null) {
            textView0.setText(charSequence0);
        }
        e00.b.postDelayed(y0, 2000L);
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((CharSequence)object0));
    }
}

