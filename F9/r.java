package F9;

import G9.o;
import T9.b;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import bc.a;
import com.google.android.material.search.d;
import java.util.Timer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;
import net.daum.android.cafe.activity.cafe.search.j;
import net.daum.android.cafe.activity.image.w;
import v5.l;
import v9.v;

public final class r implements View.OnTouchListener {
    public final int b;
    public final Object c;

    public r(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                switch(motionEvent0.getAction()) {
                    case 1: 
                    case 3: {
                        ((j)((t)object0).b).checkHeaderViewExpandForce();
                        return false;
                    }
                    default: {
                        return false;
                    }
                }
            }
            case 1: {
                A.checkNotNullParameter(motionEvent0, "event");
                if(motionEvent0.getAction() == 1) {
                    ((o)object0).d.etSearchInput.setCursorVisible(true);
                    ((j)((o)object0).c).displayStateSearchResult(false);
                }
                return false;
            }
            case 2: {
                A.checkNotNullParameter(motionEvent0, "event");
                if(motionEvent0.getAction() == 1) {
                    ((b)object0).b.etSearchQuery.setCursorVisible(true);
                    ((b)object0).setSelected(true);
                }
                return false;
            }
            case 3: {
                int v = motionEvent0.getAction();
                switch(v) {
                    case 0: {
                        ((w)object0).b.ivImage.setColorFilter(0x7F000000, PorterDuff.Mode.SRC_OVER);
                        break;
                    }
                    case 1: {
                        ((w)object0).b.ivImage.setColorFilter(0, PorterDuff.Mode.SRC_OVER);
                        return false;
                    }
                    default: {
                        if(v == 2) {
                            ((w)object0).b.ivImage.setColorFilter(0, PorterDuff.Mode.SRC_OVER);
                            return false;
                        }
                    }
                }
                return false;
            }
            case 4: {
                if(((d)object0).b()) {
                    ((d)object0).clearFocusAndHideKeyboard();
                }
                return false;
            }
            case 5: {
                ((l)object0).getClass();
                if(motionEvent0.getAction() == 1) {
                    long v1 = System.currentTimeMillis() - ((l)object0).o;
                    if(v1 < 0L || v1 > 300L) {
                        ((l)object0).m = false;
                    }
                    ((l)object0).p();
                    ((l)object0).m = true;
                    ((l)object0).o = System.currentTimeMillis();
                }
                return false;
            }
            case 6: {
                if(motionEvent0 != null && motionEvent0.getAction() == 0) {
                    ((v9.r)object0).e.removeCallbacksAndMessages(null);
                    return false;
                }
                if(motionEvent0 != null && motionEvent0.getAction() == 1) {
                    ((v9.r)object0).f();
                }
                return false;
            }
            case 7: {
                if(motionEvent0 != null && motionEvent0.getAction() == 0) {
                    ((v)object0).b.removeCallbacksAndMessages(null);
                    return false;
                }
                if(motionEvent0 != null && motionEvent0.getAction() == 1) {
                    ((v)object0).a();
                }
                return false;
            }
            default: {
                ((CheerupWidgetView)object0).getClass();
                switch(motionEvent0.getAction()) {
                    case 0: {
                        a.i("CheerupWidget", new Object[]{"ACTION_DOWN"});
                        ((CheerupWidgetView)object0).k = true;
                        ((CheerupWidgetView)object0).d.setVisibility(8);
                        ((CheerupWidgetView)object0).e.setVisibility(0);
                        if(!((CheerupWidgetView)object0).h) {
                            Drawable drawable0 = ((CheerupWidgetView)object0).getContext().getResources().getDrawable(S0.shape_oval_solid_iconlywhite);
                            ((CheerupWidgetView)object0).b.setBackground(drawable0);
                        }
                        ((CheerupWidgetView)object0).o = new Timer();
                        x9.b b0 = new x9.b(((CheerupWidgetView)object0));
                        ((CheerupWidgetView)object0).o.schedule(b0, 0L, 200L);
                        return true;
                    }
                    case 1: {
                        a.i("CheerupWidget", new Object[]{"ACTION_UP"});
                        ((CheerupWidgetView)object0).o.cancel();
                        ((CheerupWidgetView)object0).k = false;
                        return true;
                    }
                    case 3: {
                        a.i("CheerupWidget", new Object[]{"ACTION_CANCLE"});
                        ((CheerupWidgetView)object0).o.cancel();
                        ((CheerupWidgetView)object0).k = false;
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
            }
        }
    }
}

