package v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

public final class s extends AnimatorListenerAdapter {
    public final int b;
    public final TextView c;
    public final int d;
    public final TextView e;
    public final u f;

    public s(u u0, int v, TextView textView0, int v1, TextView textView1) {
        this.f = u0;
        this.b = v;
        this.c = textView0;
        this.d = v1;
        this.e = textView1;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        u u0 = this.f;
        u0.n = this.b;
        u0.l = null;
        TextView textView0 = this.c;
        if(textView0 != null) {
            textView0.setVisibility(4);
            if(this.d == 1) {
                AppCompatTextView appCompatTextView0 = u0.r;
                if(appCompatTextView0 != null) {
                    appCompatTextView0.setText(null);
                }
            }
        }
        TextView textView1 = this.e;
        if(textView1 != null) {
            textView1.setTranslationY(0.0f);
            textView1.setAlpha(1.0f);
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        TextView textView0 = this.e;
        if(textView0 != null) {
            textView0.setVisibility(0);
            textView0.setAlpha(0.0f);
        }
    }
}

