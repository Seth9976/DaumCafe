package N5;

import M5.F1;
import O.l;
import android.content.Context;
import android.util.JsonReader;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.compose.ui.graphics.colorspace.j;
import androidx.compose.ui.graphics.colorspace.q;
import androidx.compose.ui.text.X;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k0;
import androidx.core.splashscreen.p;
import androidx.core.util.n;
import androidx.core.view.K0;
import androidx.core.view.o0;
import androidx.core.view.o;
import c3.f;
import java.nio.charset.Charset;
import java.util.Objects;
import m0.g;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;

public final class a implements b, X9.a, q, X, k0, androidx.constraintlayout.core.state.b, p, n, o, androidx.core.view.p, f, u.a {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // c3.f, u.a
    public Object apply(Object object0) {
        if(this.b != 1) {
            return ((Long)object0) == null ? 0L : ((long)(((Long)object0)));
        }
        return Q5.a.b.reportToJson(((F1)object0)).getBytes(Charset.forName("UTF-8"));
    }

    @Override  // androidx.core.view.p
    public void calculateFlingVelocityThresholds(Context context0, int[] arr_v, MotionEvent motionEvent0, int v) {
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
        arr_v[0] = K0.getScaledMinimumFlingVelocity(context0, viewConfiguration0, motionEvent0.getDeviceId(), v, motionEvent0.getSource());
        arr_v[1] = K0.getScaledMaximumFlingVelocity(context0, viewConfiguration0, motionEvent0.getDeviceId(), v, motionEvent0.getSource());
    }

    @Override  // X9.a
    public boolean canPerform(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        switch(this.b) {
            case 3: {
                return CommentMenu.i(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 4: {
                return CommentMenu.g(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 5: {
                return CommentMenu.a(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 6: {
                return CommentMenu.c(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 7: {
                return CommentMenu.h(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 8: {
                return CommentMenu.d(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 9: {
                return CommentMenu.e(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            case 10: {
                return CommentMenu.f(commentMenuOpenType0, comment0, article0, board0, member0);
            }
            default: {
                return CommentMenu.b(commentMenuOpenType0, comment0, article0, board0, member0);
            }
        }
    }

    @Override  // androidx.compose.ui.text.input.k0
    public i0 filter(i i0) {
        return new i0(i0, M.Companion.getIdentity());
    }

    @Override  // androidx.core.view.o
    public float getCurrentVelocity(VelocityTracker velocityTracker0, MotionEvent motionEvent0, int v) {
        o0.addMovement(velocityTracker0, motionEvent0);
        o0.computeCurrentVelocity(velocityTracker0, 1000);
        return o0.getAxisVelocity(velocityTracker0, v);
    }

    @Override  // androidx.constraintlayout.core.state.b
    public float getInterpolation(float f) {
        switch(this.b) {
            case 19: {
                return (float)g.getInterpolator("standard").get(((double)f));
            }
            case 20: {
                return (float)g.getInterpolator("accelerate").get(((double)f));
            }
            case 21: {
                return (float)g.getInterpolator("decelerate").get(((double)f));
            }
            case 22: {
                return (float)g.getInterpolator("linear").get(((double)f));
            }
            case 23: {
                return (float)g.getInterpolator("anticipate").get(((double)f));
            }
            case 24: {
                return (float)g.getInterpolator("overshoot").get(((double)f));
            }
            default: {
                return (float)g.getInterpolator("spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)").get(((double)f));
            }
        }
    }

    @Override  // androidx.compose.ui.graphics.colorspace.q
    public double invoke(double f) {
        switch(this.b) {
            case 12: {
                return j.absRcpResponse(f, 0.947867, 0.052133, 0.077399, 0.04045, 2.4);
            }
            case 13: {
                return j.absResponse(f, 0.947867, 0.052133, 0.077399, 0.04045, 2.4);
            }
            default: {
                return f;
            }
        }
    }

    @Override  // androidx.compose.ui.text.X
    public boolean isIncluded(l l0, l l1) {
        switch(this.b) {
            case 15: {
                return l0.overlaps(l1);
            }
            case 16: {
                return !l1.isEmpty() && l0.getLeft() >= l1.getLeft() && l0.getRight() <= l1.getRight() && l0.getTop() >= l1.getTop() && l0.getBottom() <= l1.getBottom();
            }
            default: {
                return l1.contains-k-4lQ0M(l0.getCenter-F1C5BW0());
            }
        }
    }

    @Override  // N5.b
    public Object parse(JsonReader jsonReader0) {
        return c.a(jsonReader0);
    }

    @Override  // androidx.core.splashscreen.p
    public boolean shouldKeepOnScreen() {
        return false;
    }

    @Override  // androidx.core.util.n
    public boolean test(Object object0) {
        return Objects.isNull(object0);
    }
}

