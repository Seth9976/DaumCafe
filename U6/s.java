package U6;

import Q3.J;
import android.os.Handler;
import android.text.Layout;
import android.text.Spannable;
import android.text.method.ArrowKeyMovementMethod;
import android.text.method.MovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

public final class s extends ArrowKeyMovementMethod {
    public Handler a;
    public boolean b;
    public boolean c;
    public static s d;

    @Override  // android.text.method.ArrowKeyMovementMethod
    public static MovementMethod getInstance() {
        if(s.d == null) {
            s s0 = new s();  // 初始化器: Landroid/text/method/ArrowKeyMovementMethod;-><init>()V
            s0.b = false;
            s.d = s0;
            s0.a = new Handler();
        }
        return s.d;
    }

    public boolean isEmoticonTouch() {
        return this.c;
    }

    @Override  // android.text.method.ArrowKeyMovementMethod
    public boolean onTouchEvent(TextView textView0, Spannable spannable0, MotionEvent motionEvent0) {
        try {
            int v = motionEvent0.getAction();
            if(v == 3) {
                Handler handler0 = this.a;
                if(handler0 != null) {
                    handler0.removeCallbacksAndMessages(null);
                }
            }
            if(v == 0 || v == 1) {
                int v1 = (int)motionEvent0.getX();
                int v2 = (int)motionEvent0.getY();
                int v3 = textView0.getTotalPaddingLeft();
                int v4 = textView0.getTotalPaddingTop();
                int v5 = v1 - v3 + textView0.getScrollX();
                int v6 = v2 - v4 + textView0.getScrollY();
                Layout layout0 = textView0.getLayout();
                int v7 = layout0.getOffsetForHorizontal(layout0.getLineForVertical(v6), ((float)v5));
                com.kakao.emoticon.ui.widget.s[] arr_s = (com.kakao.emoticon.ui.widget.s[])spannable0.getSpans(v7, v7, com.kakao.emoticon.ui.widget.s.class);
                if(arr_s.length != 0 && arr_s[0].contains(v5, v6)) {
                    this.c = true;
                    if(v == 1) {
                        Handler handler1 = this.a;
                        if(handler1 != null) {
                            handler1.removeCallbacksAndMessages(null);
                        }
                        if(!this.b) {
                            arr_s[0].onClick(textView0);
                        }
                        this.b = false;
                        return true;
                    }
                    this.a.postDelayed(new J(2, this, arr_s, textView0, motionEvent0), 500L);
                    return true;
                }
                this.c = false;
            }
            return super.onTouchEvent(textView0, spannable0, motionEvent0);
        }
        catch(Exception unused_ex) {
            return false;
        }
    }
}

