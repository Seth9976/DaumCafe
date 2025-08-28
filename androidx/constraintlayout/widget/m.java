package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.M;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public final class m {
    public static final int UNSET = -1;
    public static final int UNSET_GONE_MARGIN = 0x80000000;
    public static final SparseIntArray a;
    public int baselineMargin;
    public int baselineToBaseline;
    public int baselineToBottom;
    public int baselineToTop;
    public int bottomMargin;
    public int bottomToBottom;
    public int bottomToTop;
    public float circleAngle;
    public int circleConstraint;
    public int circleRadius;
    public boolean constrainedHeight;
    public boolean constrainedWidth;
    public String dimensionRatio;
    public int editorAbsoluteX;
    public int editorAbsoluteY;
    public int endMargin;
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
    public int heightDefault;
    public int heightMax;
    public int heightMin;
    public float heightPercent;
    public float horizontalBias;
    public int horizontalChainStyle;
    public float horizontalWeight;
    public int leftMargin;
    public int leftToLeft;
    public int leftToRight;
    public boolean mApply;
    public boolean mBarrierAllowsGoneWidgets;
    public int mBarrierDirection;
    public int mBarrierMargin;
    public String mConstraintTag;
    public int mHeight;
    public int mHelperType;
    public boolean mIsGuideline;
    public boolean mOverride;
    public String mReferenceIdString;
    public int[] mReferenceIds;
    public int mWidth;
    public int mWrapBehavior;
    public int orientation;
    public int rightMargin;
    public int rightToLeft;
    public int rightToRight;
    public int startMargin;
    public int startToEnd;
    public int startToStart;
    public int topMargin;
    public int topToBottom;
    public int topToTop;
    public float verticalBias;
    public int verticalChainStyle;
    public float verticalWeight;
    public int widthDefault;
    public int widthMax;
    public int widthMin;
    public float widthPercent;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        m.a = sparseIntArray0;
        sparseIntArray0.append(x.Layout_layout_constraintLeft_toLeftOf, 24);
        sparseIntArray0.append(x.Layout_layout_constraintLeft_toRightOf, 25);
        sparseIntArray0.append(x.Layout_layout_constraintRight_toLeftOf, 28);
        sparseIntArray0.append(x.Layout_layout_constraintRight_toRightOf, 29);
        sparseIntArray0.append(x.Layout_layout_constraintTop_toTopOf, 35);
        sparseIntArray0.append(x.Layout_layout_constraintTop_toBottomOf, 34);
        sparseIntArray0.append(x.Layout_layout_constraintBottom_toTopOf, 4);
        sparseIntArray0.append(x.Layout_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray0.append(x.Layout_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray0.append(x.Layout_layout_editor_absoluteX, 6);
        sparseIntArray0.append(x.Layout_layout_editor_absoluteY, 7);
        sparseIntArray0.append(x.Layout_layout_constraintGuide_begin, 17);
        sparseIntArray0.append(x.Layout_layout_constraintGuide_end, 18);
        sparseIntArray0.append(x.Layout_layout_constraintGuide_percent, 19);
        sparseIntArray0.append(x.Layout_guidelineUseRtl, 90);
        sparseIntArray0.append(x.Layout_android_orientation, 26);
        sparseIntArray0.append(x.Layout_layout_constraintStart_toEndOf, 0x1F);
        sparseIntArray0.append(x.Layout_layout_constraintStart_toStartOf, 0x20);
        sparseIntArray0.append(x.Layout_layout_constraintEnd_toStartOf, 10);
        sparseIntArray0.append(x.Layout_layout_constraintEnd_toEndOf, 9);
        sparseIntArray0.append(x.Layout_layout_goneMarginLeft, 13);
        sparseIntArray0.append(x.Layout_layout_goneMarginTop, 16);
        sparseIntArray0.append(x.Layout_layout_goneMarginRight, 14);
        sparseIntArray0.append(x.Layout_layout_goneMarginBottom, 11);
        sparseIntArray0.append(x.Layout_layout_goneMarginStart, 15);
        sparseIntArray0.append(x.Layout_layout_goneMarginEnd, 12);
        sparseIntArray0.append(x.Layout_layout_constraintVertical_weight, 38);
        sparseIntArray0.append(x.Layout_layout_constraintHorizontal_weight, 37);
        sparseIntArray0.append(x.Layout_layout_constraintHorizontal_chainStyle, 39);
        sparseIntArray0.append(x.Layout_layout_constraintVertical_chainStyle, 40);
        sparseIntArray0.append(x.Layout_layout_constraintHorizontal_bias, 20);
        sparseIntArray0.append(x.Layout_layout_constraintVertical_bias, 36);
        sparseIntArray0.append(x.Layout_layout_constraintDimensionRatio, 5);
        sparseIntArray0.append(x.Layout_layout_constraintLeft_creator, 91);
        sparseIntArray0.append(x.Layout_layout_constraintTop_creator, 91);
        sparseIntArray0.append(x.Layout_layout_constraintRight_creator, 91);
        sparseIntArray0.append(x.Layout_layout_constraintBottom_creator, 91);
        sparseIntArray0.append(x.Layout_layout_constraintBaseline_creator, 91);
        sparseIntArray0.append(x.Layout_android_layout_marginLeft, 23);
        sparseIntArray0.append(x.Layout_android_layout_marginRight, 27);
        sparseIntArray0.append(x.Layout_android_layout_marginStart, 30);
        sparseIntArray0.append(x.Layout_android_layout_marginEnd, 8);
        sparseIntArray0.append(x.Layout_android_layout_marginTop, 33);
        sparseIntArray0.append(x.Layout_android_layout_marginBottom, 2);
        sparseIntArray0.append(x.Layout_android_layout_width, 22);
        sparseIntArray0.append(x.Layout_android_layout_height, 21);
        sparseIntArray0.append(x.Layout_layout_constraintWidth, 41);
        sparseIntArray0.append(x.Layout_layout_constraintHeight, 42);
        sparseIntArray0.append(x.Layout_layout_constrainedWidth, 87);
        sparseIntArray0.append(x.Layout_layout_constrainedHeight, 88);
        sparseIntArray0.append(x.Layout_layout_wrapBehaviorInParent, 76);
        sparseIntArray0.append(x.Layout_layout_constraintCircle, 61);
        sparseIntArray0.append(x.Layout_layout_constraintCircleRadius, 62);
        sparseIntArray0.append(x.Layout_layout_constraintCircleAngle, 0x3F);
        sparseIntArray0.append(x.Layout_layout_constraintWidth_percent, 69);
        sparseIntArray0.append(x.Layout_layout_constraintHeight_percent, 70);
        sparseIntArray0.append(x.Layout_chainUseRtl, 71);
        sparseIntArray0.append(x.Layout_barrierDirection, 72);
        sparseIntArray0.append(x.Layout_barrierMargin, 73);
        sparseIntArray0.append(x.Layout_constraint_referenced_ids, 74);
        sparseIntArray0.append(x.Layout_barrierAllowsGoneWidgets, 75);
        sparseIntArray0.append(x.Layout_layout_constraintWidth_max, 84);
        sparseIntArray0.append(x.Layout_layout_constraintWidth_min, 86);
        sparseIntArray0.append(x.Layout_layout_constraintWidth_max, 83);
        sparseIntArray0.append(x.Layout_layout_constraintHeight_min, 85);
        sparseIntArray0.append(x.Layout_layout_constraintWidth, 87);
        sparseIntArray0.append(x.Layout_layout_constraintHeight, 88);
        sparseIntArray0.append(x.ConstraintLayout_Layout_layout_constraintTag, 89);
        sparseIntArray0.append(x.Layout_guidelineUseRtl, 90);
    }

    public m() {
        super();
        this.mIsGuideline = false;
        this.mApply = false;
        this.mOverride = false;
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
        this.startToEnd = -1;
        this.startToStart = -1;
        this.endToStart = -1;
        this.endToEnd = -1;
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
        this.dimensionRatio = null;
        this.circleConstraint = -1;
        this.circleRadius = 0;
        this.circleAngle = 0.0f;
        this.editorAbsoluteX = -1;
        this.editorAbsoluteY = -1;
        this.orientation = -1;
        this.leftMargin = 0;
        this.rightMargin = 0;
        this.topMargin = 0;
        this.bottomMargin = 0;
        this.endMargin = 0;
        this.startMargin = 0;
        this.baselineMargin = 0;
        this.goneLeftMargin = 0x80000000;
        this.goneTopMargin = 0x80000000;
        this.goneRightMargin = 0x80000000;
        this.goneBottomMargin = 0x80000000;
        this.goneEndMargin = 0x80000000;
        this.goneStartMargin = 0x80000000;
        this.goneBaselineMargin = 0x80000000;
        this.verticalWeight = -1.0f;
        this.horizontalWeight = -1.0f;
        this.horizontalChainStyle = 0;
        this.verticalChainStyle = 0;
        this.widthDefault = 0;
        this.heightDefault = 0;
        this.widthMax = 0;
        this.heightMax = 0;
        this.widthMin = 0;
        this.heightMin = 0;
        this.widthPercent = 1.0f;
        this.heightPercent = 1.0f;
        this.mBarrierDirection = -1;
        this.mBarrierMargin = 0;
        this.mHelperType = -1;
        this.constrainedWidth = false;
        this.constrainedHeight = false;
        this.mBarrierAllowsGoneWidgets = true;
        this.mWrapBehavior = 0;
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.Layout);
        this.mApply = true;
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = m.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    this.baselineToBaseline = r.g(typedArray0, v2, this.baselineToBaseline);
                    break;
                }
                case 2: {
                    this.bottomMargin = typedArray0.getDimensionPixelSize(v2, this.bottomMargin);
                    break;
                }
                case 3: {
                    this.bottomToBottom = r.g(typedArray0, v2, this.bottomToBottom);
                    break;
                }
                case 4: {
                    this.bottomToTop = r.g(typedArray0, v2, this.bottomToTop);
                    break;
                }
                case 5: {
                    this.dimensionRatio = typedArray0.getString(v2);
                    break;
                }
                case 6: {
                    this.editorAbsoluteX = typedArray0.getDimensionPixelOffset(v2, this.editorAbsoluteX);
                    break;
                }
                case 7: {
                    this.editorAbsoluteY = typedArray0.getDimensionPixelOffset(v2, this.editorAbsoluteY);
                    break;
                }
                case 8: {
                    this.endMargin = typedArray0.getDimensionPixelSize(v2, this.endMargin);
                    break;
                }
                case 9: {
                    this.endToEnd = r.g(typedArray0, v2, this.endToEnd);
                    break;
                }
                case 10: {
                    this.endToStart = r.g(typedArray0, v2, this.endToStart);
                    break;
                }
                case 11: {
                    this.goneBottomMargin = typedArray0.getDimensionPixelSize(v2, this.goneBottomMargin);
                    break;
                }
                case 12: {
                    this.goneEndMargin = typedArray0.getDimensionPixelSize(v2, this.goneEndMargin);
                    break;
                }
                case 13: {
                    this.goneLeftMargin = typedArray0.getDimensionPixelSize(v2, this.goneLeftMargin);
                    break;
                }
                case 14: {
                    this.goneRightMargin = typedArray0.getDimensionPixelSize(v2, this.goneRightMargin);
                    break;
                }
                case 15: {
                    this.goneStartMargin = typedArray0.getDimensionPixelSize(v2, this.goneStartMargin);
                    break;
                }
                case 16: {
                    this.goneTopMargin = typedArray0.getDimensionPixelSize(v2, this.goneTopMargin);
                    break;
                }
                case 17: {
                    this.guideBegin = typedArray0.getDimensionPixelOffset(v2, this.guideBegin);
                    break;
                }
                case 18: {
                    this.guideEnd = typedArray0.getDimensionPixelOffset(v2, this.guideEnd);
                    break;
                }
                case 19: {
                    this.guidePercent = typedArray0.getFloat(v2, this.guidePercent);
                    break;
                }
                case 20: {
                    this.horizontalBias = typedArray0.getFloat(v2, this.horizontalBias);
                    break;
                }
                case 21: {
                    this.mHeight = typedArray0.getLayoutDimension(v2, this.mHeight);
                    break;
                }
                case 22: {
                    this.mWidth = typedArray0.getLayoutDimension(v2, this.mWidth);
                    break;
                }
                case 23: {
                    this.leftMargin = typedArray0.getDimensionPixelSize(v2, this.leftMargin);
                    break;
                }
                case 24: {
                    this.leftToLeft = r.g(typedArray0, v2, this.leftToLeft);
                    break;
                }
                case 25: {
                    this.leftToRight = r.g(typedArray0, v2, this.leftToRight);
                    break;
                }
                case 26: {
                    this.orientation = typedArray0.getInt(v2, this.orientation);
                    break;
                }
                case 27: {
                    this.rightMargin = typedArray0.getDimensionPixelSize(v2, this.rightMargin);
                    break;
                }
                case 28: {
                    this.rightToLeft = r.g(typedArray0, v2, this.rightToLeft);
                    break;
                }
                case 29: {
                    this.rightToRight = r.g(typedArray0, v2, this.rightToRight);
                    break;
                }
                case 30: {
                    this.startMargin = typedArray0.getDimensionPixelSize(v2, this.startMargin);
                    break;
                }
                case 0x1F: {
                    this.startToEnd = r.g(typedArray0, v2, this.startToEnd);
                    break;
                }
                case 0x20: {
                    this.startToStart = r.g(typedArray0, v2, this.startToStart);
                    break;
                }
                case 33: {
                    this.topMargin = typedArray0.getDimensionPixelSize(v2, this.topMargin);
                    break;
                }
                case 34: {
                    this.topToBottom = r.g(typedArray0, v2, this.topToBottom);
                    break;
                }
                case 35: {
                    this.topToTop = r.g(typedArray0, v2, this.topToTop);
                    break;
                }
                case 36: {
                    this.verticalBias = typedArray0.getFloat(v2, this.verticalBias);
                    break;
                }
                case 37: {
                    this.horizontalWeight = typedArray0.getFloat(v2, this.horizontalWeight);
                    break;
                }
                case 38: {
                    this.verticalWeight = typedArray0.getFloat(v2, this.verticalWeight);
                    break;
                }
                case 39: {
                    this.horizontalChainStyle = typedArray0.getInt(v2, this.horizontalChainStyle);
                    break;
                }
                case 40: {
                    this.verticalChainStyle = typedArray0.getInt(v2, this.verticalChainStyle);
                    break;
                }
                case 41: {
                    r.h(this, typedArray0, v2, 0);
                    break;
                }
                case 42: {
                    r.h(this, typedArray0, v2, 1);
                    break;
                }
                case 61: {
                    this.circleConstraint = r.g(typedArray0, v2, this.circleConstraint);
                    break;
                }
                case 62: {
                    this.circleRadius = typedArray0.getDimensionPixelSize(v2, this.circleRadius);
                    break;
                }
                case 0x3F: {
                    this.circleAngle = typedArray0.getFloat(v2, this.circleAngle);
                    break;
                }
                case 69: {
                    this.widthPercent = typedArray0.getFloat(v2, 1.0f);
                    break;
                }
                case 70: {
                    this.heightPercent = typedArray0.getFloat(v2, 1.0f);
                    break;
                }
                case 71: {
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                }
                case 72: {
                    this.mBarrierDirection = typedArray0.getInt(v2, this.mBarrierDirection);
                    break;
                }
                case 73: {
                    this.mBarrierMargin = typedArray0.getDimensionPixelSize(v2, this.mBarrierMargin);
                    break;
                }
                case 74: {
                    this.mReferenceIdString = typedArray0.getString(v2);
                    break;
                }
                case 75: {
                    this.mBarrierAllowsGoneWidgets = typedArray0.getBoolean(v2, this.mBarrierAllowsGoneWidgets);
                    break;
                }
                case 76: {
                    this.mWrapBehavior = typedArray0.getInt(v2, this.mWrapBehavior);
                    break;
                }
                case 77: {
                    this.baselineToTop = r.g(typedArray0, v2, this.baselineToTop);
                    break;
                }
                case 78: {
                    this.baselineToBottom = r.g(typedArray0, v2, this.baselineToBottom);
                    break;
                }
                case 0x4F: {
                    this.goneBaselineMargin = typedArray0.getDimensionPixelSize(v2, this.goneBaselineMargin);
                    break;
                }
                case 80: {
                    this.baselineMargin = typedArray0.getDimensionPixelSize(v2, this.baselineMargin);
                    break;
                }
                case 81: {
                    this.widthDefault = typedArray0.getInt(v2, this.widthDefault);
                    break;
                }
                case 82: {
                    this.heightDefault = typedArray0.getInt(v2, this.heightDefault);
                    break;
                }
                case 83: {
                    this.heightMax = typedArray0.getDimensionPixelSize(v2, this.heightMax);
                    break;
                }
                case 84: {
                    this.widthMax = typedArray0.getDimensionPixelSize(v2, this.widthMax);
                    break;
                }
                case 85: {
                    this.heightMin = typedArray0.getDimensionPixelSize(v2, this.heightMin);
                    break;
                }
                case 86: {
                    this.widthMin = typedArray0.getDimensionPixelSize(v2, this.widthMin);
                    break;
                }
                case 87: {
                    this.constrainedWidth = typedArray0.getBoolean(v2, this.constrainedWidth);
                    break;
                }
                case 88: {
                    this.constrainedHeight = typedArray0.getBoolean(v2, this.constrainedHeight);
                    break;
                }
                case 89: {
                    this.mConstraintTag = typedArray0.getString(v2);
                    break;
                }
                case 90: {
                    this.guidelineUseRtl = typedArray0.getBoolean(v2, this.guidelineUseRtl);
                    break;
                }
                case 91: {
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                    break;
                }
                default: {
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
        typedArray0.recycle();
    }

    public void copyFrom(m m0) {
        this.mIsGuideline = m0.mIsGuideline;
        this.mWidth = m0.mWidth;
        this.mApply = m0.mApply;
        this.mHeight = m0.mHeight;
        this.guideBegin = m0.guideBegin;
        this.guideEnd = m0.guideEnd;
        this.guidePercent = m0.guidePercent;
        this.guidelineUseRtl = m0.guidelineUseRtl;
        this.leftToLeft = m0.leftToLeft;
        this.leftToRight = m0.leftToRight;
        this.rightToLeft = m0.rightToLeft;
        this.rightToRight = m0.rightToRight;
        this.topToTop = m0.topToTop;
        this.topToBottom = m0.topToBottom;
        this.bottomToTop = m0.bottomToTop;
        this.bottomToBottom = m0.bottomToBottom;
        this.baselineToBaseline = m0.baselineToBaseline;
        this.baselineToTop = m0.baselineToTop;
        this.baselineToBottom = m0.baselineToBottom;
        this.startToEnd = m0.startToEnd;
        this.startToStart = m0.startToStart;
        this.endToStart = m0.endToStart;
        this.endToEnd = m0.endToEnd;
        this.horizontalBias = m0.horizontalBias;
        this.verticalBias = m0.verticalBias;
        this.dimensionRatio = m0.dimensionRatio;
        this.circleConstraint = m0.circleConstraint;
        this.circleRadius = m0.circleRadius;
        this.circleAngle = m0.circleAngle;
        this.editorAbsoluteX = m0.editorAbsoluteX;
        this.editorAbsoluteY = m0.editorAbsoluteY;
        this.orientation = m0.orientation;
        this.leftMargin = m0.leftMargin;
        this.rightMargin = m0.rightMargin;
        this.topMargin = m0.topMargin;
        this.bottomMargin = m0.bottomMargin;
        this.endMargin = m0.endMargin;
        this.startMargin = m0.startMargin;
        this.baselineMargin = m0.baselineMargin;
        this.goneLeftMargin = m0.goneLeftMargin;
        this.goneTopMargin = m0.goneTopMargin;
        this.goneRightMargin = m0.goneRightMargin;
        this.goneBottomMargin = m0.goneBottomMargin;
        this.goneEndMargin = m0.goneEndMargin;
        this.goneStartMargin = m0.goneStartMargin;
        this.goneBaselineMargin = m0.goneBaselineMargin;
        this.verticalWeight = m0.verticalWeight;
        this.horizontalWeight = m0.horizontalWeight;
        this.horizontalChainStyle = m0.horizontalChainStyle;
        this.verticalChainStyle = m0.verticalChainStyle;
        this.widthDefault = m0.widthDefault;
        this.heightDefault = m0.heightDefault;
        this.widthMax = m0.widthMax;
        this.heightMax = m0.heightMax;
        this.widthMin = m0.widthMin;
        this.heightMin = m0.heightMin;
        this.widthPercent = m0.widthPercent;
        this.heightPercent = m0.heightPercent;
        this.mBarrierDirection = m0.mBarrierDirection;
        this.mBarrierMargin = m0.mBarrierMargin;
        this.mHelperType = m0.mHelperType;
        this.mConstraintTag = m0.mConstraintTag;
        int[] arr_v = m0.mReferenceIds;
        this.mReferenceIds = arr_v == null || m0.mReferenceIdString != null ? null : Arrays.copyOf(arr_v, arr_v.length);
        this.mReferenceIdString = m0.mReferenceIdString;
        this.constrainedWidth = m0.constrainedWidth;
        this.constrainedHeight = m0.constrainedHeight;
        this.mBarrierAllowsGoneWidgets = m0.mBarrierAllowsGoneWidgets;
        this.mWrapBehavior = m0.mWrapBehavior;
    }

    public void dump(M m0, StringBuilder stringBuilder0) {
        Field[] arr_field = m.class.getDeclaredFields();
        stringBuilder0.append("\n");
        for(int v = 0; v < arr_field.length; ++v) {
            Field field0 = arr_field[v];
            String s = field0.getName();
            if(!Modifier.isStatic(field0.getModifiers())) {
                try {
                    Object object0 = field0.get(this);
                    Class class0 = field0.getType();
                    if(class0 == Integer.TYPE) {
                        Integer integer0 = (Integer)object0;
                        if(((int)integer0) != -1) {
                            String s1 = m0.lookUpConstraintName(((int)integer0));
                            stringBuilder0.append("    ");
                            stringBuilder0.append(s);
                            stringBuilder0.append(" = \"");
                            if(s1 != null) {
                                integer0 = s1;
                            }
                            stringBuilder0.append(integer0);
                            stringBuilder0.append("\"\n");
                        }
                    }
                    else if(class0 == Float.TYPE && ((float)(((Float)object0))) != -1.0f) {
                        stringBuilder0.append("    ");
                        stringBuilder0.append(s);
                        stringBuilder0.append(" = \"");
                        stringBuilder0.append(((Float)object0));
                        stringBuilder0.append("\"\n");
                    }
                    continue;
                }
                catch(IllegalAccessException illegalAccessException0) {
                }
                Log.e("ConstraintSet", "Error accessing ConstraintSet field", illegalAccessException0);
            }
        }
    }
}

