package r;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewDebug.ExportedProperty;
import android.view.ViewGroup.LayoutParams;

public final class w extends O0 {
    public boolean a;
    @ViewDebug.ExportedProperty
    public int cellsUsed;
    @ViewDebug.ExportedProperty
    public boolean expandable;
    @ViewDebug.ExportedProperty
    public int extraPixels;
    @ViewDebug.ExportedProperty
    public boolean isOverflowButton;
    @ViewDebug.ExportedProperty
    public boolean preventEdgeOffset;

    public w(int v, int v1) {
        super(v, v1);
        this.isOverflowButton = false;
    }

    public w(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public w(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
    }

    public w(w w0) {
        super(w0);
        this.isOverflowButton = w0.isOverflowButton;
    }
}

