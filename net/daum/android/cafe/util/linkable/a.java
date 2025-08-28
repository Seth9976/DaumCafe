package net.daum.android.cafe.util.linkable;

import android.content.Context;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a extends LinkMovementMethod {
    public static final int $stable;
    public static final wc.a Companion;
    public final CafeLinkMovementMethod.LinkPressedSpan a;
    public static a b;

    static {
        a.Companion = new wc.a(null);
        a.$stable = 8;
    }

    public a(int v, s s0) {
        super();
        this.a = new CafeLinkMovementMethod.LinkPressedSpan(v);
    }

    public static final a getInstance(Context context0) {
        return a.Companion.getInstance(context0);
    }

    @Override  // android.text.method.LinkMovementMethod
    public boolean onTouchEvent(TextView textView0, Spannable spannable0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(textView0, "widget");
        A.checkNotNullParameter(spannable0, "text");
        A.checkNotNullParameter(motionEvent0, "event");
        CafeLinkMovementMethod.LinkPressedSpan[] arr_cafeLinkMovementMethod$LinkPressedSpan = (CafeLinkMovementMethod.LinkPressedSpan[])spannable0.getSpans(0, spannable0.length(), CafeLinkMovementMethod.LinkPressedSpan.class);
        int v = arr_cafeLinkMovementMethod$LinkPressedSpan.length - 1;
        if(v >= 0) {
            while(true) {
                spannable0.removeSpan(arr_cafeLinkMovementMethod$LinkPressedSpan[v]);
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        switch(motionEvent0.getAction()) {
            case 0: 
            case 2: {
                int v1 = (int)motionEvent0.getX();
                int v2 = (int)motionEvent0.getY();
                int v3 = wc.a.access$textOffset(a.Companion, textView0, v1, v2);
                CafeURLSpan[] arr_cafeURLSpan = (CafeURLSpan[])spannable0.getSpans(v3, v3, CafeURLSpan.class);
                A.checkNotNull(arr_cafeURLSpan);
                if(arr_cafeURLSpan.length != 0) {
                    CafeURLSpan cafeURLSpan0 = arr_cafeURLSpan[0];
                    int v4 = spannable0.getSpanStart(cafeURLSpan0);
                    int v5 = spannable0.getSpanEnd(cafeURLSpan0);
                    int v6 = spannable0.getSpanFlags(cafeURLSpan0);
                    spannable0.setSpan(this.a, v4, v5, v6);
                    return true;
                }
                return super.onTouchEvent(textView0, spannable0, motionEvent0);
            }
            default: {
                return super.onTouchEvent(textView0, spannable0, motionEvent0);
            }
        }
    }
}

