package Bb;

import Cb.b;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.activity.write.memo.widget.WriteEditorContentLayout;
import vc.a;

public final class r implements View.OnTouchListener {
    public final ViewConfiguration b;
    public float c;
    public float d;
    public final v e;

    public r(v v0) {
        super();
        this.e = v0;
        this.b = ViewConfiguration.get(v0.b.getContext());
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        v v0 = this.e;
        boolean z = v0.n.size() == 1 && v0.n.hasNoMediaContent();
        int v1 = v0.g.getChildCount();
        int v2 = motionEvent0.getAction();
        switch(v2 & 0xFF) {
            case 0: {
                this.c = motionEvent0.getRawX();
                this.d = motionEvent0.getRawY();
                if(z && v0.j) {
                    v0.g.findFirstEditText().requestFocus();
                    return false;
                }
                if(v1 < 10) {
                    b b0 = v0.g.getLastWritableLayout();
                    if((b0 == null || b0.getWritableData().getType() != WriteContentType.TEXT || !(b0 instanceof WriteEditorContentLayout)) && v1 != 3) {
                        v0.g.addEmptyEditContentLayoutAfterWritable(v0.n, v0);
                        return false;
                    }
                }
                break;
            }
            case 1: {
                b b1 = v0.g.getLastWritableLayout();
                if(z) {
                    EditText editText0 = v0.g.findFirstEditText();
                    if(editText0 != null && !v0.j) {
                        a.show(editText0);
                        return false;
                    }
                }
                else if(v1 <= 10 && b1 != null && b1.getWritableData().getType() == WriteContentType.TEXT && b1 instanceof WriteEditorContentLayout && (Math.abs(this.c - motionEvent0.getRawX()) < ((float)this.b.getScaledTouchSlop()) && Math.abs(this.d - motionEvent0.getRawY()) < ((float)this.b.getScaledTouchSlop()))) {
                    EditText editText1 = ((WriteEditorContentLayout)b1).getContentEditText();
                    if(editText1 != null && !v0.j) {
                        a.show(editText1);
                        return false;
                    }
                }
                break;
            }
            default: {
                if((v2 & 0xFF) == 2 && !z) {
                    v0.b();
                    view0.requestFocusFromTouch();
                    return false;
                }
            }
        }
        return false;
    }
}

