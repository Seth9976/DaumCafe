package androidx.fragment.app;

import Y0.a;
import Y0.b;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.z;

public final class f extends k {
    public final boolean b;
    public boolean c;
    public P d;

    public f(j1 j10, boolean z) {
        A.checkNotNullParameter(j10, "operation");
        super(j10);
        this.b = z;
    }

    public final P getAnimation(Context context0) {
        P p1;
        P p0;
        int v2;
        int v1;
        A.checkNotNullParameter(context0, "context");
        if(this.c) {
            return this.d;
        }
        J j0 = this.getOperation().getFragment();
        boolean z = this.getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE;
        int v = j0.getNextTransition();
        if(!this.b) {
            v1 = z ? j0.getEnterAnim() : j0.getExitAnim();
        }
        else if(z) {
            v1 = j0.getPopEnterAnim();
        }
        else {
            v1 = j0.getPopExitAnim();
        }
        j0.setAnimations(0, 0, 0, 0);
        if(j0.mContainer != null && j0.mContainer.getTag(b.visible_removing_fragment_view_tag) != null) {
            j0.mContainer.setTag(b.visible_removing_fragment_view_tag, null);
        }
        if(j0.mContainer == null || j0.mContainer.getLayoutTransition() == null) {
            if(v1 == 0) {
                switch(v) {
                    case 0: {
                        break;
                    }
                    case 0x1001: {
                        v2 = z ? a.fragment_open_enter : a.fragment_open_exit;
                        v1 = v2;
                        break;
                    }
                    case 0x1003: {
                        v2 = z ? a.fragment_fade_enter : a.fragment_fade_exit;
                        v1 = v2;
                        break;
                    }
                    case 4100: {
                        v2 = z ? z.y(context0, 0x10100B8) : z.y(context0, 0x10100B9);
                        v1 = v2;
                        break;
                    }
                    case 0x2002: {
                        v2 = z ? a.fragment_close_enter : a.fragment_close_exit;
                        v1 = v2;
                        break;
                    }
                    case 0x2005: {
                        v2 = z ? z.y(context0, 0x10100BA) : z.y(context0, 0x10100BB);
                        v1 = v2;
                        break;
                    }
                    default: {
                        v1 = -1;
                    }
                }
            }
            if(v1 != 0) {
                boolean z1 = "anim".equals(context0.getResources().getResourceTypeName(v1));
                if(z1) {
                    try {
                        Animation animation0 = AnimationUtils.loadAnimation(context0, v1);
                        if(animation0 == null) {
                            p1 = null;
                        }
                        else {
                            p0 = new P(animation0);
                            p1 = p0;
                        }
                        this.d = p1;
                        this.c = true;
                        return p1;
                    }
                    catch(Resources.NotFoundException resources$NotFoundException0) {
                    }
                    catch(RuntimeException unused_ex) {
                        goto label_54;
                    }
                    throw resources$NotFoundException0;
                }
                else {
                    try {
                    label_54:
                        Animator animator0 = AnimatorInflater.loadAnimator(context0, v1);
                        if(animator0 == null) {
                            p1 = null;
                        }
                        else {
                            p0 = new P(animator0);
                            p1 = p0;
                        }
                        this.d = p1;
                        this.c = true;
                        return p1;
                    }
                    catch(RuntimeException runtimeException0) {
                        if(z1) {
                            throw runtimeException0;
                        }
                        Animation animation1 = AnimationUtils.loadAnimation(context0, v1);
                        p1 = animation1 == null ? null : new P(animation1);
                    }
                    this.d = p1;
                    this.c = true;
                    return p1;
                }
            }
        }
        else {
            p1 = null;
        }
        this.d = p1;
        this.c = true;
        return p1;
    }
}

