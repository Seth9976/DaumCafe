package net.daum.android.cafe.activity.write.memo.widget;

import Cb.d;
import Cb.i;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableList;
import vc.a;
import zb.b;

public class WriteEditorLinearLayout extends LinearLayout {
    public WriteEditorLinearLayout(Context context0) {
        super(context0);
    }

    public WriteEditorLinearLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public WriteEditorLinearLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    public void addContentLayout(int v, WritableList writableList0, d d0) {
        WritableContent writableContent0 = new WritableContent();
        WriteEditorContentLayout writeEditorContentLayout0 = new WriteEditorContentLayout(this.getContext());
        writeEditorContentLayout0.initWritable(writableContent0, d0);
        writableList0.addWritable(v - 1, writeEditorContentLayout0);
        this.addView(writeEditorContentLayout0, v);
        a.show(writeEditorContentLayout0.getContentEditText());
    }

    public void addEmptyEditContentLayoutAfterWritable(WritableList writableList0, b b0) {
        WriteEditorContentLayout writeEditorContentLayout0 = new WriteEditorContentLayout(this.getContext());
        writeEditorContentLayout0.initWritable(new WritableContent(), b0);
        writableList0.addWritable(writeEditorContentLayout0);
        this.addView(writeEditorContentLayout0);
    }

    public void addWritableLayout(WritableData writableData0, WritableList writableList0, b b0) {
        this.addWritableLayout(writableData0, writableList0, b0, false);
    }

    public void addWritableLayout(WritableData writableData0, WritableList writableList0, b b0, boolean z) {
        Cb.b b1 = yb.b.createWritableLayout(writableData0.getType(), this.getContext());
        if(b1 != null) {
            writableList0.addWritable(b1);
            b1.initWritable(writableData0, b0);
            this.addView(((View)b1));
            if(!z) {
                int v = this.getChildCount();
                if(this.getParent() instanceof ScrollView) {
                    ((ScrollView)this.getParent()).requestChildFocus(null, this.getChildAt(v - 1));
                }
            }
        }
    }

    public void applyEditedWritable(WritableData writableData0) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.getChildAt(v1) instanceof Cb.b) {
                Cb.b b0 = (Cb.b)this.getChildAt(v1);
                if(b0.getWritableData() == writableData0) {
                    b0.initWritable(writableData0, null);
                }
            }
        }
    }

    public EditText findFirstEditText() {
        WriteEditorContentLayout writeEditorContentLayout0 = (WriteEditorContentLayout)this.findWritableLayout(WriteContentType.TEXT);
        return writeEditorContentLayout0 == null ? null : writeEditorContentLayout0.getContentEditText();
    }

    public Cb.b findWritableLayout(WriteContentType writeContentType0) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.getChildAt(v1) instanceof Cb.b) {
                Cb.b b0 = (Cb.b)this.getChildAt(v1);
                if(b0.getWritableData().getType() == writeContentType0) {
                    return b0;
                }
            }
        }
        return null;
    }

    public int getChildCount(WriteContentType writeContentType0) {
        int v = this.getChildCount();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.getChildAt(v1) instanceof Cb.b && writeContentType0 == ((Cb.b)this.getChildAt(v1)).getWritableData().getType()) {
                ++v2;
            }
        }
        return v2;
    }

    public Cb.b getLastWritableLayout() {
        int v = this.getChildCount();
        return this.getChildAt(v - 1) instanceof Cb.b ? ((Cb.b)this.getChildAt(v - 1)) : null;
    }

    public int getPositionForThumbLayout(Cb.a a0) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(a0 == this.getChildAt(v1)) {
                return v1;
            }
        }
        return -1;
    }

    public void removeView(Cb.a a0) {
        int v = this.getPositionForThumbLayout(a0);
        if(v != -1) {
            this.removeViewAt(v);
        }
    }

    public void removeViewWithWritable(Cb.b b0) {
        if(!(b0 instanceof WriteEditorContentLayout)) {
            return;
        }
        for(int v = this.getChildCount() - 1; v >= 0; --v) {
            if(b0.equals(this.getChildAt(v))) {
                this.removeViewAt(v);
            }
        }
    }

    public void setImageByVisibility(Rect rect0) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.getChildAt(v1) instanceof Cb.a) {
                ((i)(((Cb.a)this.getChildAt(v1)))).setImageByVisibility(rect0);
            }
        }
    }

    public void trimChildLayout(View view0, WritableList writableList0) {
        for(int v = this.getChildCount() - 1; v >= 0; --v) {
            View view1 = this.getChildAt(v);
            if(view1 != view0) {
                this.removeView(view1);
            }
        }
        for(Object object0: writableList0.getWritableList()) {
            Cb.b b0 = (Cb.b)object0;
            if(b0 instanceof View) {
                this.addView(((View)b0));
            }
        }
    }
}

