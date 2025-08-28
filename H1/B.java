package H1;

import android.content.Context;
import android.util.AttributeSet;

public final class b extends Q {
    public b() {
        super();
        this.p();
    }

    public b(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.p();
    }

    public final void p() {
        this.setOrdering(1);
        this.addTransition(new p(2)).addTransition(new m()).addTransition(new p(1));
    }
}

