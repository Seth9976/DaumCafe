package I1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import androidx.collection.f;
import java.util.ArrayList;

public final class g extends Drawable.ConstantState {
    public w a;
    public AnimatorSet b;
    public ArrayList c;
    public f d;

    public g(Context context0, g g0, Drawable.Callback drawable$Callback0, Resources resources0) {
        super();
        if(g0 != null) {
            w w0 = g0.a;
            if(w0 != null) {
                Drawable.ConstantState drawable$ConstantState0 = w0.getConstantState();
                this.a = resources0 == null ? ((w)drawable$ConstantState0.newDrawable()) : ((w)drawable$ConstantState0.newDrawable(resources0));
                w w1 = (w)this.a.mutate();
                this.a = w1;
                w1.setCallback(drawable$Callback0);
                this.a.setBounds(g0.a.getBounds());
                this.a.g = false;
            }
            ArrayList arrayList0 = g0.c;
            if(arrayList0 != null) {
                int v1 = arrayList0.size();
                this.c = new ArrayList(v1);
                this.d = new f(v1);
                for(int v = 0; v < v1; ++v) {
                    Animator animator0 = (Animator)g0.c.get(v);
                    Animator animator1 = animator0.clone();
                    String s = (String)g0.d.get(animator0);
                    animator1.setTarget(this.a.c.b.o.get(s));
                    this.c.add(animator1);
                    this.d.put(animator1, s);
                }
                this.setupAnimatorSet();
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public void setupAnimatorSet() {
        if(this.b == null) {
            this.b = new AnimatorSet();
        }
        this.b.playTogether(this.c);
    }
}

