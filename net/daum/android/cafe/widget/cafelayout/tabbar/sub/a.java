package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.H;
import p7.v;
import r7.b;
import r7.c;

public abstract class a extends ConstraintLayout implements c {
    public v b;
    public final boolean c;

    public a(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        if(!this.isInEditMode() && !this.c) {
            this.c = true;
            ((H)(((g)this.generatedComponent()))).injectSubTabBar(((e)this));
        }
    }

    public final v componentManager() {
        if(this.b == null) {
            this.b = new v(this, false);
        }
        return this.b;
    }

    @Override  // r7.c
    public b componentManager() {
        return this.componentManager();
    }

    @Override  // r7.c
    public final Object generatedComponent() {
        return this.componentManager().generatedComponent();
    }
}

