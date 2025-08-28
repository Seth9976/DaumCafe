package androidx.constraintlayout.widget;

import android.util.Log;
import java.util.HashMap;

public final class l {
    public int a;
    public String b;
    public k c;
    public final m layout;
    public HashMap mCustomConstraints;
    public final n motion;
    public final o propertySet;
    public final p transform;

    public l() {
        super();
        this.propertySet = new o();
        this.motion = new n();
        this.layout = new m();
        this.transform = new p();
        this.mCustomConstraints = new HashMap();
    }

    public final void a(int v, e e0) {
        this.a = v;
        m m0 = this.layout;
        m0.leftToLeft = e0.leftToLeft;
        m0.leftToRight = e0.leftToRight;
        m0.rightToLeft = e0.rightToLeft;
        m0.rightToRight = e0.rightToRight;
        m0.topToTop = e0.topToTop;
        m0.topToBottom = e0.topToBottom;
        m0.bottomToTop = e0.bottomToTop;
        m0.bottomToBottom = e0.bottomToBottom;
        m0.baselineToBaseline = e0.baselineToBaseline;
        m0.baselineToTop = e0.baselineToTop;
        m0.baselineToBottom = e0.baselineToBottom;
        m0.startToEnd = e0.startToEnd;
        m0.startToStart = e0.startToStart;
        m0.endToStart = e0.endToStart;
        m0.endToEnd = e0.endToEnd;
        m0.horizontalBias = e0.horizontalBias;
        m0.verticalBias = e0.verticalBias;
        m0.dimensionRatio = e0.dimensionRatio;
        m0.circleConstraint = e0.circleConstraint;
        m0.circleRadius = e0.circleRadius;
        m0.circleAngle = e0.circleAngle;
        m0.editorAbsoluteX = e0.editorAbsoluteX;
        m0.editorAbsoluteY = e0.editorAbsoluteY;
        m0.orientation = e0.orientation;
        m0.guidePercent = e0.guidePercent;
        m0.guideBegin = e0.guideBegin;
        m0.guideEnd = e0.guideEnd;
        m0.mWidth = e0.width;
        m0.mHeight = e0.height;
        m0.leftMargin = e0.leftMargin;
        m0.rightMargin = e0.rightMargin;
        m0.topMargin = e0.topMargin;
        m0.bottomMargin = e0.bottomMargin;
        m0.baselineMargin = e0.baselineMargin;
        m0.verticalWeight = e0.verticalWeight;
        m0.horizontalWeight = e0.horizontalWeight;
        m0.verticalChainStyle = e0.verticalChainStyle;
        m0.horizontalChainStyle = e0.horizontalChainStyle;
        m0.constrainedWidth = e0.constrainedWidth;
        m0.constrainedHeight = e0.constrainedHeight;
        m0.widthDefault = e0.matchConstraintDefaultWidth;
        m0.heightDefault = e0.matchConstraintDefaultHeight;
        m0.widthMax = e0.matchConstraintMaxWidth;
        m0.heightMax = e0.matchConstraintMaxHeight;
        m0.widthMin = e0.matchConstraintMinWidth;
        m0.heightMin = e0.matchConstraintMinHeight;
        m0.widthPercent = e0.matchConstraintPercentWidth;
        m0.heightPercent = e0.matchConstraintPercentHeight;
        m0.mConstraintTag = e0.constraintTag;
        m0.goneTopMargin = e0.goneTopMargin;
        m0.goneBottomMargin = e0.goneBottomMargin;
        m0.goneLeftMargin = e0.goneLeftMargin;
        m0.goneRightMargin = e0.goneRightMargin;
        m0.goneStartMargin = e0.goneStartMargin;
        m0.goneEndMargin = e0.goneEndMargin;
        m0.goneBaselineMargin = e0.goneBaselineMargin;
        m0.mWrapBehavior = e0.wrapBehaviorInParent;
        m0.endMargin = e0.getMarginEnd();
        this.layout.startMargin = e0.getMarginStart();
    }

    public void applyDelta(l l0) {
        k k0 = this.c;
        if(k0 != null) {
            k0.e(l0);
        }
    }

    public void applyTo(e e0) {
        m m0 = this.layout;
        e0.leftToLeft = m0.leftToLeft;
        e0.leftToRight = m0.leftToRight;
        e0.rightToLeft = m0.rightToLeft;
        e0.rightToRight = m0.rightToRight;
        e0.topToTop = m0.topToTop;
        e0.topToBottom = m0.topToBottom;
        e0.bottomToTop = m0.bottomToTop;
        e0.bottomToBottom = m0.bottomToBottom;
        e0.baselineToBaseline = m0.baselineToBaseline;
        e0.baselineToTop = m0.baselineToTop;
        e0.baselineToBottom = m0.baselineToBottom;
        e0.startToEnd = m0.startToEnd;
        e0.startToStart = m0.startToStart;
        e0.endToStart = m0.endToStart;
        e0.endToEnd = m0.endToEnd;
        e0.leftMargin = m0.leftMargin;
        e0.rightMargin = m0.rightMargin;
        e0.topMargin = m0.topMargin;
        e0.bottomMargin = m0.bottomMargin;
        e0.goneStartMargin = m0.goneStartMargin;
        e0.goneEndMargin = m0.goneEndMargin;
        e0.goneTopMargin = m0.goneTopMargin;
        e0.goneBottomMargin = m0.goneBottomMargin;
        e0.horizontalBias = m0.horizontalBias;
        e0.verticalBias = m0.verticalBias;
        e0.circleConstraint = m0.circleConstraint;
        e0.circleRadius = m0.circleRadius;
        e0.circleAngle = m0.circleAngle;
        e0.dimensionRatio = m0.dimensionRatio;
        e0.editorAbsoluteX = m0.editorAbsoluteX;
        e0.editorAbsoluteY = m0.editorAbsoluteY;
        e0.verticalWeight = m0.verticalWeight;
        e0.horizontalWeight = m0.horizontalWeight;
        e0.verticalChainStyle = m0.verticalChainStyle;
        e0.horizontalChainStyle = m0.horizontalChainStyle;
        e0.constrainedWidth = m0.constrainedWidth;
        e0.constrainedHeight = m0.constrainedHeight;
        e0.matchConstraintDefaultWidth = m0.widthDefault;
        e0.matchConstraintDefaultHeight = m0.heightDefault;
        e0.matchConstraintMaxWidth = m0.widthMax;
        e0.matchConstraintMaxHeight = m0.heightMax;
        e0.matchConstraintMinWidth = m0.widthMin;
        e0.matchConstraintMinHeight = m0.heightMin;
        e0.matchConstraintPercentWidth = m0.widthPercent;
        e0.matchConstraintPercentHeight = m0.heightPercent;
        e0.orientation = m0.orientation;
        e0.guidePercent = m0.guidePercent;
        e0.guideBegin = m0.guideBegin;
        e0.guideEnd = m0.guideEnd;
        e0.width = m0.mWidth;
        e0.height = m0.mHeight;
        String s = m0.mConstraintTag;
        if(s != null) {
            e0.constraintTag = s;
        }
        e0.wrapBehaviorInParent = m0.mWrapBehavior;
        e0.setMarginStart(m0.startMargin);
        e0.setMarginEnd(this.layout.endMargin);
        e0.validate();
    }

    public final void b(int v, s s0) {
        this.a(v, s0);
        this.propertySet.alpha = s0.alpha;
        this.transform.rotation = s0.rotation;
        this.transform.rotationX = s0.rotationX;
        this.transform.rotationY = s0.rotationY;
        this.transform.scaleX = s0.scaleX;
        this.transform.scaleY = s0.scaleY;
        this.transform.transformPivotX = s0.transformPivotX;
        this.transform.transformPivotY = s0.transformPivotY;
        this.transform.translationX = s0.translationX;
        this.transform.translationY = s0.translationY;
        this.transform.translationZ = s0.translationZ;
        this.transform.elevation = s0.elevation;
        this.transform.applyElevation = s0.applyElevation;
    }

    public final a c(String s, ConstraintAttribute.AttributeType constraintAttribute$AttributeType0) {
        if(this.mCustomConstraints.containsKey(s)) {
            a a0 = (a)this.mCustomConstraints.get(s);
            if(a0.getType() != constraintAttribute$AttributeType0) {
                throw new IllegalArgumentException("ConstraintAttribute is already a " + a0.getType().name());
            }
            return a0;
        }
        a a1 = new a(s, constraintAttribute$AttributeType0);
        this.mCustomConstraints.put(s, a1);
        return a1;
    }

    public l clone() {
        l l0 = new l();
        l0.layout.copyFrom(this.layout);
        l0.motion.copyFrom(this.motion);
        l0.propertySet.copyFrom(this.propertySet);
        l0.transform.copyFrom(this.transform);
        l0.a = this.a;
        l0.c = this.c;
        return l0;
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public void printDelta(String s) {
        k k0 = this.c;
        if(k0 != null) {
            k0.getClass();
            Log.v(s, "int");
            for(int v1 = 0; v1 < k0.c; ++v1) {
                Log.v(s, k0.a[v1] + " = " + k0.b[v1]);
            }
            Log.v(s, "float");
            for(int v2 = 0; v2 < k0.f; ++v2) {
                Log.v(s, k0.d[v2] + " = " + k0.e[v2]);
            }
            Log.v(s, "strings");
            for(int v3 = 0; v3 < k0.i; ++v3) {
                Log.v(s, k0.g[v3] + " = " + k0.h[v3]);
            }
            Log.v(s, "boolean");
            for(int v = 0; v < k0.l; ++v) {
                Log.v(s, k0.j[v] + " = " + k0.k[v]);
            }
            return;
        }
        Log.v(s, "DELTA IS NULL");
    }
}

