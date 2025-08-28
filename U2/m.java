package U2;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public final class m implements r {
    public final int a;

    public m(int v) {
        super();
        this.a = v;
    }

    @Override  // U2.r
    public Animation build(Context context0) {
        return AnimationUtils.loadAnimation(context0, this.a);
    }
}

