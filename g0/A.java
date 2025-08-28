package G0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class a extends ClickableSpan {
    public static final String SPAN_ID = "ACCESSIBILITY_CLICKABLE_SPAN_ID";
    public final int b;
    public final u c;
    public final int d;

    public a(int v, u u0, int v1) {
        super();
        this.b = v;
        this.c = u0;
        this.d = v1;
    }

    @Override  // android.text.style.ClickableSpan
    public void onClick(View view0) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.b);
        this.c.performAction(this.d, bundle0);
    }
}

