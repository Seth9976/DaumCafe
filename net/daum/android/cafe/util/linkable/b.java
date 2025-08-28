package net.daum.android.cafe.util.linkable;

import android.content.Context;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.A;

public final class b implements View.OnTouchListener {
    public static final int $stable;
    public static final wc.b Companion;
    public final CafeLinkMovementTouchListener.LinkPressedSpan b;
    public static b c;

    static {
        b.Companion = new wc.b(null);
        b.$stable = 8;
    }

    public b(int v) {
        super();
        this.b = new CafeLinkMovementTouchListener.LinkPressedSpan(v);
    }

    public static final b getInstance(Context context0) {
        return b.Companion.getInstance(context0);
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(view0, "widget");
        A.checkNotNullParameter(motionEvent0, "event");
        if(!(view0 instanceof TextView)) {
            return false;
        }
        CharSequence charSequence0 = ((TextView)view0).getText();
        A.checkNotNullExpressionValue(charSequence0, "getText(...)");
        SpannableString spannableString0 = SpannableString.valueOf(charSequence0);
        int v = (int)motionEvent0.getX();
        int v1 = (int)motionEvent0.getY();
        int v2 = wc.b.access$textOffset(b.Companion, ((TextView)view0), v, v1);
        CafeURLSpan[] arr_cafeURLSpan = (CafeURLSpan[])spannableString0.getSpans(v2, v2, CafeURLSpan.class);
        A.checkNotNull(arr_cafeURLSpan);
        if(arr_cafeURLSpan.length == 0) {
            return false;
        }
        CafeURLSpan cafeURLSpan0 = arr_cafeURLSpan[0];
        switch(motionEvent0.getAction()) {
            case 0: {
                int v3 = spannableString0.getSpanStart(cafeURLSpan0);
                int v4 = spannableString0.getSpanEnd(cafeURLSpan0);
                int v5 = spannableString0.getSpanFlags(cafeURLSpan0);
                spannableString0.setSpan(this.b, v3, v4, v5);
                ((TextView)view0).setText(spannableString0);
                return true;
            }
            case 1: {
                CafeLinkMovementTouchListener.LinkPressedSpan[] arr_cafeLinkMovementTouchListener$LinkPressedSpan = (CafeLinkMovementTouchListener.LinkPressedSpan[])spannableString0.getSpans(0, spannableString0.length(), CafeLinkMovementTouchListener.LinkPressedSpan.class);
                int v6 = arr_cafeLinkMovementTouchListener$LinkPressedSpan.length - 1;
                if(v6 >= 0) {
                    while(true) {
                        spannableString0.removeSpan(arr_cafeLinkMovementTouchListener$LinkPressedSpan[v6]);
                        if(v6 - 1 < 0) {
                            break;
                        }
                        --v6;
                    }
                }
                ((TextView)view0).setText(spannableString0);
                cafeURLSpan0.onClick(view0);
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

