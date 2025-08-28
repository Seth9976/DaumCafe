package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.compose.ui.text.r;

public final class k extends ClickableSpan {
    public final r b;

    public k(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.text.style.ClickableSpan
    public void onClick(View view0) {
        this.b.getLinkInteractionListener();
    }
}

