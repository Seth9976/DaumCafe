package net.daum.android.cafe.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;

public class CommentButton extends AppCompatButton {
    public int e;

    public CommentButton(Context context0) {
        this(context0, null);
    }

    public CommentButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CommentButton(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.setGravity(17);
        this.setBackgroundResource(S0.comment_background_circle);
        this.setTextColor(context0.getColor(Q0.type_1));
        this.setSoundEffectsEnabled(false);
    }

    public int getCount() {
        return this.e;
    }

    public void setCount(int v) {
        this.e = v;
        if(v >= 1000) {
            this.setText(Integer.toString(Math.min(v, 0x270F)));
            this.setTextSize(2, 12.0f);
            return;
        }
        this.setText(Integer.toString(v));
        this.setTextSize(2, 14.0f);
    }
}

