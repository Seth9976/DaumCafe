package net.daum.android.cafe.activity.write.memo.widget;

import Bb.v;
import Cb.e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnFocusChangeListener;
import android.view.View.OnTouchListener;
import android.view.View;
import r.G;

public class WriteEditorEditText extends G implements View.OnFocusChangeListener, View.OnTouchListener {
    public e b;

    public WriteEditorEditText(Context context0) {
        super(context0);
        this.init();
    }

    public WriteEditorEditText(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.init();
    }

    public WriteEditorEditText(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.init();
    }

    public String getContent() {
        return this.getText().toString();
    }

    public void init() {
        this.setOnFocusChangeListener(this);
        this.setOnTouchListener(this);
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
        e e0 = this.b;
        if(e0 != null) {
            ((v)e0).onEditTextFocusChanged(this, z);
        }
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        if((motionEvent0.getAction() & 0xFF) == 1) {
            this.requestFocus();
        }
        return false;
    }

    public void setOnEditTextCallback(e e0) {
        this.b = e0;
    }
}

