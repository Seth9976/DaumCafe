package Fd;

import android.graphics.PorterDuff.Mode;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;

public final class c implements View.OnTouchListener {
    public final int b;

    public c(int v) {
        this.b = v;
        super();
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        switch(this.b) {
            case 0: {
                return true;
            }
            case 1: {
                int v = motionEvent0.getAction();
                switch(v) {
                    case 0: {
                        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.ImageView");
                        ((ImageView)view0).setColorFilter(((ImageView)view0).getResources().getColor(Q0.dim_page_50), PorterDuff.Mode.SRC_ATOP);
                        break;
                    }
                    case 1: {
                        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.ImageView");
                        ((ImageView)view0).clearColorFilter();
                        return false;
                    }
                    default: {
                        if(v == 3) {
                            A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.ImageView");
                            ((ImageView)view0).clearColorFilter();
                            return false;
                        }
                    }
                }
                return false;
            }
            case 2: {
                return true;
            }
            case 3: {
                return true;
            }
            case 4: {
                if(view0.getId() == T0.item_request_form_text_type_edit_text) {
                    view0.getParent().requestDisallowInterceptTouchEvent(true);
                    if((motionEvent0.getAction() & 0xFF) == 1) {
                        view0.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
                return false;
            }
            case 5: {
                return true;
            }
            case 6: {
                return true;
            }
            default: {
                return true;
            }
        }
    }
}

