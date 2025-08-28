package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.widget.D;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.x;
import n0.f;
import n0.i;
import n0.m;
import n0.p;

public class Flow extends D {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE;
    public i l;

    public Flow(Context context0) {
        super(context0);
    }

    public Flow(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public Flow(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // androidx.constraintlayout.widget.D
    public final void i(AttributeSet attributeSet0) {
        super.i(attributeSet0);
        this.l = new i();
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, x.ConstraintLayout_Layout);
            int v = typedArray0.getIndexCount();
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = typedArray0.getIndex(v1);
                if(v2 == x.ConstraintLayout_Layout_android_orientation) {
                    this.l.setOrientation(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_padding) {
                    this.l.setPadding(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingStart) {
                    this.l.setPaddingStart(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingEnd) {
                    this.l.setPaddingEnd(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingLeft) {
                    this.l.setPaddingLeft(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingTop) {
                    this.l.setPaddingTop(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingRight) {
                    this.l.setPaddingRight(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_android_paddingBottom) {
                    this.l.setPaddingBottom(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_wrapMode) {
                    this.l.setWrapMode(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.l.setHorizontalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.l.setVerticalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.l.setFirstHorizontalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.l.setLastHorizontalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.l.setFirstVerticalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.l.setLastVerticalStyle(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.l.setHorizontalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.l.setFirstHorizontalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.l.setLastHorizontalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.l.setFirstVerticalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.l.setLastVerticalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_verticalBias) {
                    this.l.setVerticalBias(typedArray0.getFloat(v2, 0.5f));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.l.setHorizontalAlign(typedArray0.getInt(v2, 2));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.l.setVerticalAlign(typedArray0.getInt(v2, 2));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.l.setHorizontalGap(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_verticalGap) {
                    this.l.setVerticalGap(typedArray0.getDimensionPixelSize(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.l.setMaxElementsWrap(typedArray0.getInt(v2, -1));
                }
            }
            typedArray0.recycle();
        }
        this.e = this.l;
        this.validateParams();
    }

    @Override  // androidx.constraintlayout.widget.b
    public void loadParameters(l l0, m m0, e e0, SparseArray sparseArray0) {
        super.loadParameters(l0, m0, e0, sparseArray0);
        if(m0 instanceof i) {
            int v = e0.orientation;
            if(v != -1) {
                ((i)m0).setOrientation(v);
            }
        }
    }

    @Override  // androidx.constraintlayout.widget.b
    public final void onMeasure(int v, int v1) {
        this.onMeasure(this.l, v, v1);
    }

    @Override  // androidx.constraintlayout.widget.D
    public void onMeasure(p p0, int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getSize(v);
        int v4 = View.MeasureSpec.getMode(v1);
        int v5 = View.MeasureSpec.getSize(v1);
        if(p0 != null) {
            p0.measure(v2, v3, v4, v5);
            this.setMeasuredDimension(p0.getMeasuredWidth(), p0.getMeasuredHeight());
            return;
        }
        this.setMeasuredDimension(0, 0);
    }

    @Override  // androidx.constraintlayout.widget.b
    public void resolveRtl(f f0, boolean z) {
        this.l.applyRtl(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.l.setFirstHorizontalBias(f);
        this.requestLayout();
    }

    public void setFirstHorizontalStyle(int v) {
        this.l.setFirstHorizontalStyle(v);
        this.requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.l.setFirstVerticalBias(f);
        this.requestLayout();
    }

    public void setFirstVerticalStyle(int v) {
        this.l.setFirstVerticalStyle(v);
        this.requestLayout();
    }

    public void setHorizontalAlign(int v) {
        this.l.setHorizontalAlign(v);
        this.requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.l.setHorizontalBias(f);
        this.requestLayout();
    }

    public void setHorizontalGap(int v) {
        this.l.setHorizontalGap(v);
        this.requestLayout();
    }

    public void setHorizontalStyle(int v) {
        this.l.setHorizontalStyle(v);
        this.requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.l.setLastHorizontalBias(f);
        this.requestLayout();
    }

    public void setLastHorizontalStyle(int v) {
        this.l.setLastHorizontalStyle(v);
        this.requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.l.setLastVerticalBias(f);
        this.requestLayout();
    }

    public void setLastVerticalStyle(int v) {
        this.l.setLastVerticalStyle(v);
        this.requestLayout();
    }

    public void setMaxElementsWrap(int v) {
        this.l.setMaxElementsWrap(v);
        this.requestLayout();
    }

    public void setOrientation(int v) {
        this.l.setOrientation(v);
        this.requestLayout();
    }

    public void setPadding(int v) {
        this.l.setPadding(v);
        this.requestLayout();
    }

    public void setPaddingBottom(int v) {
        this.l.setPaddingBottom(v);
        this.requestLayout();
    }

    public void setPaddingLeft(int v) {
        this.l.setPaddingLeft(v);
        this.requestLayout();
    }

    public void setPaddingRight(int v) {
        this.l.setPaddingRight(v);
        this.requestLayout();
    }

    public void setPaddingTop(int v) {
        this.l.setPaddingTop(v);
        this.requestLayout();
    }

    public void setVerticalAlign(int v) {
        this.l.setVerticalAlign(v);
        this.requestLayout();
    }

    public void setVerticalBias(float f) {
        this.l.setVerticalBias(f);
        this.requestLayout();
    }

    public void setVerticalGap(int v) {
        this.l.setVerticalGap(v);
        this.requestLayout();
    }

    public void setVerticalStyle(int v) {
        this.l.setVerticalStyle(v);
        this.requestLayout();
    }

    public void setWrapMode(int v) {
        this.l.setWrapMode(v);
        this.requestLayout();
    }
}

