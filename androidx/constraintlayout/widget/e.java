package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import n0.f;
import n0.k;

public class e extends ViewGroup.MarginLayoutParams {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int CIRCLE = 8;
    public static final int END = 7;
    public static final int GONE_UNSET = 0x80000000;
    public static final int HORIZONTAL = 0;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public int baselineMargin;
    public int baselineToBaseline;
    public int baselineToBottom;
    public int baselineToTop;
    public int bottomToBottom;
    public int bottomToTop;
    public float circleAngle;
    public int circleConstraint;
    public int circleRadius;
    public boolean constrainedHeight;
    public boolean constrainedWidth;
    public String constraintTag;
    public String dimensionRatio;
    public int editorAbsoluteX;
    public int editorAbsoluteY;
    public int endToEnd;
    public int endToStart;
    public int goneBaselineMargin;
    public int goneBottomMargin;
    public int goneEndMargin;
    public int goneLeftMargin;
    public int goneRightMargin;
    public int goneStartMargin;
    public int goneTopMargin;
    public int guideBegin;
    public int guideEnd;
    public float guidePercent;
    public boolean guidelineUseRtl;
    public boolean helped;
    public float horizontalBias;
    public int horizontalChainStyle;
    public float horizontalWeight;
    public int leftToLeft;
    public int leftToRight;
    int mDimensionRatioSide;
    float mDimensionRatioValue;
    boolean mHeightSet;
    boolean mHorizontalDimensionFixed;
    boolean mIsGuideline;
    boolean mIsHelper;
    boolean mIsInPlaceholder;
    boolean mIsVirtualGroup;
    boolean mNeedsBaseline;
    int mResolveGoneLeftMargin;
    int mResolveGoneRightMargin;
    int mResolvedGuideBegin;
    int mResolvedGuideEnd;
    float mResolvedGuidePercent;
    float mResolvedHorizontalBias;
    int mResolvedLeftToLeft;
    int mResolvedLeftToRight;
    int mResolvedRightToLeft;
    int mResolvedRightToRight;
    boolean mVerticalDimensionFixed;
    f mWidget;
    boolean mWidthSet;
    public int matchConstraintDefaultHeight;
    public int matchConstraintDefaultWidth;
    public int matchConstraintMaxHeight;
    public int matchConstraintMaxWidth;
    public int matchConstraintMinHeight;
    public int matchConstraintMinWidth;
    public float matchConstraintPercentHeight;
    public float matchConstraintPercentWidth;
    public int orientation;
    public int rightToLeft;
    public int rightToRight;
    public int startToEnd;
    public int startToStart;
    public int topToBottom;
    public int topToTop;
    public float verticalBias;
    public int verticalChainStyle;
    public float verticalWeight;
    public int wrapBehaviorInParent;

    public e(int v, int v1) {
        super(v, v1);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = 0x80000000;
        this.goneTopMargin = 0x80000000;
        this.goneRightMargin = 0x80000000;
        this.goneBottomMargin = 0x80000000;
        this.goneStartMargin = 0x80000000;
        this.goneEndMargin = 0x80000000;
        this.goneBaselineMargin = 0x80000000;
        this.baselineMargin = 0;
        this.mWidthSet = true;
        this.mHeightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.mDimensionRatioValue = 0.0f;
        this.mDimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.mHorizontalDimensionFixed = true;
        this.mVerticalDimensionFixed = true;
        this.mNeedsBaseline = false;
        this.mIsGuideline = false;
        this.mIsHelper = false;
        this.mIsInPlaceholder = false;
        this.mIsVirtualGroup = false;
        this.mResolvedLeftToLeft = -1;
        this.mResolvedLeftToRight = -1;
        this.mResolvedRightToLeft = -1;
        this.mResolvedRightToRight = -1;
        this.mResolveGoneLeftMargin = 0x80000000;
        this.mResolveGoneRightMargin = 0x80000000;
        this.mResolvedHorizontalBias = 0.5f;
        this.mWidget = new f();
        this.helped = false;
    }

    public e(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = 0x80000000;
        this.goneTopMargin = 0x80000000;
        this.goneRightMargin = 0x80000000;
        this.goneBottomMargin = 0x80000000;
        this.goneStartMargin = 0x80000000;
        this.goneEndMargin = 0x80000000;
        this.goneBaselineMargin = 0x80000000;
        this.baselineMargin = 0;
        this.mWidthSet = true;
        this.mHeightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.mDimensionRatioValue = 0.0f;
        this.mDimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.mHorizontalDimensionFixed = true;
        this.mVerticalDimensionFixed = true;
        this.mNeedsBaseline = false;
        this.mIsGuideline = false;
        this.mIsHelper = false;
        this.mIsInPlaceholder = false;
        this.mIsVirtualGroup = false;
        this.mResolvedLeftToLeft = -1;
        this.mResolvedLeftToRight = -1;
        this.mResolvedRightToLeft = -1;
        this.mResolvedRightToRight = -1;
        this.mResolveGoneLeftMargin = 0x80000000;
        this.mResolveGoneRightMargin = 0x80000000;
        this.mResolvedHorizontalBias = 0.5f;
        this.mWidget = new f();
        this.helped = false;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.ConstraintLayout_Layout);
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            switch(d.sMap.get(v2)) {
                case 1: {
                    this.orientation = typedArray0.getInt(v2, this.orientation);
                    break;
                }
                case 2: {
                    int v3 = typedArray0.getResourceId(v2, this.circleConstraint);
                    this.circleConstraint = v3;
                    if(v3 == -1) {
                        this.circleConstraint = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 3: {
                    this.circleRadius = typedArray0.getDimensionPixelSize(v2, this.circleRadius);
                    break;
                }
                case 4: {
                    float f = typedArray0.getFloat(v2, this.circleAngle) % 360.0f;
                    this.circleAngle = f;
                    if(f < 0.0f) {
                        this.circleAngle = (360.0f - f) % 360.0f;
                    }
                    break;
                }
                case 5: {
                    this.guideBegin = typedArray0.getDimensionPixelOffset(v2, this.guideBegin);
                    break;
                }
                case 6: {
                    this.guideEnd = typedArray0.getDimensionPixelOffset(v2, this.guideEnd);
                    break;
                }
                case 7: {
                    this.guidePercent = typedArray0.getFloat(v2, this.guidePercent);
                    break;
                }
                case 8: {
                    int v4 = typedArray0.getResourceId(v2, this.leftToLeft);
                    this.leftToLeft = v4;
                    if(v4 == -1) {
                        this.leftToLeft = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 9: {
                    int v5 = typedArray0.getResourceId(v2, this.leftToRight);
                    this.leftToRight = v5;
                    if(v5 == -1) {
                        this.leftToRight = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 10: {
                    int v6 = typedArray0.getResourceId(v2, this.rightToLeft);
                    this.rightToLeft = v6;
                    if(v6 == -1) {
                        this.rightToLeft = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 11: {
                    int v7 = typedArray0.getResourceId(v2, this.rightToRight);
                    this.rightToRight = v7;
                    if(v7 == -1) {
                        this.rightToRight = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 12: {
                    int v8 = typedArray0.getResourceId(v2, this.topToTop);
                    this.topToTop = v8;
                    if(v8 == -1) {
                        this.topToTop = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 13: {
                    int v9 = typedArray0.getResourceId(v2, this.topToBottom);
                    this.topToBottom = v9;
                    if(v9 == -1) {
                        this.topToBottom = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 14: {
                    int v10 = typedArray0.getResourceId(v2, this.bottomToTop);
                    this.bottomToTop = v10;
                    if(v10 == -1) {
                        this.bottomToTop = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 15: {
                    int v11 = typedArray0.getResourceId(v2, this.bottomToBottom);
                    this.bottomToBottom = v11;
                    if(v11 == -1) {
                        this.bottomToBottom = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 16: {
                    int v12 = typedArray0.getResourceId(v2, this.baselineToBaseline);
                    this.baselineToBaseline = v12;
                    if(v12 == -1) {
                        this.baselineToBaseline = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 17: {
                    int v13 = typedArray0.getResourceId(v2, this.startToEnd);
                    this.startToEnd = v13;
                    if(v13 == -1) {
                        this.startToEnd = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 18: {
                    int v14 = typedArray0.getResourceId(v2, this.startToStart);
                    this.startToStart = v14;
                    if(v14 == -1) {
                        this.startToStart = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 19: {
                    int v15 = typedArray0.getResourceId(v2, this.endToStart);
                    this.endToStart = v15;
                    if(v15 == -1) {
                        this.endToStart = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 20: {
                    int v16 = typedArray0.getResourceId(v2, this.endToEnd);
                    this.endToEnd = v16;
                    if(v16 == -1) {
                        this.endToEnd = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 21: {
                    this.goneLeftMargin = typedArray0.getDimensionPixelSize(v2, this.goneLeftMargin);
                    break;
                }
                case 22: {
                    this.goneTopMargin = typedArray0.getDimensionPixelSize(v2, this.goneTopMargin);
                    break;
                }
                case 23: {
                    this.goneRightMargin = typedArray0.getDimensionPixelSize(v2, this.goneRightMargin);
                    break;
                }
                case 24: {
                    this.goneBottomMargin = typedArray0.getDimensionPixelSize(v2, this.goneBottomMargin);
                    break;
                }
                case 25: {
                    this.goneStartMargin = typedArray0.getDimensionPixelSize(v2, this.goneStartMargin);
                    break;
                }
                case 26: {
                    this.goneEndMargin = typedArray0.getDimensionPixelSize(v2, this.goneEndMargin);
                    break;
                }
                case 27: {
                    this.constrainedWidth = typedArray0.getBoolean(v2, this.constrainedWidth);
                    break;
                }
                case 28: {
                    this.constrainedHeight = typedArray0.getBoolean(v2, this.constrainedHeight);
                    break;
                }
                case 29: {
                    this.horizontalBias = typedArray0.getFloat(v2, this.horizontalBias);
                    break;
                }
                case 30: {
                    this.verticalBias = typedArray0.getFloat(v2, this.verticalBias);
                    break;
                }
                case 0x1F: {
                    int v17 = typedArray0.getInt(v2, 0);
                    this.matchConstraintDefaultWidth = v17;
                    if(v17 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                }
                case 0x20: {
                    int v18 = typedArray0.getInt(v2, 0);
                    this.matchConstraintDefaultHeight = v18;
                    if(v18 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                }
                case 33: {
                    try {
                        this.matchConstraintMinWidth = typedArray0.getDimensionPixelSize(v2, this.matchConstraintMinWidth);
                    }
                    catch(Exception unused_ex) {
                        if(typedArray0.getInt(v2, this.matchConstraintMinWidth) == -2) {
                            this.matchConstraintMinWidth = -2;
                        }
                    }
                    break;
                }
                case 34: {
                    try {
                        this.matchConstraintMaxWidth = typedArray0.getDimensionPixelSize(v2, this.matchConstraintMaxWidth);
                    }
                    catch(Exception unused_ex) {
                        if(typedArray0.getInt(v2, this.matchConstraintMaxWidth) == -2) {
                            this.matchConstraintMaxWidth = -2;
                        }
                    }
                    break;
                }
                case 35: {
                    this.matchConstraintPercentWidth = Math.max(0.0f, typedArray0.getFloat(v2, this.matchConstraintPercentWidth));
                    this.matchConstraintDefaultWidth = 2;
                    break;
                }
                case 36: {
                    try {
                        this.matchConstraintMinHeight = typedArray0.getDimensionPixelSize(v2, this.matchConstraintMinHeight);
                    }
                    catch(Exception unused_ex) {
                        if(typedArray0.getInt(v2, this.matchConstraintMinHeight) == -2) {
                            this.matchConstraintMinHeight = -2;
                        }
                    }
                    break;
                }
                case 37: {
                    try {
                        this.matchConstraintMaxHeight = typedArray0.getDimensionPixelSize(v2, this.matchConstraintMaxHeight);
                    }
                    catch(Exception unused_ex) {
                        if(typedArray0.getInt(v2, this.matchConstraintMaxHeight) == -2) {
                            this.matchConstraintMaxHeight = -2;
                        }
                    }
                    break;
                }
                case 38: {
                    this.matchConstraintPercentHeight = Math.max(0.0f, typedArray0.getFloat(v2, this.matchConstraintPercentHeight));
                    this.matchConstraintDefaultHeight = 2;
                    break;
                }
                case 44: {
                    r.i(this, typedArray0.getString(v2));
                    break;
                }
                case 45: {
                    this.horizontalWeight = typedArray0.getFloat(v2, this.horizontalWeight);
                    break;
                }
                case 46: {
                    this.verticalWeight = typedArray0.getFloat(v2, this.verticalWeight);
                    break;
                }
                case 0x2F: {
                    this.horizontalChainStyle = typedArray0.getInt(v2, 0);
                    break;
                }
                case 0x30: {
                    this.verticalChainStyle = typedArray0.getInt(v2, 0);
                    break;
                }
                case 49: {
                    this.editorAbsoluteX = typedArray0.getDimensionPixelOffset(v2, this.editorAbsoluteX);
                    break;
                }
                case 50: {
                    this.editorAbsoluteY = typedArray0.getDimensionPixelOffset(v2, this.editorAbsoluteY);
                    break;
                }
                case 51: {
                    this.constraintTag = typedArray0.getString(v2);
                    break;
                }
                case 52: {
                    int v19 = typedArray0.getResourceId(v2, this.baselineToTop);
                    this.baselineToTop = v19;
                    if(v19 == -1) {
                        this.baselineToTop = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 53: {
                    int v20 = typedArray0.getResourceId(v2, this.baselineToBottom);
                    this.baselineToBottom = v20;
                    if(v20 == -1) {
                        this.baselineToBottom = typedArray0.getInt(v2, -1);
                    }
                    break;
                }
                case 54: {
                    this.baselineMargin = typedArray0.getDimensionPixelSize(v2, this.baselineMargin);
                    break;
                }
                case 55: {
                    this.goneBaselineMargin = typedArray0.getDimensionPixelSize(v2, this.goneBaselineMargin);
                    break;
                }
                case 0x40: {
                    r.h(this, typedArray0, v2, 0);
                    this.mWidthSet = true;
                    break;
                }
                case 65: {
                    r.h(this, typedArray0, v2, 1);
                    this.mHeightSet = true;
                    break;
                }
                case 66: {
                    this.wrapBehaviorInParent = typedArray0.getInt(v2, this.wrapBehaviorInParent);
                    break;
                }
                case 67: {
                    this.guidelineUseRtl = typedArray0.getBoolean(v2, this.guidelineUseRtl);
                }
            }
        }
        typedArray0.recycle();
        this.validate();
    }

    @SuppressLint({"ClassVerificationFailure"})
    public e(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.guideBegin = -1;
        this.guideEnd = -1;
        this.guidePercent = -1.0f;
        this.guidelineUseRtl = true;
        this.leftToLeft = -1;
        this.leftToRight = -1;
        this.rightToLeft = -1;
        this.rightToRight = -1;
        this.topToTop = -1;
        this.topToBottom = -1;
        this.bottomToTop = -1;
        this.bottomToBottom = -1;
        this.baselineToBaseline = -1;
        this.baselineToTop = -1;
        this.baselineToBottom = -1;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.goneLeftMargin = 0x80000000;
        this.goneTopMargin = 0x80000000;
        this.goneRightMargin = 0x80000000;
        this.goneBottomMargin = 0x80000000;
        this.goneStartMargin = 0x80000000;
        this.goneEndMargin = 0x80000000;
        this.goneBaselineMargin = 0x80000000;
        this.baselineMargin = 0;
        this.mWidthSet = true;
        this.mHeightSet = true;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.mDimensionRatioValue = 0.0f;
        this.mDimensionRatioSide = 1;
        this.horizontalWeight = -1.0f;
        this.verticalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.matchConstraintDefaultWidth = 0;
        this.matchConstraintDefaultHeight = 0;
        this.matchConstraintMinWidth = 0;
        this.matchConstraintMinHeight = 0;
        this.matchConstraintMaxWidth = 0;
        this.matchConstraintMaxHeight = 0;
        this.matchConstraintPercentWidth = 1.0f;
        this.matchConstraintPercentHeight = 1.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.constraintTag = null;
        this.wrapBehaviorInParent = 0;
        this.mHorizontalDimensionFixed = true;
        this.mVerticalDimensionFixed = true;
        this.mNeedsBaseline = false;
        this.mIsGuideline = false;
        this.mIsHelper = false;
        this.mIsInPlaceholder = false;
        this.mIsVirtualGroup = false;
        this.mResolvedLeftToLeft = -1;
        this.mResolvedLeftToRight = -1;
        this.mResolvedRightToLeft = -1;
        this.mResolvedRightToRight = -1;
        this.mResolveGoneLeftMargin = 0x80000000;
        this.mResolveGoneRightMargin = 0x80000000;
        this.mResolvedHorizontalBias = 0.5f;
        this.mWidget = new f();
        this.helped = false;
        if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
            this.leftMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin;
            this.rightMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin;
            this.topMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin;
            this.bottomMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
            this.setMarginStart(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).getMarginStart());
            this.setMarginEnd(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).getMarginEnd());
        }
        if(!(viewGroup$LayoutParams0 instanceof e)) {
            return;
        }
        e e0 = (e)viewGroup$LayoutParams0;
        this.guideBegin = e0.guideBegin;
        this.guideEnd = e0.guideEnd;
        this.guidePercent = e0.guidePercent;
        this.guidelineUseRtl = e0.guidelineUseRtl;
        this.leftToLeft = e0.leftToLeft;
        this.leftToRight = e0.leftToRight;
        this.rightToLeft = e0.rightToLeft;
        this.rightToRight = e0.rightToRight;
        this.topToTop = e0.topToTop;
        this.topToBottom = e0.topToBottom;
        this.bottomToTop = e0.bottomToTop;
        this.bottomToBottom = e0.bottomToBottom;
        this.baselineToBaseline = e0.baselineToBaseline;
        this.baselineToTop = e0.baselineToTop;
        this.baselineToBottom = e0.baselineToBottom;
        this.circleConstraint = e0.circleConstraint;
        this.circleRadius = e0.circleRadius;
        this.circleAngle = e0.circleAngle;
        this.startToEnd = e0.startToEnd;
        this.startToStart = e0.startToStart;
        this.endToStart = e0.endToStart;
        this.endToEnd = e0.endToEnd;
        this.goneLeftMargin = e0.goneLeftMargin;
        this.goneTopMargin = e0.goneTopMargin;
        this.goneRightMargin = e0.goneRightMargin;
        this.goneBottomMargin = e0.goneBottomMargin;
        this.goneStartMargin = e0.goneStartMargin;
        this.goneEndMargin = e0.goneEndMargin;
        this.goneBaselineMargin = e0.goneBaselineMargin;
        this.baselineMargin = e0.baselineMargin;
        this.horizontalBias = e0.horizontalBias;
        this.verticalBias = e0.verticalBias;
        this.dimensionRatio = e0.dimensionRatio;
        this.mDimensionRatioValue = e0.mDimensionRatioValue;
        this.mDimensionRatioSide = e0.mDimensionRatioSide;
        this.horizontalWeight = e0.horizontalWeight;
        this.verticalWeight = e0.verticalWeight;
        this.horizontalChainStyle = e0.horizontalChainStyle;
        this.verticalChainStyle = e0.verticalChainStyle;
        this.constrainedWidth = e0.constrainedWidth;
        this.constrainedHeight = e0.constrainedHeight;
        this.matchConstraintDefaultWidth = e0.matchConstraintDefaultWidth;
        this.matchConstraintDefaultHeight = e0.matchConstraintDefaultHeight;
        this.matchConstraintMinWidth = e0.matchConstraintMinWidth;
        this.matchConstraintMaxWidth = e0.matchConstraintMaxWidth;
        this.matchConstraintMinHeight = e0.matchConstraintMinHeight;
        this.matchConstraintMaxHeight = e0.matchConstraintMaxHeight;
        this.matchConstraintPercentWidth = e0.matchConstraintPercentWidth;
        this.matchConstraintPercentHeight = e0.matchConstraintPercentHeight;
        this.editorAbsoluteX = e0.editorAbsoluteX;
        this.editorAbsoluteY = e0.editorAbsoluteY;
        this.orientation = e0.orientation;
        this.mHorizontalDimensionFixed = e0.mHorizontalDimensionFixed;
        this.mVerticalDimensionFixed = e0.mVerticalDimensionFixed;
        this.mNeedsBaseline = e0.mNeedsBaseline;
        this.mIsGuideline = e0.mIsGuideline;
        this.mResolvedLeftToLeft = e0.mResolvedLeftToLeft;
        this.mResolvedLeftToRight = e0.mResolvedLeftToRight;
        this.mResolvedRightToLeft = e0.mResolvedRightToLeft;
        this.mResolvedRightToRight = e0.mResolvedRightToRight;
        this.mResolveGoneLeftMargin = e0.mResolveGoneLeftMargin;
        this.mResolveGoneRightMargin = e0.mResolveGoneRightMargin;
        this.mResolvedHorizontalBias = e0.mResolvedHorizontalBias;
        this.constraintTag = e0.constraintTag;
        this.wrapBehaviorInParent = e0.wrapBehaviorInParent;
        this.mWidget = e0.mWidget;
        this.mWidthSet = e0.mWidthSet;
        this.mHeightSet = e0.mHeightSet;
    }

    public String getConstraintTag() {
        return this.constraintTag;
    }

    public f getConstraintWidget() {
        return this.mWidget;
    }

    public void reset() {
        f f0 = this.mWidget;
        if(f0 != null) {
            f0.reset();
        }
    }

    @Override  // android.view.ViewGroup$MarginLayoutParams
    public void resolveLayoutDirection(int v) {
        int v1 = this.leftMargin;
        int v2 = this.rightMargin;
        super.resolveLayoutDirection(v);
        boolean z = false;
        boolean z1 = 1 == this.getLayoutDirection();
        this.mResolvedRightToLeft = -1;
        this.mResolvedRightToRight = -1;
        this.mResolvedLeftToLeft = -1;
        this.mResolvedLeftToRight = -1;
        this.mResolveGoneLeftMargin = this.goneLeftMargin;
        this.mResolveGoneRightMargin = this.goneRightMargin;
        float f = this.horizontalBias;
        this.mResolvedHorizontalBias = f;
        int v3 = this.guideBegin;
        this.mResolvedGuideBegin = v3;
        int v4 = this.guideEnd;
        this.mResolvedGuideEnd = v4;
        float f1 = this.guidePercent;
        this.mResolvedGuidePercent = f1;
        if(z1) {
            int v5 = this.startToEnd;
            if(v5 == -1) {
                int v6 = this.startToStart;
                if(v6 != -1) {
                    this.mResolvedRightToRight = v6;
                    z = true;
                }
            }
            else {
                this.mResolvedRightToLeft = v5;
                z = true;
            }
            int v7 = this.endToStart;
            if(v7 != -1) {
                this.mResolvedLeftToRight = v7;
                z = true;
            }
            int v8 = this.endToEnd;
            if(v8 != -1) {
                this.mResolvedLeftToLeft = v8;
                z = true;
            }
            int v9 = this.goneStartMargin;
            if(v9 != 0x80000000) {
                this.mResolveGoneRightMargin = v9;
            }
            int v10 = this.goneEndMargin;
            if(v10 != 0x80000000) {
                this.mResolveGoneLeftMargin = v10;
            }
            if(z) {
                this.mResolvedHorizontalBias = 1.0f - f;
            }
            if(this.mIsGuideline && this.orientation == 1 && this.guidelineUseRtl) {
                if(f1 != -1.0f) {
                    this.mResolvedGuidePercent = 1.0f - f1;
                    this.mResolvedGuideBegin = -1;
                    this.mResolvedGuideEnd = -1;
                }
                else if(v3 != -1) {
                    this.mResolvedGuideEnd = v3;
                    this.mResolvedGuideBegin = -1;
                    this.mResolvedGuidePercent = -1.0f;
                }
                else if(v4 != -1) {
                    this.mResolvedGuideBegin = v4;
                    this.mResolvedGuideEnd = -1;
                    this.mResolvedGuidePercent = -1.0f;
                }
            }
        }
        else {
            int v11 = this.startToEnd;
            if(v11 != -1) {
                this.mResolvedLeftToRight = v11;
            }
            int v12 = this.startToStart;
            if(v12 != -1) {
                this.mResolvedLeftToLeft = v12;
            }
            int v13 = this.endToStart;
            if(v13 != -1) {
                this.mResolvedRightToLeft = v13;
            }
            int v14 = this.endToEnd;
            if(v14 != -1) {
                this.mResolvedRightToRight = v14;
            }
            int v15 = this.goneStartMargin;
            if(v15 != 0x80000000) {
                this.mResolveGoneLeftMargin = v15;
            }
            int v16 = this.goneEndMargin;
            if(v16 != 0x80000000) {
                this.mResolveGoneRightMargin = v16;
            }
        }
        if(this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
            int v17 = this.rightToLeft;
            if(v17 == -1) {
                int v18 = this.rightToRight;
                if(v18 != -1) {
                    this.mResolvedRightToRight = v18;
                    if(this.rightMargin <= 0 && v2 > 0) {
                        this.rightMargin = v2;
                    }
                }
            }
            else {
                this.mResolvedRightToLeft = v17;
                if(this.rightMargin <= 0 && v2 > 0) {
                    this.rightMargin = v2;
                }
            }
            int v19 = this.leftToLeft;
            if(v19 == -1) {
                int v20 = this.leftToRight;
                if(v20 != -1) {
                    this.mResolvedLeftToRight = v20;
                    if(this.leftMargin <= 0 && v1 > 0) {
                        this.leftMargin = v1;
                    }
                }
            }
            else {
                this.mResolvedLeftToLeft = v19;
                if(this.leftMargin <= 0 && v1 > 0) {
                    this.leftMargin = v1;
                }
            }
        }
    }

    public void setWidgetDebugName(String s) {
        this.mWidget.setDebugName(s);
    }

    public void validate() {
        this.mIsGuideline = false;
        this.mHorizontalDimensionFixed = true;
        this.mVerticalDimensionFixed = true;
        int v = this.width;
        if(v == -2 && this.constrainedWidth) {
            this.mHorizontalDimensionFixed = false;
            if(this.matchConstraintDefaultWidth == 0) {
                this.matchConstraintDefaultWidth = 1;
            }
        }
        int v1 = this.height;
        if(v1 == -2 && this.constrainedHeight) {
            this.mVerticalDimensionFixed = false;
            if(this.matchConstraintDefaultHeight == 0) {
                this.matchConstraintDefaultHeight = 1;
            }
        }
        if(v == -1 || v == 0) {
            this.mHorizontalDimensionFixed = false;
            if(v == 0 && this.matchConstraintDefaultWidth == 1) {
                this.width = -2;
                this.constrainedWidth = true;
            }
        }
        if(v1 == -1 || v1 == 0) {
            this.mVerticalDimensionFixed = false;
            if(v1 == 0 && this.matchConstraintDefaultHeight == 1) {
                this.height = -2;
                this.constrainedHeight = true;
            }
        }
        if(this.guidePercent != -1.0f || this.guideBegin != -1 || this.guideEnd != -1) {
            this.mIsGuideline = true;
            this.mHorizontalDimensionFixed = true;
            this.mVerticalDimensionFixed = true;
            if(!(this.mWidget instanceof k)) {
                this.mWidget = new k();
            }
            ((k)this.mWidget).setOrientation(this.orientation);
        }
    }
}

