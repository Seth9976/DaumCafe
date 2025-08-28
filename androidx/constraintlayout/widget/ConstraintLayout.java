package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import j0.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n0.d;
import n0.g;
import n0.k;

public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    SparseArray mChildrenByIds;
    private ArrayList mConstraintHelpers;
    protected j mConstraintLayoutSpec;
    private r mConstraintSet;
    private int mConstraintSetId;
    private HashMap mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected g mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    f mMeasurer;
    private h mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray mTempMapIdToWidget;
    private static z sSharedValues;

    public ConstraintLayout(Context context0) {
        super(context0);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = 0x7FFFFFFF;
        this.mMaxHeight = 0x7FFFFFFF;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 0x101;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        this.a(null, 0, 0);
    }

    public ConstraintLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = 0x7FFFFFFF;
        this.mMaxHeight = 0x7FFFFFFF;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 0x101;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        this.a(attributeSet0, 0, 0);
    }

    public ConstraintLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = 0x7FFFFFFF;
        this.mMaxHeight = 0x7FFFFFFF;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 0x101;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        this.a(attributeSet0, v, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new g();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = 0x7FFFFFFF;
        this.mMaxHeight = 0x7FFFFFFF;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 0x101;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        this.a(attributeSet0, v, v1);
    }

    public final void a(AttributeSet attributeSet0, int v, int v1) {
        this.mLayoutWidget.setCompanionWidget(this);
        this.mLayoutWidget.setMeasurer(this.mMeasurer);
        this.mChildrenByIds.put(this.getId(), this);
        this.mConstraintSet = null;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, x.ConstraintLayout_Layout, v, v1);
            int v2 = typedArray0.getIndexCount();
            for(int v3 = 0; v3 < v2; ++v3) {
                int v4 = typedArray0.getIndex(v3);
                if(v4 == x.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArray0.getDimensionPixelOffset(v4, this.mMinWidth);
                }
                else if(v4 == x.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArray0.getDimensionPixelOffset(v4, this.mMinHeight);
                }
                else if(v4 == x.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArray0.getDimensionPixelOffset(v4, this.mMaxWidth);
                }
                else if(v4 == x.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArray0.getDimensionPixelOffset(v4, this.mMaxHeight);
                }
                else if(v4 == x.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArray0.getInt(v4, this.mOptimizationLevel);
                }
                else if(v4 == x.ConstraintLayout_Layout_layoutDescription) {
                    int v5 = typedArray0.getResourceId(v4, 0);
                    if(v5 != 0) {
                        try {
                            this.parseLayoutDescription(v5);
                        }
                        catch(Resources.NotFoundException unused_ex) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                }
                else if(v4 == x.ConstraintLayout_Layout_constraintSet) {
                    int v6 = typedArray0.getResourceId(v4, 0);
                    try {
                        r r0 = new r();
                        this.mConstraintSet = r0;
                        r0.load(this.getContext(), v6);
                    }
                    catch(Resources.NotFoundException unused_ex) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = v6;
                }
            }
            typedArray0.recycle();
        }
        this.mLayoutWidget.setOptimizationLevel(this.mOptimizationLevel);
    }

    public void addValueModifier(androidx.constraintlayout.widget.g g0) {
        if(this.mModifiers == null) {
            this.mModifiers = new ArrayList();
        }
        this.mModifiers.add(g0);
    }

    public void applyConstraintsFromLayoutParams(boolean z, View view0, n0.f f0, e e0, SparseArray sparseArray0) {
        e0.validate();
        e0.helped = false;
        f0.setVisibility(view0.getVisibility());
        if(e0.mIsInPlaceholder) {
            f0.setInPlaceholder(true);
            f0.setVisibility(8);
        }
        f0.setCompanionWidget(view0);
        if(view0 instanceof b) {
            ((b)view0).resolveRtl(f0, this.mLayoutWidget.isRtl());
        }
        if(e0.mIsGuideline) {
            int v = e0.mResolvedGuideBegin;
            int v1 = e0.mResolvedGuideEnd;
            float f1 = e0.mResolvedGuidePercent;
            if(f1 != -1.0f) {
                ((k)f0).setGuidePercent(f1);
                return;
            }
            if(v != -1) {
                ((k)f0).setGuideBegin(v);
                return;
            }
            if(v1 != -1) {
                ((k)f0).setGuideEnd(v1);
            }
        }
        else {
            int v2 = e0.mResolvedLeftToLeft;
            int v3 = e0.mResolvedLeftToRight;
            int v4 = e0.mResolvedRightToLeft;
            int v5 = e0.mResolvedRightToRight;
            int v6 = e0.mResolveGoneLeftMargin;
            int v7 = e0.mResolveGoneRightMargin;
            float f2 = e0.mResolvedHorizontalBias;
            int v8 = e0.circleConstraint;
            if(v8 == -1) {
                if(v2 != -1) {
                    Object object0 = sparseArray0.get(v2);
                    if(((n0.f)object0) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.LEFT, ((n0.f)object0), ConstraintAnchor.Type.LEFT, e0.leftMargin, v6);
                    }
                }
                else if(v3 != -1) {
                    Object object1 = sparseArray0.get(v3);
                    if(((n0.f)object1) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.LEFT, ((n0.f)object1), ConstraintAnchor.Type.RIGHT, e0.leftMargin, v6);
                    }
                }
                if(v4 != -1) {
                    Object object2 = sparseArray0.get(v4);
                    if(((n0.f)object2) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.RIGHT, ((n0.f)object2), ConstraintAnchor.Type.LEFT, e0.rightMargin, v7);
                    }
                }
                else if(v5 != -1) {
                    Object object3 = sparseArray0.get(v5);
                    if(((n0.f)object3) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.RIGHT, ((n0.f)object3), ConstraintAnchor.Type.RIGHT, e0.rightMargin, v7);
                    }
                }
                int v9 = e0.topToTop;
                if(v9 == -1) {
                    int v10 = e0.topToBottom;
                    if(v10 != -1) {
                        Object object5 = sparseArray0.get(v10);
                        if(((n0.f)object5) != null) {
                            f0.immediateConnect(ConstraintAnchor.Type.TOP, ((n0.f)object5), ConstraintAnchor.Type.BOTTOM, e0.topMargin, e0.goneTopMargin);
                        }
                    }
                }
                else {
                    Object object4 = sparseArray0.get(v9);
                    if(((n0.f)object4) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.TOP, ((n0.f)object4), ConstraintAnchor.Type.TOP, e0.topMargin, e0.goneTopMargin);
                    }
                }
                int v11 = e0.bottomToTop;
                if(v11 == -1) {
                    int v12 = e0.bottomToBottom;
                    if(v12 != -1) {
                        Object object7 = sparseArray0.get(v12);
                        if(((n0.f)object7) != null) {
                            f0.immediateConnect(ConstraintAnchor.Type.BOTTOM, ((n0.f)object7), ConstraintAnchor.Type.BOTTOM, e0.bottomMargin, e0.goneBottomMargin);
                        }
                    }
                }
                else {
                    Object object6 = sparseArray0.get(v11);
                    if(((n0.f)object6) != null) {
                        f0.immediateConnect(ConstraintAnchor.Type.BOTTOM, ((n0.f)object6), ConstraintAnchor.Type.TOP, e0.bottomMargin, e0.goneBottomMargin);
                    }
                }
                int v13 = e0.baselineToBaseline;
                if(v13 == -1) {
                    int v14 = e0.baselineToTop;
                    if(v14 == -1) {
                        int v15 = e0.baselineToBottom;
                        if(v15 != -1) {
                            this.b(f0, e0, sparseArray0, v15, ConstraintAnchor.Type.BOTTOM);
                        }
                    }
                    else {
                        this.b(f0, e0, sparseArray0, v14, ConstraintAnchor.Type.TOP);
                    }
                }
                else {
                    this.b(f0, e0, sparseArray0, v13, ConstraintAnchor.Type.BASELINE);
                }
                if(f2 >= 0.0f) {
                    f0.setHorizontalBiasPercent(f2);
                }
                float f4 = e0.verticalBias;
                if(f4 >= 0.0f) {
                    f0.setVerticalBiasPercent(f4);
                }
            }
            else {
                n0.f f3 = (n0.f)sparseArray0.get(v8);
                if(f3 != null) {
                    f0.connectCircularConstraint(f3, e0.circleAngle, e0.circleRadius);
                }
            }
            if(z) {
                int v16 = e0.editorAbsoluteX;
                if(v16 != -1 || e0.editorAbsoluteY != -1) {
                    f0.setOrigin(v16, e0.editorAbsoluteY);
                }
            }
            if(e0.mHorizontalDimensionFixed) {
                f0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                f0.setWidth(e0.width);
                if(e0.width == -2) {
                    f0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
            else if(e0.width == -1) {
                if(e0.constrainedWidth) {
                    f0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                }
                else {
                    f0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                d d0 = f0.getAnchor(ConstraintAnchor.Type.LEFT);
                d0.mMargin = e0.leftMargin;
                d d1 = f0.getAnchor(ConstraintAnchor.Type.RIGHT);
                d1.mMargin = e0.rightMargin;
            }
            else {
                f0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                f0.setWidth(0);
            }
            if(e0.mVerticalDimensionFixed) {
                f0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                f0.setHeight(e0.height);
                if(e0.height == -2) {
                    f0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
            else if(e0.height == -1) {
                if(e0.constrainedHeight) {
                    f0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                }
                else {
                    f0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                d d2 = f0.getAnchor(ConstraintAnchor.Type.TOP);
                d2.mMargin = e0.topMargin;
                d d3 = f0.getAnchor(ConstraintAnchor.Type.BOTTOM);
                d3.mMargin = e0.bottomMargin;
            }
            else {
                f0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                f0.setHeight(0);
            }
            f0.setDimensionRatio(e0.dimensionRatio);
            f0.setHorizontalWeight(e0.horizontalWeight);
            f0.setVerticalWeight(e0.verticalWeight);
            f0.setHorizontalChainStyle(e0.horizontalChainStyle);
            f0.setVerticalChainStyle(e0.verticalChainStyle);
            f0.setWrapBehaviorInParent(e0.wrapBehaviorInParent);
            f0.setHorizontalMatchStyle(e0.matchConstraintDefaultWidth, e0.matchConstraintMinWidth, e0.matchConstraintMaxWidth, e0.matchConstraintPercentWidth);
            f0.setVerticalMatchStyle(e0.matchConstraintDefaultHeight, e0.matchConstraintMinHeight, e0.matchConstraintMaxHeight, e0.matchConstraintPercentHeight);
        }
    }

    public final void b(n0.f f0, e e0, SparseArray sparseArray0, int v, ConstraintAnchor.Type constraintAnchor$Type0) {
        View view0 = (View)this.mChildrenByIds.get(v);
        n0.f f1 = (n0.f)sparseArray0.get(v);
        if(f1 != null && view0 != null && view0.getLayoutParams() instanceof e) {
            e0.mNeedsBaseline = true;
            ConstraintAnchor.Type constraintAnchor$Type1 = ConstraintAnchor.Type.BASELINE;
            if(constraintAnchor$Type0 == constraintAnchor$Type1) {
                e e1 = (e)view0.getLayoutParams();
                e1.mNeedsBaseline = true;
                e1.mWidget.setHasBaseline(true);
            }
            f0.getAnchor(constraintAnchor$Type1).connect(f1.getAnchor(constraintAnchor$Type0), e0.baselineMargin, e0.goneBaselineMargin, true);
            f0.setHasBaseline(true);
            f0.getAnchor(ConstraintAnchor.Type.TOP).reset();
            f0.getAnchor(ConstraintAnchor.Type.BOTTOM).reset();
        }
    }

    @Override  // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof e;
    }

    @Override  // android.view.ViewGroup
    public void dispatchDraw(Canvas canvas0) {
        ArrayList arrayList0 = this.mConstraintHelpers;
        if(arrayList0 != null) {
            int v = arrayList0.size();
            if(v > 0) {
                for(int v1 = 0; v1 < v; ++v1) {
                    ((b)this.mConstraintHelpers.get(v1)).updatePreDraw(this);
                }
            }
        }
        super.dispatchDraw(canvas0);
        if(this.isInEditMode()) {
            float f = (float)this.getWidth();
            float f1 = (float)this.getHeight();
            int v2 = this.getChildCount();
            for(int v3 = 0; v3 < v2; ++v3) {
                View view0 = this.getChildAt(v3);
                if(view0.getVisibility() != 8) {
                    Object object0 = view0.getTag();
                    if(object0 != null && object0 instanceof String) {
                        String[] arr_s = ((String)object0).split(",");
                        if(arr_s.length == 4) {
                            int v4 = Integer.parseInt(arr_s[0]);
                            int v5 = Integer.parseInt(arr_s[1]);
                            int v6 = Integer.parseInt(arr_s[2]);
                            int v7 = (int)(((float)v4) / 1080.0f * f);
                            int v8 = (int)(((float)v5) / 1920.0f * f1);
                            int v9 = (int)(((float)Integer.parseInt(arr_s[3])) / 1920.0f * f1);
                            Paint paint0 = new Paint();
                            paint0.setColor(0xFFFF0000);
                            float f2 = (float)(v7 + ((int)(((float)v6) / 1080.0f * f)));
                            canvas0.drawLine(((float)v7), ((float)v8), f2, ((float)v8), paint0);
                            float f3 = (float)(v8 + v9);
                            canvas0.drawLine(f2, ((float)v8), f2, f3, paint0);
                            canvas0.drawLine(f2, f3, ((float)v7), f3, paint0);
                            canvas0.drawLine(((float)v7), f3, ((float)v7), ((float)v8), paint0);
                            paint0.setColor(0xFF00FF00);
                            canvas0.drawLine(((float)v7), ((float)v8), f2, f3, paint0);
                            canvas0.drawLine(((float)v7), f3, f2, ((float)v8), paint0);
                        }
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int v, int v1) {
        if(this.mModifiers == null) {
            return false;
        }
        View.MeasureSpec.getSize(v);
        View.MeasureSpec.getSize(v1);
        for(Object object0: this.mModifiers) {
            com.google.common.base.z.y(object0);
            Iterator iterator1 = this.mLayoutWidget.getChildren().iterator();
            if(iterator1.hasNext()) {
                Object object1 = iterator1.next();
                View view0 = (View)((n0.f)object1).getCompanionWidget();
                view0.getId();
                e e0 = (e)view0.getLayoutParams();
                throw null;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public void fillMetrics(h h0) {
        this.mMetrics = h0;
        this.mLayoutWidget.fillMetrics(h0);
    }

    @Override  // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return this.generateDefaultLayoutParams();
    }

    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new e(viewGroup$LayoutParams0);
    }

    public e generateLayoutParams(AttributeSet attributeSet0) {
        return new e(this.getContext(), attributeSet0);
    }

    // 去混淆评级： 低(20)
    public Object getDesignInformation(int v, Object object0) {
        return v != 0 || !(object0 instanceof String) || (this.mDesignIds == null || !this.mDesignIds.containsKey(((String)object0))) ? null : this.mDesignIds.get(((String)object0));
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.getOptimizationLevel();
    }

    private int getPaddingWidth() {
        int v = Math.max(0, this.getPaddingLeft());
        int v1 = Math.max(0, this.getPaddingRight()) + v;
        int v2 = Math.max(0, this.getPaddingStart());
        int v3 = Math.max(0, this.getPaddingEnd()) + v2;
        return v3 <= 0 ? v1 : v3;
    }

    public String getSceneString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.mLayoutWidget.stringId == null) {
            int v = this.getId();
            this.mLayoutWidget.stringId = v == -1 ? "parent" : this.getContext().getResources().getResourceEntryName(v);
        }
        if(this.mLayoutWidget.getDebugName() == null) {
            this.mLayoutWidget.setDebugName(this.mLayoutWidget.stringId);
            Log.v("ConstraintLayout", " setDebugName " + this.mLayoutWidget.getDebugName());
        }
        for(Object object0: this.mLayoutWidget.getChildren()) {
            n0.f f0 = (n0.f)object0;
            View view0 = (View)f0.getCompanionWidget();
            if(view0 != null) {
                if(f0.stringId == null) {
                    int v1 = view0.getId();
                    if(v1 != -1) {
                        f0.stringId = this.getContext().getResources().getResourceEntryName(v1);
                    }
                }
                if(f0.getDebugName() == null) {
                    f0.setDebugName(f0.stringId);
                    Log.v("ConstraintLayout", " setDebugName " + f0.getDebugName());
                }
            }
        }
        this.mLayoutWidget.getSceneString(stringBuilder0);
        return stringBuilder0.toString();
    }

    public static z getSharedValues() {
        if(ConstraintLayout.sSharedValues == null) {
            ConstraintLayout.sSharedValues = new z();
        }
        return ConstraintLayout.sSharedValues;
    }

    public View getViewById(int v) {
        return (View)this.mChildrenByIds.get(v);
    }

    public final n0.f getViewWidget(View view0) {
        if(view0 == this) {
            return this.mLayoutWidget;
        }
        if(view0 != null) {
            if(view0.getLayoutParams() instanceof e) {
                return ((e)view0.getLayoutParams()).mWidget;
            }
            view0.setLayoutParams(this.generateLayoutParams(view0.getLayoutParams()));
            return view0.getLayoutParams() instanceof e ? ((e)view0.getLayoutParams()).mWidget : null;
        }
        return null;
    }

    public boolean isRtl() {
        return (this.getContext().getApplicationInfo().flags & 0x400000) != 0 && 1 == this.getLayoutDirection();
    }

    public void loadLayoutDescription(int v) {
        if(v != 0) {
            try {
                this.mConstraintLayoutSpec = new j(this.getContext(), this, v);
            }
            catch(Resources.NotFoundException unused_ex) {
                this.mConstraintLayoutSpec = null;
            }
            return;
        }
        this.mConstraintLayoutSpec = null;
    }

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        h h0 = this.mMetrics;
        if(h0 != null) {
            ++h0.mNumberOfLayouts;
        }
        int v4 = this.getChildCount();
        boolean z1 = this.isInEditMode();
        for(int v6 = 0; v6 < v4; ++v6) {
            View view0 = this.getChildAt(v6);
            e e0 = (e)view0.getLayoutParams();
            n0.f f0 = e0.mWidget;
            if((view0.getVisibility() != 8 || e0.mIsGuideline || e0.mIsHelper || e0.mIsVirtualGroup || z1) && !e0.mIsInPlaceholder) {
                int v7 = f0.getX();
                int v8 = f0.getY();
                int v9 = f0.getWidth() + v7;
                int v10 = f0.getHeight() + v8;
                view0.layout(v7, v8, v9, v10);
                if(view0 instanceof v) {
                    View view1 = ((v)view0).getContent();
                    if(view1 != null) {
                        view1.setVisibility(0);
                        view1.layout(v7, v8, v9, v10);
                    }
                }
            }
        }
        int v11 = this.mConstraintHelpers.size();
        if(v11 > 0) {
            for(int v5 = 0; v5 < v11; ++v5) {
                ((b)this.mConstraintHelpers.get(v5)).updatePostLayout(this);
            }
        }
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        n0.f f1;
        long v2;
        if(this.mMetrics == null) {
            v2 = 0L;
        }
        else {
            v2 = System.nanoTime();
            h h0 = this.mMetrics;
            h0.mChildCount = (long)this.getChildCount();
            ++this.mMetrics.mMeasureCalls;
        }
        int v3 = this.mDirtyHierarchy | this.dynamicUpdateConstraints(v, v1);
        this.mDirtyHierarchy = v3;
        if(v3 == 0) {
            int v5 = this.getChildCount();
            for(int v6 = 0; v6 < v5; ++v6) {
                if(this.getChildAt(v6).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = v;
        this.mOnMeasureHeightMeasureSpec = v1;
        this.mLayoutWidget.setRtl(this.isRtl());
        if(this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int v7 = this.getChildCount();
            for(int v8 = 0; true; ++v8) {
                boolean z = false;
                if(v8 >= v7) {
                    break;
                }
                if(this.getChildAt(v8).isLayoutRequested()) {
                    z = true;
                    break;
                }
            }
            if(z) {
                boolean z1 = this.isInEditMode();
                int v9 = this.getChildCount();
                for(int v10 = 0; v10 < v9; ++v10) {
                    n0.f f0 = this.getViewWidget(this.getChildAt(v10));
                    if(f0 != null) {
                        f0.reset();
                    }
                }
                if(z1) {
                    for(int v11 = 0; v11 < v9; ++v11) {
                        View view0 = this.getChildAt(v11);
                        try {
                            String s = this.getResources().getResourceName(view0.getId());
                            this.setDesignInformation(0, s, view0.getId());
                            int v12 = s.indexOf(0x2F);
                            if(v12 != -1) {
                                s = s.substring(v12 + 1);
                            }
                            int v13 = view0.getId();
                            if(v13 == 0) {
                                f1 = this.mLayoutWidget;
                            }
                            else {
                                View view1 = (View)this.mChildrenByIds.get(v13);
                                if(view1 == null) {
                                    view1 = this.findViewById(v13);
                                    if(view1 != null && view1 != this && view1.getParent() == this) {
                                        this.onViewAdded(view1);
                                    }
                                }
                                if(view1 == this) {
                                    f1 = this.mLayoutWidget;
                                }
                                else {
                                    f1 = view1 == null ? null : ((e)view1.getLayoutParams()).mWidget;
                                }
                            }
                            f1.setDebugName(s);
                        }
                        catch(Resources.NotFoundException unused_ex) {
                        }
                    }
                }
                if(this.mConstraintSetId != -1) {
                    for(int v14 = 0; v14 < v9; ++v14) {
                        View view2 = this.getChildAt(v14);
                        if(view2.getId() == this.mConstraintSetId && view2 instanceof t) {
                            this.mConstraintSet = ((t)view2).getConstraintSet();
                        }
                    }
                }
                r r0 = this.mConstraintSet;
                if(r0 != null) {
                    r0.b(this, true);
                }
                this.mLayoutWidget.removeAllChildren();
                int v15 = this.mConstraintHelpers.size();
                if(v15 > 0) {
                    for(int v16 = 0; v16 < v15; ++v16) {
                        ((b)this.mConstraintHelpers.get(v16)).updatePreLayout(this);
                    }
                }
                for(int v17 = 0; v17 < v9; ++v17) {
                    View view3 = this.getChildAt(v17);
                    if(view3 instanceof v) {
                        ((v)view3).updatePreLayout(this);
                    }
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(this.getId(), this.mLayoutWidget);
                for(int v18 = 0; v18 < v9; ++v18) {
                    View view4 = this.getChildAt(v18);
                    n0.f f2 = this.getViewWidget(view4);
                    this.mTempMapIdToWidget.put(view4.getId(), f2);
                }
                for(int v4 = 0; v4 < v9; ++v4) {
                    View view5 = this.getChildAt(v4);
                    n0.f f3 = this.getViewWidget(view5);
                    if(f3 != null) {
                        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view5.getLayoutParams();
                        this.mLayoutWidget.add(f3);
                        this.applyConstraintsFromLayoutParams(z1, view5, f3, ((e)viewGroup$LayoutParams0), this.mTempMapIdToWidget);
                    }
                }
            }
            if(z) {
                this.mLayoutWidget.updateHierarchy();
            }
        }
        this.mLayoutWidget.fillMetrics(this.mMetrics);
        this.resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, v, v1);
        this.resolveMeasuredDimension(v, v1, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
        h h1 = this.mMetrics;
        if(h1 != null) {
            h1.mMeasureDuration = System.nanoTime() - v2 + h1.mMeasureDuration;
        }
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
        super.onViewAdded(view0);
        if(view0 instanceof Guideline && !(this.getViewWidget(view0) instanceof k)) {
            e e0 = (e)view0.getLayoutParams();
            k k0 = new k();
            e0.mWidget = k0;
            e0.mIsGuideline = true;
            k0.setOrientation(e0.orientation);
        }
        if(view0 instanceof b) {
            ((b)view0).validateParams();
            ((e)view0.getLayoutParams()).mIsHelper = true;
            if(!this.mConstraintHelpers.contains(((b)view0))) {
                this.mConstraintHelpers.add(((b)view0));
            }
        }
        this.mChildrenByIds.put(view0.getId(), view0);
        this.mDirtyHierarchy = true;
    }

    @Override  // android.view.ViewGroup
    public void onViewRemoved(View view0) {
        super.onViewRemoved(view0);
        this.mChildrenByIds.remove(view0.getId());
        n0.f f0 = this.getViewWidget(view0);
        this.mLayoutWidget.remove(f0);
        this.mConstraintHelpers.remove(view0);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int v) {
        this.mConstraintLayoutSpec = new j(this.getContext(), this, v);
    }

    public void removeValueModifier(androidx.constraintlayout.widget.g g0) {
        if(g0 == null) {
            return;
        }
        this.mModifiers.remove(g0);
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int v, int v1, int v2, int v3, boolean z, boolean z1) {
        int v4 = v3 + this.mMeasurer.e;
        int v5 = View.resolveSizeAndState(v2 + this.mMeasurer.d, v, 0);
        int v6 = View.resolveSizeAndState(v4, v1, 0);
        int v7 = Math.min(this.mMaxWidth, v5 & 0xFFFFFF);
        int v8 = Math.min(this.mMaxHeight, v6 & 0xFFFFFF);
        if(z) {
            v7 |= 0x1000000;
        }
        if(z1) {
            v8 |= 0x1000000;
        }
        this.setMeasuredDimension(v7, v8);
        this.mLastMeasureWidth = v7;
        this.mLastMeasureHeight = v8;
    }

    public void resolveSystem(g g0, int v, int v1, int v2) {
        int v13;
        int v3 = View.MeasureSpec.getMode(v1);
        int v4 = View.MeasureSpec.getSize(v1);
        int v5 = View.MeasureSpec.getMode(v2);
        int v6 = View.MeasureSpec.getSize(v2);
        int v7 = Math.max(0, this.getPaddingTop());
        int v8 = Math.max(0, this.getPaddingBottom());
        int v9 = v7 + v8;
        int v10 = this.getPaddingWidth();
        this.mMeasurer.captureLayoutInfo(v1, v2, v7, v8, v10, v9);
        int v11 = Math.max(0, this.getPaddingStart());
        int v12 = Math.max(0, this.getPaddingEnd());
        if(v11 > 0 || v12 > 0) {
            v13 = this.isRtl() ? v12 : v11;
        }
        else {
            v13 = Math.max(0, this.getPaddingLeft());
        }
        int v14 = v4 - v10;
        int v15 = v6 - v9;
        this.setSelfDimensionBehaviour(g0, v3, v14, v5, v15);
        g0.measure(v, v3, v14, v5, v15, this.mLastMeasureWidth, this.mLastMeasureHeight, v13, v7);
    }

    public void setConstraintSet(r r0) {
        this.mConstraintSet = r0;
    }

    public void setDesignInformation(int v, Object object0, Object object1) {
        if(v == 0 && object0 instanceof String && object1 instanceof Integer) {
            if(this.mDesignIds == null) {
                this.mDesignIds = new HashMap();
            }
            String s = (String)object0;
            int v1 = s.indexOf("/");
            if(v1 != -1) {
                s = s.substring(v1 + 1);
            }
            ((Integer)object1).intValue();
            this.mDesignIds.put(s, ((Integer)object1));
        }
    }

    @Override  // android.view.View
    public void setId(int v) {
        this.mChildrenByIds.remove(this.getId());
        super.setId(v);
        this.mChildrenByIds.put(this.getId(), this);
    }

    public void setMaxHeight(int v) {
        if(v == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = v;
        this.requestLayout();
    }

    public void setMaxWidth(int v) {
        if(v == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = v;
        this.requestLayout();
    }

    public void setMinHeight(int v) {
        if(v == this.mMinHeight) {
            return;
        }
        this.mMinHeight = v;
        this.requestLayout();
    }

    public void setMinWidth(int v) {
        if(v == this.mMinWidth) {
            return;
        }
        this.mMinWidth = v;
        this.requestLayout();
    }

    public void setOnConstraintsChanged(u u0) {
        j j0 = this.mConstraintLayoutSpec;
        if(j0 != null) {
            j0.setOnConstraintsChanged(u0);
        }
    }

    public void setOptimizationLevel(int v) {
        this.mOptimizationLevel = v;
        this.mLayoutWidget.setOptimizationLevel(v);
    }

    public void setSelfDimensionBehaviour(g g0, int v, int v1, int v2, int v3) {
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1;
        int v4 = this.mMeasurer.e;
        int v5 = this.mMeasurer.d;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.FIXED;
        int v6 = this.getChildCount();
        switch(v) {
            case 0x80000000: {
                constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(v6 == 0) {
                    v1 = Math.max(0, this.mMinWidth);
                }
                break;
            }
            case 0: {
                constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                v1 = v6 == 0 ? Math.max(0, this.mMinWidth) : 0;
                break;
            }
            case 0x40000000: {
                v1 = Math.min(this.mMaxWidth - v5, v1);
                constraintWidget$DimensionBehaviour1 = constraintWidget$DimensionBehaviour0;
                break;
            }
            default: {
                constraintWidget$DimensionBehaviour1 = constraintWidget$DimensionBehaviour0;
                v1 = 0;
            }
        }
        switch(v2) {
            case 0x80000000: {
                constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(v6 == 0) {
                    v3 = Math.max(0, this.mMinHeight);
                }
                break;
            }
            case 0: {
                constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                v3 = v6 == 0 ? Math.max(0, this.mMinHeight) : 0;
                break;
            }
            case 0x40000000: {
                v3 = Math.min(this.mMaxHeight - v4, v3);
                break;
            }
            default: {
                v3 = 0;
            }
        }
        if(v1 != g0.getWidth() || v3 != g0.getHeight()) {
            g0.invalidateMeasures();
        }
        g0.setX(0);
        g0.setY(0);
        g0.setMaxWidth(this.mMaxWidth - v5);
        g0.setMaxHeight(this.mMaxHeight - v4);
        g0.setMinWidth(0);
        g0.setMinHeight(0);
        g0.setHorizontalDimensionBehaviour(constraintWidget$DimensionBehaviour1);
        g0.setWidth(v1);
        g0.setVerticalDimensionBehaviour(constraintWidget$DimensionBehaviour0);
        g0.setHeight(v3);
        g0.setMinWidth(this.mMinWidth - v5);
        g0.setMinHeight(this.mMinHeight - v4);
    }

    public void setState(int v, int v1, int v2) {
        j j0 = this.mConstraintLayoutSpec;
        if(j0 != null) {
            j0.updateConstraints(v, ((float)v1), ((float)v2));
        }
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}

