package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Align;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;

public final class v extends View {
    public int b;
    public View c;
    public int d;

    public v(Context context0) {
        super(context0);
        this.b = -1;
        this.c = null;
        this.d = 4;
        this.a(null);
    }

    public v(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = -1;
        this.c = null;
        this.d = 4;
        this.a(attributeSet0);
    }

    public v(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = -1;
        this.c = null;
        this.d = 4;
        this.a(attributeSet0);
    }

    public v(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v);
        this.b = -1;
        this.c = null;
        this.d = 4;
        this.a(attributeSet0);
    }

    public final void a(AttributeSet attributeSet0) {
        this.setVisibility(this.d);
        this.b = -1;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, x.ConstraintLayout_placeholder);
            int v = typedArray0.getIndexCount();
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = typedArray0.getIndex(v1);
                if(v2 == x.ConstraintLayout_placeholder_content) {
                    this.b = typedArray0.getResourceId(v2, this.b);
                }
                else if(v2 == x.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.d = typedArray0.getInt(v2, this.d);
                }
            }
            typedArray0.recycle();
        }
    }

    public View getContent() {
        return this.c;
    }

    public int getEmptyVisibility() {
        return this.d;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        if(this.isInEditMode()) {
            canvas0.drawRGB(0xDF, 0xDF, 0xDF);
            Paint paint0 = new Paint();
            paint0.setARGB(0xFF, 210, 210, 210);
            paint0.setTextAlign(Paint.Align.CENTER);
            paint0.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect0 = new Rect();
            canvas0.getClipBounds(rect0);
            paint0.setTextSize(((float)rect0.height()));
            int v = rect0.height();
            int v1 = rect0.width();
            paint0.setTextAlign(Paint.Align.LEFT);
            paint0.getTextBounds("?", 0, 1, rect0);
            canvas0.drawText("?", ((float)v1) / 2.0f - ((float)rect0.width()) / 2.0f - ((float)rect0.left), ((float)rect0.height()) / 2.0f + ((float)v) / 2.0f - ((float)rect0.bottom), paint0);
        }
    }

    public void setContentId(int v) {
        if(this.b == v) {
            return;
        }
        View view0 = this.c;
        if(view0 != null) {
            view0.setVisibility(0);
            ((e)this.c.getLayoutParams()).mIsInPlaceholder = false;
            this.c = null;
        }
        this.b = v;
        if(v != -1) {
            View view1 = ((View)this.getParent()).findViewById(v);
            if(view1 != null) {
                view1.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int v) {
        this.d = v;
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout0) {
        if(this.c == null) {
            return;
        }
        e e0 = (e)this.getLayoutParams();
        e e1 = (e)this.c.getLayoutParams();
        e1.mWidget.setVisibility(0);
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.FIXED;
        if(e0.mWidget.getHorizontalDimensionBehaviour() != constraintWidget$DimensionBehaviour0) {
            e0.mWidget.setWidth(e1.mWidget.getWidth());
        }
        if(e0.mWidget.getVerticalDimensionBehaviour() != constraintWidget$DimensionBehaviour0) {
            e0.mWidget.setHeight(e1.mWidget.getHeight());
        }
        e1.mWidget.setVisibility(8);
    }

    public void updatePreLayout(ConstraintLayout constraintLayout0) {
        if(this.b == -1 && !this.isInEditMode()) {
            this.setVisibility(this.d);
        }
        View view0 = constraintLayout0.findViewById(this.b);
        this.c = view0;
        if(view0 != null) {
            ((e)view0.getLayoutParams()).mIsInPlaceholder = true;
            this.c.setVisibility(0);
            this.setVisibility(0);
        }
    }
}

