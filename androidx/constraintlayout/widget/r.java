package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.motion.widget.H;
import androidx.constraintlayout.motion.widget.M;
import androidx.constraintlayout.motion.widget.b;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import m0.g;
import n0.f;
import n0.m;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class r {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int CIRCLE_REFERENCE = 8;
    public static final int END = 7;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_GUIDELINE = 0;
    public static final int INVISIBLE = 4;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int VERTICAL_GUIDELINE = 1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 0;
    public static final int WRAP_CONTENT = -2;
    public boolean a;
    public String[] b;
    public final HashMap c;
    public boolean d;
    public String derivedState;
    public final HashMap e;
    public static final int[] f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public String mIdString;
    public int mRotate;

    static {
        r.f = new int[]{0, 4, 8};
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        r.g = sparseIntArray0;
        SparseIntArray sparseIntArray1 = new SparseIntArray();
        r.h = sparseIntArray1;
        sparseIntArray0.append(x.Constraint_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray0.append(x.Constraint_layout_constraintLeft_toRightOf, 26);
        sparseIntArray0.append(x.Constraint_layout_constraintRight_toLeftOf, 29);
        sparseIntArray0.append(x.Constraint_layout_constraintRight_toRightOf, 30);
        sparseIntArray0.append(x.Constraint_layout_constraintTop_toTopOf, 36);
        sparseIntArray0.append(x.Constraint_layout_constraintTop_toBottomOf, 35);
        sparseIntArray0.append(x.Constraint_layout_constraintBottom_toTopOf, 4);
        sparseIntArray0.append(x.Constraint_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray0.append(x.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray0.append(x.Constraint_layout_constraintBaseline_toTopOf, 91);
        sparseIntArray0.append(x.Constraint_layout_constraintBaseline_toBottomOf, 92);
        sparseIntArray0.append(x.Constraint_layout_editor_absoluteX, 6);
        sparseIntArray0.append(x.Constraint_layout_editor_absoluteY, 7);
        sparseIntArray0.append(x.Constraint_layout_constraintGuide_begin, 17);
        sparseIntArray0.append(x.Constraint_layout_constraintGuide_end, 18);
        sparseIntArray0.append(x.Constraint_layout_constraintGuide_percent, 19);
        sparseIntArray0.append(x.Constraint_guidelineUseRtl, 99);
        sparseIntArray0.append(x.Constraint_android_orientation, 27);
        sparseIntArray0.append(x.Constraint_layout_constraintStart_toEndOf, 0x20);
        sparseIntArray0.append(x.Constraint_layout_constraintStart_toStartOf, 33);
        sparseIntArray0.append(x.Constraint_layout_constraintEnd_toStartOf, 10);
        sparseIntArray0.append(x.Constraint_layout_constraintEnd_toEndOf, 9);
        sparseIntArray0.append(x.Constraint_layout_goneMarginLeft, 13);
        sparseIntArray0.append(x.Constraint_layout_goneMarginTop, 16);
        sparseIntArray0.append(x.Constraint_layout_goneMarginRight, 14);
        sparseIntArray0.append(x.Constraint_layout_goneMarginBottom, 11);
        sparseIntArray0.append(x.Constraint_layout_goneMarginStart, 15);
        sparseIntArray0.append(x.Constraint_layout_goneMarginEnd, 12);
        sparseIntArray0.append(x.Constraint_layout_constraintVertical_weight, 40);
        sparseIntArray0.append(x.Constraint_layout_constraintHorizontal_weight, 39);
        sparseIntArray0.append(x.Constraint_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray0.append(x.Constraint_layout_constraintVertical_chainStyle, 42);
        sparseIntArray0.append(x.Constraint_layout_constraintHorizontal_bias, 20);
        sparseIntArray0.append(x.Constraint_layout_constraintVertical_bias, 37);
        sparseIntArray0.append(x.Constraint_layout_constraintDimensionRatio, 5);
        sparseIntArray0.append(x.Constraint_layout_constraintLeft_creator, 87);
        sparseIntArray0.append(x.Constraint_layout_constraintTop_creator, 87);
        sparseIntArray0.append(x.Constraint_layout_constraintRight_creator, 87);
        sparseIntArray0.append(x.Constraint_layout_constraintBottom_creator, 87);
        sparseIntArray0.append(x.Constraint_layout_constraintBaseline_creator, 87);
        sparseIntArray0.append(x.Constraint_android_layout_marginLeft, 24);
        sparseIntArray0.append(x.Constraint_android_layout_marginRight, 28);
        sparseIntArray0.append(x.Constraint_android_layout_marginStart, 0x1F);
        sparseIntArray0.append(x.Constraint_android_layout_marginEnd, 8);
        sparseIntArray0.append(x.Constraint_android_layout_marginTop, 34);
        sparseIntArray0.append(x.Constraint_android_layout_marginBottom, 2);
        sparseIntArray0.append(x.Constraint_android_layout_width, 23);
        sparseIntArray0.append(x.Constraint_android_layout_height, 21);
        sparseIntArray0.append(x.Constraint_layout_constraintWidth, 0x5F);
        sparseIntArray0.append(x.Constraint_layout_constraintHeight, 0x60);
        sparseIntArray0.append(x.Constraint_android_visibility, 22);
        sparseIntArray0.append(x.Constraint_android_alpha, 43);
        sparseIntArray0.append(x.Constraint_android_elevation, 44);
        sparseIntArray0.append(x.Constraint_android_rotationX, 45);
        sparseIntArray0.append(x.Constraint_android_rotationY, 46);
        sparseIntArray0.append(x.Constraint_android_rotation, 60);
        sparseIntArray0.append(x.Constraint_android_scaleX, 0x2F);
        sparseIntArray0.append(x.Constraint_android_scaleY, 0x30);
        sparseIntArray0.append(x.Constraint_android_transformPivotX, 49);
        sparseIntArray0.append(x.Constraint_android_transformPivotY, 50);
        sparseIntArray0.append(x.Constraint_android_translationX, 51);
        sparseIntArray0.append(x.Constraint_android_translationY, 52);
        sparseIntArray0.append(x.Constraint_android_translationZ, 53);
        sparseIntArray0.append(x.Constraint_layout_constraintWidth_default, 54);
        sparseIntArray0.append(x.Constraint_layout_constraintHeight_default, 55);
        sparseIntArray0.append(x.Constraint_layout_constraintWidth_max, 56);
        sparseIntArray0.append(x.Constraint_layout_constraintHeight_max, 57);
        sparseIntArray0.append(x.Constraint_layout_constraintWidth_min, 58);
        sparseIntArray0.append(x.Constraint_layout_constraintHeight_min, 59);
        sparseIntArray0.append(x.Constraint_layout_constraintCircle, 61);
        sparseIntArray0.append(x.Constraint_layout_constraintCircleRadius, 62);
        sparseIntArray0.append(x.Constraint_layout_constraintCircleAngle, 0x3F);
        sparseIntArray0.append(x.Constraint_animateRelativeTo, 0x40);
        sparseIntArray0.append(x.Constraint_transitionEasing, 65);
        sparseIntArray0.append(x.Constraint_drawPath, 66);
        sparseIntArray0.append(x.Constraint_transitionPathRotate, 67);
        sparseIntArray0.append(x.Constraint_motionStagger, 0x4F);
        sparseIntArray0.append(x.Constraint_android_id, 38);
        sparseIntArray0.append(x.Constraint_motionProgress, 68);
        sparseIntArray0.append(x.Constraint_layout_constraintWidth_percent, 69);
        sparseIntArray0.append(x.Constraint_layout_constraintHeight_percent, 70);
        sparseIntArray0.append(x.Constraint_layout_wrapBehaviorInParent, 97);
        sparseIntArray0.append(x.Constraint_chainUseRtl, 71);
        sparseIntArray0.append(x.Constraint_barrierDirection, 72);
        sparseIntArray0.append(x.Constraint_barrierMargin, 73);
        sparseIntArray0.append(x.Constraint_constraint_referenced_ids, 74);
        sparseIntArray0.append(x.Constraint_barrierAllowsGoneWidgets, 75);
        sparseIntArray0.append(x.Constraint_pathMotionArc, 76);
        sparseIntArray0.append(x.Constraint_layout_constraintTag, 77);
        sparseIntArray0.append(x.Constraint_visibilityMode, 78);
        sparseIntArray0.append(x.Constraint_layout_constrainedWidth, 80);
        sparseIntArray0.append(x.Constraint_layout_constrainedHeight, 81);
        sparseIntArray0.append(x.Constraint_polarRelativeTo, 82);
        sparseIntArray0.append(x.Constraint_transformPivotTarget, 83);
        sparseIntArray0.append(x.Constraint_quantizeMotionSteps, 84);
        sparseIntArray0.append(x.Constraint_quantizeMotionPhase, 85);
        sparseIntArray0.append(x.Constraint_quantizeMotionInterpolator, 86);
        sparseIntArray1.append(x.ConstraintOverride_layout_editor_absoluteY, 6);
        sparseIntArray1.append(x.ConstraintOverride_layout_editor_absoluteY, 7);
        sparseIntArray1.append(x.ConstraintOverride_android_orientation, 27);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginLeft, 13);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginTop, 16);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginRight, 14);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginBottom, 11);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginStart, 15);
        sparseIntArray1.append(x.ConstraintOverride_layout_goneMarginEnd, 12);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintVertical_weight, 40);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintVertical_bias, 37);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintDimensionRatio, 5);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintLeft_creator, 87);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintTop_creator, 87);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintRight_creator, 87);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintBottom_creator, 87);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintBaseline_creator, 87);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginLeft, 24);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginRight, 28);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginStart, 0x1F);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginEnd, 8);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginTop, 34);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_marginBottom, 2);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_width, 23);
        sparseIntArray1.append(x.ConstraintOverride_android_layout_height, 21);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintWidth, 0x5F);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHeight, 0x60);
        sparseIntArray1.append(x.ConstraintOverride_android_visibility, 22);
        sparseIntArray1.append(x.ConstraintOverride_android_alpha, 43);
        sparseIntArray1.append(x.ConstraintOverride_android_elevation, 44);
        sparseIntArray1.append(x.ConstraintOverride_android_rotationX, 45);
        sparseIntArray1.append(x.ConstraintOverride_android_rotationY, 46);
        sparseIntArray1.append(x.ConstraintOverride_android_rotation, 60);
        sparseIntArray1.append(x.ConstraintOverride_android_scaleX, 0x2F);
        sparseIntArray1.append(x.ConstraintOverride_android_scaleY, 0x30);
        sparseIntArray1.append(x.ConstraintOverride_android_transformPivotX, 49);
        sparseIntArray1.append(x.ConstraintOverride_android_transformPivotY, 50);
        sparseIntArray1.append(x.ConstraintOverride_android_translationX, 51);
        sparseIntArray1.append(x.ConstraintOverride_android_translationY, 52);
        sparseIntArray1.append(x.ConstraintOverride_android_translationZ, 53);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintWidth_default, 54);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHeight_default, 55);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintWidth_max, 56);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHeight_max, 57);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintWidth_min, 58);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHeight_min, 59);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintCircleRadius, 62);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintCircleAngle, 0x3F);
        sparseIntArray1.append(x.ConstraintOverride_animateRelativeTo, 0x40);
        sparseIntArray1.append(x.ConstraintOverride_transitionEasing, 65);
        sparseIntArray1.append(x.ConstraintOverride_drawPath, 66);
        sparseIntArray1.append(x.ConstraintOverride_transitionPathRotate, 67);
        sparseIntArray1.append(x.ConstraintOverride_motionStagger, 0x4F);
        sparseIntArray1.append(x.ConstraintOverride_android_id, 38);
        sparseIntArray1.append(x.ConstraintOverride_motionTarget, 98);
        sparseIntArray1.append(x.ConstraintOverride_motionProgress, 68);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintWidth_percent, 69);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintHeight_percent, 70);
        sparseIntArray1.append(x.ConstraintOverride_chainUseRtl, 71);
        sparseIntArray1.append(x.ConstraintOverride_barrierDirection, 72);
        sparseIntArray1.append(x.ConstraintOverride_barrierMargin, 73);
        sparseIntArray1.append(x.ConstraintOverride_constraint_referenced_ids, 74);
        sparseIntArray1.append(x.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        sparseIntArray1.append(x.ConstraintOverride_pathMotionArc, 76);
        sparseIntArray1.append(x.ConstraintOverride_layout_constraintTag, 77);
        sparseIntArray1.append(x.ConstraintOverride_visibilityMode, 78);
        sparseIntArray1.append(x.ConstraintOverride_layout_constrainedWidth, 80);
        sparseIntArray1.append(x.ConstraintOverride_layout_constrainedHeight, 81);
        sparseIntArray1.append(x.ConstraintOverride_polarRelativeTo, 82);
        sparseIntArray1.append(x.ConstraintOverride_transformPivotTarget, 83);
        sparseIntArray1.append(x.ConstraintOverride_quantizeMotionSteps, 84);
        sparseIntArray1.append(x.ConstraintOverride_quantizeMotionPhase, 85);
        sparseIntArray1.append(x.ConstraintOverride_quantizeMotionInterpolator, 86);
        sparseIntArray1.append(x.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public r() {
        super();
        this.derivedState = "";
        this.b = new String[0];
        this.mRotate = 0;
        this.c = new HashMap();
        this.d = true;
        this.e = new HashMap();
    }

    public final void a(ConstraintAttribute.AttributeType constraintAttribute$AttributeType0, String[] arr_s) {
        for(int v = 0; v < arr_s.length; ++v) {
            HashMap hashMap0 = this.c;
            if(hashMap0.containsKey(arr_s[v])) {
                a a0 = (a)hashMap0.get(arr_s[v]);
                if(a0 != null && a0.getType() != constraintAttribute$AttributeType0) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + a0.getType().name());
                }
            }
            else {
                a a1 = new a(arr_s[v], constraintAttribute$AttributeType0);
                hashMap0.put(arr_s[v], a1);
            }
        }
    }

    public void addColorAttributes(String[] arr_s) {
        this.a(ConstraintAttribute.AttributeType.COLOR_TYPE, arr_s);
    }

    public void addFloatAttributes(String[] arr_s) {
        this.a(ConstraintAttribute.AttributeType.FLOAT_TYPE, arr_s);
    }

    public void addIntAttributes(String[] arr_s) {
        this.a(ConstraintAttribute.AttributeType.INT_TYPE, arr_s);
    }

    public void addStringAttributes(String[] arr_s) {
        this.a(ConstraintAttribute.AttributeType.STRING_TYPE, arr_s);
    }

    public void addToHorizontalChain(int v, int v1, int v2) {
        this.connect(v, 1, v1, (v1 == 0 ? 1 : 2), 0);
        this.connect(v, 2, v2, (v2 == 0 ? 2 : 1), 0);
        if(v1 != 0) {
            this.connect(v1, 2, v, 1, 0);
        }
        if(v2 != 0) {
            this.connect(v2, 1, v, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int v, int v1, int v2) {
        this.connect(v, 6, v1, (v1 == 0 ? 6 : 7), 0);
        this.connect(v, 7, v2, (v2 == 0 ? 7 : 6), 0);
        if(v1 != 0) {
            this.connect(v1, 7, v, 6, 0);
        }
        if(v2 != 0) {
            this.connect(v2, 6, v, 7, 0);
        }
    }

    public void addToVerticalChain(int v, int v1, int v2) {
        this.connect(v, 3, v1, (v1 == 0 ? 3 : 4), 0);
        this.connect(v, 4, v2, (v2 == 0 ? 4 : 3), 0);
        if(v1 != 0) {
            this.connect(v1, 4, v, 3, 0);
        }
        if(v2 != 0) {
            this.connect(v2, 3, v, 4, 0);
        }
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout0) {
        int v = constraintLayout0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = constraintLayout0.getChildAt(v1);
            int v2 = view0.getId();
            HashMap hashMap0 = this.e;
            if(hashMap0.containsKey(v2)) {
                if(this.d && v2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if(hashMap0.containsKey(v2)) {
                    l l0 = (l)hashMap0.get(v2);
                    if(l0 != null) {
                        a.setAttributes(view0, l0.mCustomConstraints);
                    }
                }
            }
            else {
                Log.w("ConstraintSet", "id unknown " + b.getName(view0));
            }
        }
    }

    public void applyDeltaFrom(r r0) {
        for(Object object0: r0.e.values()) {
            l l0 = (l)object0;
            if(l0.c == null) {
            }
            else if(l0.b == null) {
                l l1 = this.getConstraint(l0.a);
                l0.c.e(l1);
            }
            else {
                for(Object object1: this.e.keySet()) {
                    l l2 = this.getConstraint(((int)(((Integer)object1))));
                    String s = l2.layout.mConstraintTag;
                    if(s != null && l0.b.matches(s)) {
                        l0.c.e(l2);
                        HashMap hashMap0 = (HashMap)l0.mCustomConstraints.clone();
                        l2.mCustomConstraints.putAll(hashMap0);
                    }
                }
            }
        }
    }

    public void applyTo(ConstraintLayout constraintLayout0) {
        this.b(constraintLayout0, true);
        constraintLayout0.setConstraintSet(null);
        constraintLayout0.requestLayout();
    }

    public void applyToHelper(androidx.constraintlayout.widget.b b0, f f0, e e0, SparseArray sparseArray0) {
        int v = b0.getId();
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(v)) {
            l l0 = (l)hashMap0.get(v);
            if(l0 != null && f0 instanceof m) {
                b0.loadParameters(l0, ((m)f0), e0, sparseArray0);
            }
        }
    }

    public void applyToLayoutParams(int v, e e0) {
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(v)) {
            l l0 = (l)hashMap0.get(v);
            if(l0 != null) {
                l0.applyTo(e0);
            }
        }
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout0) {
        this.b(constraintLayout0, false);
        constraintLayout0.setConstraintSet(null);
    }

    public final void b(ConstraintLayout constraintLayout0, boolean z) {
        int v = constraintLayout0.getChildCount();
        HashMap hashMap0 = this.e;
        HashSet hashSet0 = new HashSet(hashMap0.keySet());
        for(int v2 = 0; v2 < v; ++v2) {
            View view0 = constraintLayout0.getChildAt(v2);
            int v3 = view0.getId();
            if(hashMap0.containsKey(v3)) {
                if(this.d && v3 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if(v3 != -1) {
                    if(hashMap0.containsKey(v3)) {
                        hashSet0.remove(v3);
                        l l0 = (l)hashMap0.get(v3);
                        if(l0 != null) {
                            if(view0 instanceof Barrier) {
                                l0.layout.mHelperType = 1;
                                ((Barrier)view0).setId(v3);
                                ((Barrier)view0).setType(l0.layout.mBarrierDirection);
                                ((Barrier)view0).setMargin(l0.layout.mBarrierMargin);
                                ((Barrier)view0).setAllowsGoneWidget(l0.layout.mBarrierAllowsGoneWidgets);
                                androidx.constraintlayout.widget.m m0 = l0.layout;
                                int[] arr_v = m0.mReferenceIds;
                                if(arr_v == null) {
                                    String s = m0.mReferenceIdString;
                                    if(s != null) {
                                        m0.mReferenceIds = r.c(((Barrier)view0), s);
                                        ((Barrier)view0).setReferencedIds(l0.layout.mReferenceIds);
                                    }
                                }
                                else {
                                    ((Barrier)view0).setReferencedIds(arr_v);
                                }
                            }
                            e e0 = (e)view0.getLayoutParams();
                            e0.validate();
                            l0.applyTo(e0);
                            if(z) {
                                a.setAttributes(view0, l0.mCustomConstraints);
                            }
                            view0.setLayoutParams(e0);
                            o o0 = l0.propertySet;
                            if(o0.mVisibilityMode == 0) {
                                view0.setVisibility(o0.visibility);
                            }
                            view0.setAlpha(l0.propertySet.alpha);
                            view0.setRotation(l0.transform.rotation);
                            view0.setRotationX(l0.transform.rotationX);
                            view0.setRotationY(l0.transform.rotationY);
                            view0.setScaleX(l0.transform.scaleX);
                            view0.setScaleY(l0.transform.scaleY);
                            p p0 = l0.transform;
                            if(p0.transformPivotTarget == -1) {
                                if(!Float.isNaN(p0.transformPivotX)) {
                                    view0.setPivotX(l0.transform.transformPivotX);
                                }
                                if(!Float.isNaN(l0.transform.transformPivotY)) {
                                    view0.setPivotY(l0.transform.transformPivotY);
                                }
                            }
                            else {
                                View view1 = ((View)view0.getParent()).findViewById(l0.transform.transformPivotTarget);
                                if(view1 != null) {
                                    int v4 = view1.getTop();
                                    float f = ((float)(view1.getBottom() + v4)) / 2.0f;
                                    int v5 = view1.getLeft();
                                    float f1 = ((float)(view1.getRight() + v5)) / 2.0f;
                                    if(view0.getRight() - view0.getLeft() > 0 && view0.getBottom() - view0.getTop() > 0) {
                                        float f2 = f1 - ((float)view0.getLeft());
                                        float f3 = f - ((float)view0.getTop());
                                        view0.setPivotX(f2);
                                        view0.setPivotY(f3);
                                    }
                                }
                            }
                            view0.setTranslationX(l0.transform.translationX);
                            view0.setTranslationY(l0.transform.translationY);
                            view0.setTranslationZ(l0.transform.translationZ);
                            p p1 = l0.transform;
                            if(p1.applyElevation) {
                                view0.setElevation(p1.elevation);
                            }
                        }
                    }
                    else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + v3);
                    }
                }
            }
            else {
                Log.w("ConstraintSet", "id unknown " + b.getName(view0));
            }
        }
        for(Object object0: hashSet0) {
            Integer integer0 = (Integer)object0;
            l l1 = (l)hashMap0.get(integer0);
            if(l1 != null) {
                if(l1.layout.mHelperType == 1) {
                    Barrier barrier0 = new Barrier(constraintLayout0.getContext());
                    barrier0.setId(((int)integer0));
                    androidx.constraintlayout.widget.m m1 = l1.layout;
                    int[] arr_v1 = m1.mReferenceIds;
                    if(arr_v1 == null) {
                        String s1 = m1.mReferenceIdString;
                        if(s1 != null) {
                            m1.mReferenceIds = r.c(barrier0, s1);
                            barrier0.setReferencedIds(l1.layout.mReferenceIds);
                        }
                    }
                    else {
                        barrier0.setReferencedIds(arr_v1);
                    }
                    barrier0.setType(l1.layout.mBarrierDirection);
                    barrier0.setMargin(l1.layout.mBarrierMargin);
                    e e1 = constraintLayout0.generateDefaultLayoutParams();
                    barrier0.validateParams();
                    l1.applyTo(e1);
                    constraintLayout0.addView(barrier0, e1);
                }
                if(l1.layout.mIsGuideline) {
                    Guideline guideline0 = new Guideline(constraintLayout0.getContext());
                    guideline0.setId(((int)integer0));
                    e e2 = constraintLayout0.generateDefaultLayoutParams();
                    l1.applyTo(e2);
                    constraintLayout0.addView(guideline0, e2);
                }
            }
        }
        for(int v1 = 0; v1 < v; ++v1) {
            View view2 = constraintLayout0.getChildAt(v1);
            if(view2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b)view2).f(constraintLayout0);
            }
        }
    }

    public static l buildDelta(Context context0, XmlPullParser xmlPullParser0) {
        AttributeSet attributeSet0 = Xml.asAttributeSet(xmlPullParser0);
        l l0 = new l();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.ConstraintOverride);
        r.j(l0, typedArray0);
        typedArray0.recycle();
        return l0;
    }

    public static int[] c(Barrier barrier0, String s) {
        int v2;
        String[] arr_s = s.split(",");
        Context context0 = barrier0.getContext();
        int[] arr_v = new int[arr_s.length];
        int v = 0;
        int v1;
        for(v1 = 0; v < arr_s.length; ++v1) {
            String s1 = arr_s[v].trim();
            try {
                v2 = 0;
                v2 = w.class.getField(s1).getInt(null);
            }
            catch(Exception unused_ex) {
            }
            if(v2 == 0) {
                v2 = context0.getResources().getIdentifier(s1, "id", context0.getPackageName());
            }
            if(v2 == 0 && barrier0.isInEditMode() && barrier0.getParent() instanceof ConstraintLayout) {
                Object object0 = ((ConstraintLayout)barrier0.getParent()).getDesignInformation(0, s1);
                if(object0 != null && object0 instanceof Integer) {
                    v2 = (int)(((Integer)object0));
                }
            }
            arr_v[v1] = v2;
            ++v;
        }
        return v1 == arr_s.length ? arr_v : Arrays.copyOf(arr_v, v1);
    }

    public void center(int v, int v1, int v2, int v3, int v4, int v5, int v6, float f) {
        if(v3 < 0 || v6 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if(f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        HashMap hashMap0 = this.e;
        switch(v2) {
            case 1: 
            case 2: {
                this.connect(v, 1, v1, v2, v3);
                this.connect(v, 2, v4, v5, v6);
                l l1 = (l)hashMap0.get(v);
                if(l1 != null) {
                    l1.layout.horizontalBias = f;
                    return;
                }
                break;
            }
            case 6: 
            case 7: {
                this.connect(v, 6, v1, v2, v3);
                this.connect(v, 7, v4, v5, v6);
                l l2 = (l)hashMap0.get(v);
                if(l2 != null) {
                    l2.layout.horizontalBias = f;
                    return;
                }
                break;
            }
            default: {
                this.connect(v, 3, v1, v2, v3);
                this.connect(v, 4, v4, v5, v6);
                l l0 = (l)hashMap0.get(v);
                if(l0 != null) {
                    l0.layout.verticalBias = f;
                }
            }
        }
    }

    public void centerHorizontally(int v, int v1) {
        if(v1 == 0) {
            this.center(v, 0, 1, 0, 0, 2, 0, 0.5f);
            return;
        }
        this.center(v, v1, 2, 0, v1, 1, 0, 0.5f);
    }

    public void centerHorizontally(int v, int v1, int v2, int v3, int v4, int v5, int v6, float f) {
        this.connect(v, 1, v1, v2, v3);
        this.connect(v, 2, v4, v5, v6);
        l l0 = (l)this.e.get(v);
        if(l0 != null) {
            l0.layout.horizontalBias = f;
        }
    }

    public void centerHorizontallyRtl(int v, int v1) {
        if(v1 == 0) {
            this.center(v, 0, 6, 0, 0, 7, 0, 0.5f);
            return;
        }
        this.center(v, v1, 7, 0, v1, 6, 0, 0.5f);
    }

    public void centerHorizontallyRtl(int v, int v1, int v2, int v3, int v4, int v5, int v6, float f) {
        this.connect(v, 6, v1, v2, v3);
        this.connect(v, 7, v4, v5, v6);
        l l0 = (l)this.e.get(v);
        if(l0 != null) {
            l0.layout.horizontalBias = f;
        }
    }

    public void centerVertically(int v, int v1) {
        if(v1 == 0) {
            this.center(v, 0, 3, 0, 0, 4, 0, 0.5f);
            return;
        }
        this.center(v, v1, 4, 0, v1, 3, 0, 0.5f);
    }

    public void centerVertically(int v, int v1, int v2, int v3, int v4, int v5, int v6, float f) {
        this.connect(v, 3, v1, v2, v3);
        this.connect(v, 4, v4, v5, v6);
        l l0 = (l)this.e.get(v);
        if(l0 != null) {
            l0.layout.verticalBias = f;
        }
    }

    public void clear(int v) {
        this.e.remove(v);
    }

    public void clear(int v, int v1) {
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(v)) {
            l l0 = (l)hashMap0.get(v);
            if(l0 == null) {
                return;
            }
            switch(v1) {
                case 1: {
                    l0.layout.leftToRight = -1;
                    l0.layout.leftToLeft = -1;
                    l0.layout.leftMargin = -1;
                    l0.layout.goneLeftMargin = 0x80000000;
                    break;
                }
                case 2: {
                    l0.layout.rightToRight = -1;
                    l0.layout.rightToLeft = -1;
                    l0.layout.rightMargin = -1;
                    l0.layout.goneRightMargin = 0x80000000;
                    return;
                }
                case 3: {
                    l0.layout.topToBottom = -1;
                    l0.layout.topToTop = -1;
                    l0.layout.topMargin = 0;
                    l0.layout.goneTopMargin = 0x80000000;
                    return;
                }
                case 4: {
                    l0.layout.bottomToTop = -1;
                    l0.layout.bottomToBottom = -1;
                    l0.layout.bottomMargin = 0;
                    l0.layout.goneBottomMargin = 0x80000000;
                    return;
                }
                case 5: {
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                    l0.layout.baselineMargin = 0;
                    l0.layout.goneBaselineMargin = 0x80000000;
                    return;
                }
                case 6: {
                    l0.layout.startToEnd = -1;
                    l0.layout.startToStart = -1;
                    l0.layout.startMargin = 0;
                    l0.layout.goneStartMargin = 0x80000000;
                    return;
                }
                case 7: {
                    l0.layout.endToStart = -1;
                    l0.layout.endToEnd = -1;
                    l0.layout.endMargin = 0;
                    l0.layout.goneEndMargin = 0x80000000;
                    return;
                }
                case 8: {
                    l0.layout.circleAngle = -1.0f;
                    l0.layout.circleRadius = -1;
                    l0.layout.circleConstraint = -1;
                    return;
                }
                default: {
                    throw new IllegalArgumentException("unknown constraint");
                }
            }
        }
    }

    public void clone(Context context0, int v) {
        this.clone(((ConstraintLayout)LayoutInflater.from(context0).inflate(v, null)));
    }

    public void clone(ConstraintLayout constraintLayout0) {
        int v = constraintLayout0.getChildCount();
        HashMap hashMap0 = this.e;
        hashMap0.clear();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = constraintLayout0.getChildAt(v1);
            e e0 = (e)view0.getLayoutParams();
            int v2 = view0.getId();
            if(this.d && v2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if(!hashMap0.containsKey(v2)) {
                hashMap0.put(v2, new l());
            }
            l l0 = (l)hashMap0.get(v2);
            if(l0 != null) {
                l0.mCustomConstraints = a.extractAttributes(this.c, view0);
                l0.a(v2, e0);
                l0.propertySet.visibility = view0.getVisibility();
                l0.propertySet.alpha = view0.getAlpha();
                l0.transform.rotation = view0.getRotation();
                l0.transform.rotationX = view0.getRotationX();
                l0.transform.rotationY = view0.getRotationY();
                l0.transform.scaleX = view0.getScaleX();
                l0.transform.scaleY = view0.getScaleY();
                float f = view0.getPivotX();
                float f1 = view0.getPivotY();
                if(((double)f) != 0.0 || ((double)f1) != 0.0) {
                    l0.transform.transformPivotX = f;
                    l0.transform.transformPivotY = f1;
                }
                l0.transform.translationX = view0.getTranslationX();
                l0.transform.translationY = view0.getTranslationY();
                l0.transform.translationZ = view0.getTranslationZ();
                p p0 = l0.transform;
                if(p0.applyElevation) {
                    p0.elevation = view0.getElevation();
                }
                if(view0 instanceof Barrier) {
                    l0.layout.mBarrierAllowsGoneWidgets = ((Barrier)view0).getAllowsGoneWidget();
                    l0.layout.mReferenceIds = ((Barrier)view0).getReferencedIds();
                    l0.layout.mBarrierDirection = ((Barrier)view0).getType();
                    l0.layout.mBarrierMargin = ((Barrier)view0).getMargin();
                }
            }
        }
    }

    public void clone(r r0) {
        HashMap hashMap0 = this.e;
        hashMap0.clear();
        for(Object object0: r0.e.keySet()) {
            Integer integer0 = (Integer)object0;
            l l0 = (l)r0.e.get(integer0);
            if(l0 != null) {
                hashMap0.put(integer0, l0.clone());
            }
        }
    }

    public void clone(t t0) {
        int v = t0.getChildCount();
        HashMap hashMap0 = this.e;
        hashMap0.clear();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = t0.getChildAt(v1);
            s s0 = (s)view0.getLayoutParams();
            int v2 = view0.getId();
            if(this.d && v2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if(!hashMap0.containsKey(v2)) {
                hashMap0.put(v2, new l());
            }
            l l0 = (l)hashMap0.get(v2);
            if(l0 != null) {
                if(view0 instanceof androidx.constraintlayout.widget.b) {
                    l0.b(v2, s0);
                    if(((androidx.constraintlayout.widget.b)view0) instanceof Barrier) {
                        l0.layout.mHelperType = 1;
                        l0.layout.mBarrierDirection = ((Barrier)(((androidx.constraintlayout.widget.b)view0))).getType();
                        l0.layout.mReferenceIds = ((Barrier)(((androidx.constraintlayout.widget.b)view0))).getReferencedIds();
                        l0.layout.mBarrierMargin = ((Barrier)(((androidx.constraintlayout.widget.b)view0))).getMargin();
                    }
                }
                l0.b(v2, s0);
            }
        }
    }

    public void connect(int v, int v1, int v2, int v3) {
        HashMap hashMap0 = this.e;
        if(!hashMap0.containsKey(v)) {
            hashMap0.put(v, new l());
        }
        l l0 = (l)hashMap0.get(v);
        if(l0 == null) {
            return;
        }
        switch(v1) {
            case 1: {
                if(v3 == 1) {
                    l0.layout.leftToLeft = v2;
                    l0.layout.leftToRight = -1;
                    return;
                }
                if(v3 != 2) {
                    throw new IllegalArgumentException("left to " + r.k(v3) + " undefined");
                }
                l0.layout.leftToRight = v2;
                l0.layout.leftToLeft = -1;
                return;
            }
            case 2: {
                if(v3 == 1) {
                    l0.layout.rightToLeft = v2;
                    l0.layout.rightToRight = -1;
                    return;
                }
                if(v3 != 2) {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.rightToRight = v2;
                l0.layout.rightToLeft = -1;
                return;
            }
            case 3: {
                if(v3 == 3) {
                    l0.layout.topToTop = v2;
                    l0.layout.topToBottom = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                    return;
                }
                if(v3 != 4) {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.topToBottom = v2;
                l0.layout.topToTop = -1;
                l0.layout.baselineToBaseline = -1;
                l0.layout.baselineToTop = -1;
                l0.layout.baselineToBottom = -1;
                return;
            }
            case 4: {
                if(v3 == 4) {
                    l0.layout.bottomToBottom = v2;
                    l0.layout.bottomToTop = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                    return;
                }
                if(v3 != 3) {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.bottomToTop = v2;
                l0.layout.bottomToBottom = -1;
                l0.layout.baselineToBaseline = -1;
                l0.layout.baselineToTop = -1;
                l0.layout.baselineToBottom = -1;
                return;
            }
            case 5: {
                switch(v3) {
                    case 3: {
                        l0.layout.baselineToTop = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    case 4: {
                        l0.layout.baselineToBottom = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    case 5: {
                        l0.layout.baselineToBaseline = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    default: {
                        throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                    }
                }
            }
            case 6: {
                if(v3 == 6) {
                    l0.layout.startToStart = v2;
                    l0.layout.startToEnd = -1;
                    return;
                }
                if(v3 != 7) {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.startToEnd = v2;
                l0.layout.startToStart = -1;
                return;
            }
            case 7: {
                if(v3 == 7) {
                    l0.layout.endToEnd = v2;
                    l0.layout.endToStart = -1;
                    return;
                }
                if(v3 != 6) {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.endToStart = v2;
                l0.layout.endToEnd = -1;
                return;
            }
            default: {
                throw new IllegalArgumentException(r.k(v1) + " to " + r.k(v3) + " unknown");
            }
        }
    }

    public void connect(int v, int v1, int v2, int v3, int v4) {
        HashMap hashMap0 = this.e;
        if(!hashMap0.containsKey(v)) {
            hashMap0.put(v, new l());
        }
        l l0 = (l)hashMap0.get(v);
        if(l0 == null) {
            return;
        }
        switch(v1) {
            case 1: {
                if(v3 == 1) {
                    l0.layout.leftToLeft = v2;
                    l0.layout.leftToRight = -1;
                }
                else if(v3 == 2) {
                    l0.layout.leftToRight = v2;
                    l0.layout.leftToLeft = -1;
                }
                else {
                    throw new IllegalArgumentException("Left to " + r.k(v3) + " undefined");
                }
                l0.layout.leftMargin = v4;
                return;
            }
            case 2: {
                if(v3 == 1) {
                    l0.layout.rightToLeft = v2;
                    l0.layout.rightToRight = -1;
                }
                else if(v3 == 2) {
                    l0.layout.rightToRight = v2;
                    l0.layout.rightToLeft = -1;
                }
                else {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.rightMargin = v4;
                return;
            }
            case 3: {
                if(v3 == 3) {
                    l0.layout.topToTop = v2;
                    l0.layout.topToBottom = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                }
                else if(v3 == 4) {
                    l0.layout.topToBottom = v2;
                    l0.layout.topToTop = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                }
                else {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.topMargin = v4;
                return;
            }
            case 4: {
                if(v3 == 4) {
                    l0.layout.bottomToBottom = v2;
                    l0.layout.bottomToTop = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                }
                else if(v3 == 3) {
                    l0.layout.bottomToTop = v2;
                    l0.layout.bottomToBottom = -1;
                    l0.layout.baselineToBaseline = -1;
                    l0.layout.baselineToTop = -1;
                    l0.layout.baselineToBottom = -1;
                }
                else {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.bottomMargin = v4;
                return;
            }
            case 5: {
                switch(v3) {
                    case 3: {
                        l0.layout.baselineToTop = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    case 4: {
                        l0.layout.baselineToBottom = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    case 5: {
                        l0.layout.baselineToBaseline = v2;
                        l0.layout.bottomToBottom = -1;
                        l0.layout.bottomToTop = -1;
                        l0.layout.topToTop = -1;
                        l0.layout.topToBottom = -1;
                        return;
                    }
                    default: {
                        throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                    }
                }
            }
            case 6: {
                if(v3 == 6) {
                    l0.layout.startToStart = v2;
                    l0.layout.startToEnd = -1;
                }
                else if(v3 == 7) {
                    l0.layout.startToEnd = v2;
                    l0.layout.startToStart = -1;
                }
                else {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.startMargin = v4;
                return;
            }
            case 7: {
                if(v3 == 7) {
                    l0.layout.endToEnd = v2;
                    l0.layout.endToStart = -1;
                }
                else if(v3 == 6) {
                    l0.layout.endToStart = v2;
                    l0.layout.endToEnd = -1;
                }
                else {
                    throw new IllegalArgumentException("right to " + r.k(v3) + " undefined");
                }
                l0.layout.endMargin = v4;
                return;
            }
            default: {
                throw new IllegalArgumentException(r.k(v1) + " to " + r.k(v3) + " unknown");
            }
        }
    }

    public void constrainCircle(int v, int v1, int v2, float f) {
        l l0 = this.f(v);
        l0.layout.circleConstraint = v1;
        l0.layout.circleRadius = v2;
        l0.layout.circleAngle = f;
    }

    public void constrainDefaultHeight(int v, int v1) {
        this.f(v).layout.heightDefault = v1;
    }

    public void constrainDefaultWidth(int v, int v1) {
        this.f(v).layout.widthDefault = v1;
    }

    public void constrainHeight(int v, int v1) {
        this.f(v).layout.mHeight = v1;
    }

    public void constrainMaxHeight(int v, int v1) {
        this.f(v).layout.heightMax = v1;
    }

    public void constrainMaxWidth(int v, int v1) {
        this.f(v).layout.widthMax = v1;
    }

    public void constrainMinHeight(int v, int v1) {
        this.f(v).layout.heightMin = v1;
    }

    public void constrainMinWidth(int v, int v1) {
        this.f(v).layout.widthMin = v1;
    }

    public void constrainPercentHeight(int v, float f) {
        this.f(v).layout.heightPercent = f;
    }

    public void constrainPercentWidth(int v, float f) {
        this.f(v).layout.widthPercent = f;
    }

    public void constrainWidth(int v, int v1) {
        this.f(v).layout.mWidth = v1;
    }

    public void constrainedHeight(int v, boolean z) {
        this.f(v).layout.constrainedHeight = z;
    }

    public void constrainedWidth(int v, boolean z) {
        this.f(v).layout.constrainedWidth = z;
    }

    public void create(int v, int v1) {
        l l0 = this.f(v);
        l0.layout.mIsGuideline = true;
        l0.layout.orientation = v1;
    }

    public void createBarrier(int v, int v1, int v2, int[] arr_v) {
        l l0 = this.f(v);
        l0.layout.mHelperType = 1;
        l0.layout.mBarrierDirection = v1;
        l0.layout.mBarrierMargin = v2;
        l0.layout.mIsGuideline = false;
        l0.layout.mReferenceIds = arr_v;
    }

    public void createHorizontalChain(int v, int v1, int v2, int v3, int[] arr_v, float[] arr_f, int v4) {
        this.d(v, v1, v2, v3, arr_v, arr_f, v4, 1, 2);
    }

    public void createHorizontalChainRtl(int v, int v1, int v2, int v3, int[] arr_v, float[] arr_f, int v4) {
        this.d(v, v1, v2, v3, arr_v, arr_f, v4, 6, 7);
    }

    public void createVerticalChain(int v, int v1, int v2, int v3, int[] arr_v, float[] arr_f, int v4) {
        if(arr_v.length < 2 || arr_f != null && arr_f.length != arr_v.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if(arr_f != null) {
            l l0 = this.f(arr_v[0]);
            l0.layout.verticalWeight = arr_f[0];
        }
        this.f(arr_v[0]).layout.verticalChainStyle = v4;
        this.connect(arr_v[0], 3, v, v1, 0);
        for(int v5 = 1; v5 < arr_v.length; ++v5) {
            this.connect(arr_v[v5], 3, arr_v[v5 - 1], 4, 0);
            this.connect(arr_v[v5 - 1], 4, arr_v[v5], 3, 0);
            if(arr_f != null) {
                l l1 = this.f(arr_v[v5]);
                l1.layout.verticalWeight = arr_f[v5];
            }
        }
        this.connect(arr_v[arr_v.length - 1], 4, v2, v3, 0);
    }

    public final void d(int v, int v1, int v2, int v3, int[] arr_v, float[] arr_f, int v4, int v5, int v6) {
        if(arr_v.length < 2 || arr_f != null && arr_f.length != arr_v.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if(arr_f != null) {
            l l0 = this.f(arr_v[0]);
            l0.layout.horizontalWeight = arr_f[0];
        }
        this.f(arr_v[0]).layout.horizontalChainStyle = v4;
        this.connect(arr_v[0], v5, v, v1, -1);
        for(int v7 = 1; v7 < arr_v.length; ++v7) {
            this.connect(arr_v[v7], v5, arr_v[v7 - 1], v6, -1);
            this.connect(arr_v[v7 - 1], v6, arr_v[v7], v5, -1);
            if(arr_f != null) {
                l l1 = this.f(arr_v[v7]);
                l1.layout.horizontalWeight = arr_f[v7];
            }
        }
        this.connect(arr_v[arr_v.length - 1], v6, v2, v3, -1);
    }

    public void dump(M m0, int[] arr_v) {
        HashSet hashSet0;
        HashMap hashMap0 = this.e;
        Set set0 = hashMap0.keySet();
        if(arr_v.length == 0) {
            hashSet0 = new HashSet(set0);
        }
        else {
            hashSet0 = new HashSet();
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                hashSet0.add(((int)arr_v[v1]));
            }
        }
        System.out.println(hashSet0.size() + " constraints");
        StringBuilder stringBuilder0 = new StringBuilder();
        Integer[] arr_integer = (Integer[])hashSet0.toArray(new Integer[0]);
        for(int v = 0; v < arr_integer.length; ++v) {
            Integer integer0 = arr_integer[v];
            l l0 = (l)hashMap0.get(integer0);
            if(l0 != null) {
                stringBuilder0.append("<Constraint id=");
                stringBuilder0.append(integer0);
                stringBuilder0.append(" \n");
                l0.layout.dump(m0, stringBuilder0);
                stringBuilder0.append("/>\n");
            }
        }
        System.out.println(stringBuilder0.toString());
    }

    public static l e(Context context0, AttributeSet attributeSet0, boolean z) {
        l l0 = new l();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, (z ? x.ConstraintOverride : x.Constraint));
        if(z) {
            r.j(l0, typedArray0);
        }
        else {
            int v = typedArray0.getIndexCount();
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = typedArray0.getIndex(v1);
                if(v2 != x.Constraint_android_id && x.Constraint_android_layout_marginStart != v2 && x.Constraint_android_layout_marginEnd != v2) {
                    l0.motion.mApply = true;
                    l0.layout.mApply = true;
                    l0.propertySet.mApply = true;
                    l0.transform.mApply = true;
                }
                SparseIntArray sparseIntArray0 = r.g;
                switch(sparseIntArray0.get(v2)) {
                    case 1: {
                        l0.layout.baselineToBaseline = r.g(typedArray0, v2, l0.layout.baselineToBaseline);
                        break;
                    }
                    case 2: {
                        l0.layout.bottomMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.bottomMargin);
                        break;
                    }
                    case 3: {
                        l0.layout.bottomToBottom = r.g(typedArray0, v2, l0.layout.bottomToBottom);
                        break;
                    }
                    case 4: {
                        l0.layout.bottomToTop = r.g(typedArray0, v2, l0.layout.bottomToTop);
                        break;
                    }
                    case 5: {
                        l0.layout.dimensionRatio = typedArray0.getString(v2);
                        break;
                    }
                    case 6: {
                        l0.layout.editorAbsoluteX = typedArray0.getDimensionPixelOffset(v2, l0.layout.editorAbsoluteX);
                        break;
                    }
                    case 7: {
                        l0.layout.editorAbsoluteY = typedArray0.getDimensionPixelOffset(v2, l0.layout.editorAbsoluteY);
                        break;
                    }
                    case 8: {
                        l0.layout.endMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.endMargin);
                        break;
                    }
                    case 9: {
                        l0.layout.endToEnd = r.g(typedArray0, v2, l0.layout.endToEnd);
                        break;
                    }
                    case 10: {
                        l0.layout.endToStart = r.g(typedArray0, v2, l0.layout.endToStart);
                        break;
                    }
                    case 11: {
                        l0.layout.goneBottomMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneBottomMargin);
                        break;
                    }
                    case 12: {
                        l0.layout.goneEndMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneEndMargin);
                        break;
                    }
                    case 13: {
                        l0.layout.goneLeftMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneLeftMargin);
                        break;
                    }
                    case 14: {
                        l0.layout.goneRightMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneRightMargin);
                        break;
                    }
                    case 15: {
                        l0.layout.goneStartMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneStartMargin);
                        break;
                    }
                    case 16: {
                        l0.layout.goneTopMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneTopMargin);
                        break;
                    }
                    case 17: {
                        l0.layout.guideBegin = typedArray0.getDimensionPixelOffset(v2, l0.layout.guideBegin);
                        break;
                    }
                    case 18: {
                        l0.layout.guideEnd = typedArray0.getDimensionPixelOffset(v2, l0.layout.guideEnd);
                        break;
                    }
                    case 19: {
                        l0.layout.guidePercent = typedArray0.getFloat(v2, l0.layout.guidePercent);
                        break;
                    }
                    case 20: {
                        l0.layout.horizontalBias = typedArray0.getFloat(v2, l0.layout.horizontalBias);
                        break;
                    }
                    case 21: {
                        l0.layout.mHeight = typedArray0.getLayoutDimension(v2, l0.layout.mHeight);
                        break;
                    }
                    case 22: {
                        l0.propertySet.visibility = typedArray0.getInt(v2, l0.propertySet.visibility);
                        l0.propertySet.visibility = r.f[l0.propertySet.visibility];
                        break;
                    }
                    case 23: {
                        l0.layout.mWidth = typedArray0.getLayoutDimension(v2, l0.layout.mWidth);
                        break;
                    }
                    case 24: {
                        l0.layout.leftMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.leftMargin);
                        break;
                    }
                    case 25: {
                        l0.layout.leftToLeft = r.g(typedArray0, v2, l0.layout.leftToLeft);
                        break;
                    }
                    case 26: {
                        l0.layout.leftToRight = r.g(typedArray0, v2, l0.layout.leftToRight);
                        break;
                    }
                    case 27: {
                        l0.layout.orientation = typedArray0.getInt(v2, l0.layout.orientation);
                        break;
                    }
                    case 28: {
                        l0.layout.rightMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.rightMargin);
                        break;
                    }
                    case 29: {
                        l0.layout.rightToLeft = r.g(typedArray0, v2, l0.layout.rightToLeft);
                        break;
                    }
                    case 30: {
                        l0.layout.rightToRight = r.g(typedArray0, v2, l0.layout.rightToRight);
                        break;
                    }
                    case 0x1F: {
                        l0.layout.startMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.startMargin);
                        break;
                    }
                    case 0x20: {
                        l0.layout.startToEnd = r.g(typedArray0, v2, l0.layout.startToEnd);
                        break;
                    }
                    case 33: {
                        l0.layout.startToStart = r.g(typedArray0, v2, l0.layout.startToStart);
                        break;
                    }
                    case 34: {
                        l0.layout.topMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.topMargin);
                        break;
                    }
                    case 35: {
                        l0.layout.topToBottom = r.g(typedArray0, v2, l0.layout.topToBottom);
                        break;
                    }
                    case 36: {
                        l0.layout.topToTop = r.g(typedArray0, v2, l0.layout.topToTop);
                        break;
                    }
                    case 37: {
                        l0.layout.verticalBias = typedArray0.getFloat(v2, l0.layout.verticalBias);
                        break;
                    }
                    case 38: {
                        l0.a = typedArray0.getResourceId(v2, l0.a);
                        break;
                    }
                    case 39: {
                        l0.layout.horizontalWeight = typedArray0.getFloat(v2, l0.layout.horizontalWeight);
                        break;
                    }
                    case 40: {
                        l0.layout.verticalWeight = typedArray0.getFloat(v2, l0.layout.verticalWeight);
                        break;
                    }
                    case 41: {
                        l0.layout.horizontalChainStyle = typedArray0.getInt(v2, l0.layout.horizontalChainStyle);
                        break;
                    }
                    case 42: {
                        l0.layout.verticalChainStyle = typedArray0.getInt(v2, l0.layout.verticalChainStyle);
                        break;
                    }
                    case 43: {
                        l0.propertySet.alpha = typedArray0.getFloat(v2, l0.propertySet.alpha);
                        break;
                    }
                    case 44: {
                        l0.transform.applyElevation = true;
                        l0.transform.elevation = typedArray0.getDimension(v2, l0.transform.elevation);
                        break;
                    }
                    case 45: {
                        l0.transform.rotationX = typedArray0.getFloat(v2, l0.transform.rotationX);
                        break;
                    }
                    case 46: {
                        l0.transform.rotationY = typedArray0.getFloat(v2, l0.transform.rotationY);
                        break;
                    }
                    case 0x2F: {
                        l0.transform.scaleX = typedArray0.getFloat(v2, l0.transform.scaleX);
                        break;
                    }
                    case 0x30: {
                        l0.transform.scaleY = typedArray0.getFloat(v2, l0.transform.scaleY);
                        break;
                    }
                    case 49: {
                        l0.transform.transformPivotX = typedArray0.getDimension(v2, l0.transform.transformPivotX);
                        break;
                    }
                    case 50: {
                        l0.transform.transformPivotY = typedArray0.getDimension(v2, l0.transform.transformPivotY);
                        break;
                    }
                    case 51: {
                        l0.transform.translationX = typedArray0.getDimension(v2, l0.transform.translationX);
                        break;
                    }
                    case 52: {
                        l0.transform.translationY = typedArray0.getDimension(v2, l0.transform.translationY);
                        break;
                    }
                    case 53: {
                        l0.transform.translationZ = typedArray0.getDimension(v2, l0.transform.translationZ);
                        break;
                    }
                    case 54: {
                        l0.layout.widthDefault = typedArray0.getInt(v2, l0.layout.widthDefault);
                        break;
                    }
                    case 55: {
                        l0.layout.heightDefault = typedArray0.getInt(v2, l0.layout.heightDefault);
                        break;
                    }
                    case 56: {
                        l0.layout.widthMax = typedArray0.getDimensionPixelSize(v2, l0.layout.widthMax);
                        break;
                    }
                    case 57: {
                        l0.layout.heightMax = typedArray0.getDimensionPixelSize(v2, l0.layout.heightMax);
                        break;
                    }
                    case 58: {
                        l0.layout.widthMin = typedArray0.getDimensionPixelSize(v2, l0.layout.widthMin);
                        break;
                    }
                    case 59: {
                        l0.layout.heightMin = typedArray0.getDimensionPixelSize(v2, l0.layout.heightMin);
                        break;
                    }
                    case 60: {
                        l0.transform.rotation = typedArray0.getFloat(v2, l0.transform.rotation);
                        break;
                    }
                    case 61: {
                        l0.layout.circleConstraint = r.g(typedArray0, v2, l0.layout.circleConstraint);
                        break;
                    }
                    case 62: {
                        l0.layout.circleRadius = typedArray0.getDimensionPixelSize(v2, l0.layout.circleRadius);
                        break;
                    }
                    case 0x3F: {
                        l0.layout.circleAngle = typedArray0.getFloat(v2, l0.layout.circleAngle);
                        break;
                    }
                    case 0x40: {
                        l0.motion.mAnimateRelativeTo = r.g(typedArray0, v2, l0.motion.mAnimateRelativeTo);
                        break;
                    }
                    case 65: {
                        if(typedArray0.peekValue(v2).type == 3) {
                            l0.motion.mTransitionEasing = typedArray0.getString(v2);
                        }
                        else {
                            String[] arr_s = g.NAMED_EASING;
                            l0.motion.mTransitionEasing = arr_s[typedArray0.getInteger(v2, 0)];
                        }
                        break;
                    }
                    case 66: {
                        l0.motion.mDrawPath = typedArray0.getInt(v2, 0);
                        break;
                    }
                    case 67: {
                        l0.motion.mPathRotate = typedArray0.getFloat(v2, l0.motion.mPathRotate);
                        break;
                    }
                    case 68: {
                        l0.propertySet.mProgress = typedArray0.getFloat(v2, l0.propertySet.mProgress);
                        break;
                    }
                    case 69: {
                        l0.layout.widthPercent = typedArray0.getFloat(v2, 1.0f);
                        break;
                    }
                    case 70: {
                        l0.layout.heightPercent = typedArray0.getFloat(v2, 1.0f);
                        break;
                    }
                    case 71: {
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    }
                    case 72: {
                        l0.layout.mBarrierDirection = typedArray0.getInt(v2, l0.layout.mBarrierDirection);
                        break;
                    }
                    case 73: {
                        l0.layout.mBarrierMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.mBarrierMargin);
                        break;
                    }
                    case 74: {
                        l0.layout.mReferenceIdString = typedArray0.getString(v2);
                        break;
                    }
                    case 75: {
                        l0.layout.mBarrierAllowsGoneWidgets = typedArray0.getBoolean(v2, l0.layout.mBarrierAllowsGoneWidgets);
                        break;
                    }
                    case 76: {
                        l0.motion.mPathMotionArc = typedArray0.getInt(v2, l0.motion.mPathMotionArc);
                        break;
                    }
                    case 77: {
                        l0.layout.mConstraintTag = typedArray0.getString(v2);
                        break;
                    }
                    case 78: {
                        l0.propertySet.mVisibilityMode = typedArray0.getInt(v2, l0.propertySet.mVisibilityMode);
                        break;
                    }
                    case 0x4F: {
                        l0.motion.mMotionStagger = typedArray0.getFloat(v2, l0.motion.mMotionStagger);
                        break;
                    }
                    case 80: {
                        l0.layout.constrainedWidth = typedArray0.getBoolean(v2, l0.layout.constrainedWidth);
                        break;
                    }
                    case 81: {
                        l0.layout.constrainedHeight = typedArray0.getBoolean(v2, l0.layout.constrainedHeight);
                        break;
                    }
                    case 82: {
                        l0.motion.mAnimateCircleAngleTo = typedArray0.getInteger(v2, l0.motion.mAnimateCircleAngleTo);
                        break;
                    }
                    case 83: {
                        l0.transform.transformPivotTarget = r.g(typedArray0, v2, l0.transform.transformPivotTarget);
                        break;
                    }
                    case 84: {
                        l0.motion.mQuantizeMotionSteps = typedArray0.getInteger(v2, l0.motion.mQuantizeMotionSteps);
                        break;
                    }
                    case 85: {
                        l0.motion.mQuantizeMotionPhase = typedArray0.getFloat(v2, l0.motion.mQuantizeMotionPhase);
                        break;
                    }
                    case 86: {
                        int v3 = typedArray0.peekValue(v2).type;
                        if(v3 == 1) {
                            l0.motion.mQuantizeInterpolatorID = typedArray0.getResourceId(v2, -1);
                            n n0 = l0.motion;
                            if(n0.mQuantizeInterpolatorID != -1) {
                                n0.mQuantizeInterpolatorType = -2;
                            }
                        }
                        else if(v3 == 3) {
                            l0.motion.mQuantizeInterpolatorString = typedArray0.getString(v2);
                            if(l0.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                                l0.motion.mQuantizeInterpolatorID = typedArray0.getResourceId(v2, -1);
                                l0.motion.mQuantizeInterpolatorType = -2;
                            }
                            else {
                                l0.motion.mQuantizeInterpolatorType = -1;
                            }
                        }
                        else {
                            l0.motion.mQuantizeInterpolatorType = typedArray0.getInteger(v2, l0.motion.mQuantizeInterpolatorID);
                        }
                        break;
                    }
                    case 87: {
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                        break;
                    }
                    case 91: {
                        l0.layout.baselineToTop = r.g(typedArray0, v2, l0.layout.baselineToTop);
                        break;
                    }
                    case 92: {
                        l0.layout.baselineToBottom = r.g(typedArray0, v2, l0.layout.baselineToBottom);
                        break;
                    }
                    case 93: {
                        l0.layout.baselineMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.baselineMargin);
                        break;
                    }
                    case 94: {
                        l0.layout.goneBaselineMargin = typedArray0.getDimensionPixelSize(v2, l0.layout.goneBaselineMargin);
                        break;
                    }
                    case 0x5F: {
                        r.h(l0.layout, typedArray0, v2, 0);
                        break;
                    }
                    case 0x60: {
                        r.h(l0.layout, typedArray0, v2, 1);
                        break;
                    }
                    case 97: {
                        l0.layout.mWrapBehavior = typedArray0.getInt(v2, l0.layout.mWrapBehavior);
                        break;
                    }
                    default: {
                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                    }
                }
            }
            androidx.constraintlayout.widget.m m0 = l0.layout;
            if(m0.mReferenceIdString != null) {
                m0.mReferenceIds = null;
            }
        }
        typedArray0.recycle();
        return l0;
    }

    public final l f(int v) {
        HashMap hashMap0 = this.e;
        if(!hashMap0.containsKey(v)) {
            hashMap0.put(v, new l());
        }
        return (l)hashMap0.get(v);
    }

    public static int g(TypedArray typedArray0, int v, int v1) {
        int v2 = typedArray0.getResourceId(v, v1);
        return v2 == -1 ? typedArray0.getInt(v, -1) : v2;
    }

    public boolean getApplyElevation(int v) {
        return this.f(v).transform.applyElevation;
    }

    // 去混淆评级： 低(20)
    public l getConstraint(int v) {
        return this.e.containsKey(v) ? ((l)this.e.get(v)) : null;
    }

    public HashMap getCustomAttributeSet() {
        return this.c;
    }

    public int getHeight(int v) {
        return this.f(v).layout.mHeight;
    }

    public int[] getKnownIds() {
        Integer[] arr_integer = (Integer[])this.e.keySet().toArray(new Integer[0]);
        int[] arr_v = new int[arr_integer.length];
        for(int v = 0; v < arr_integer.length; ++v) {
            arr_v[v] = (int)arr_integer[v];
        }
        return arr_v;
    }

    public l getParameters(int v) {
        return this.f(v);
    }

    public int[] getReferencedIds(int v) {
        int[] arr_v = this.f(v).layout.mReferenceIds;
        return arr_v == null ? new int[0] : Arrays.copyOf(arr_v, arr_v.length);
    }

    public String[] getStateLabels() {
        return (String[])Arrays.copyOf(this.b, this.b.length);
    }

    public int getVisibility(int v) {
        return this.f(v).propertySet.visibility;
    }

    public int getVisibilityMode(int v) {
        return this.f(v).propertySet.mVisibilityMode;
    }

    public int getWidth(int v) {
        return this.f(v).layout.mWidth;
    }

    public static void h(Object object0, TypedArray typedArray0, int v, int v1) {
        if(object0 == null) {
            return;
        }
        boolean z = true;
        int v2 = 0;
        switch(typedArray0.peekValue(v).type) {
            case 3: {
                String s = typedArray0.getString(v);
                if(s != null) {
                    int v3 = s.indexOf(61);
                    if(v3 > 0 && v3 < s.length() - 1) {
                        String s1 = s.substring(0, v3);
                        String s2 = s.substring(v3 + 1);
                        if(s2.length() > 0) {
                            String s3 = s1.trim();
                            String s4 = s2.trim();
                            if("ratio".equalsIgnoreCase(s3)) {
                                if(object0 instanceof e) {
                                    if(v1 == 0) {
                                        ((e)object0).width = 0;
                                    }
                                    else {
                                        ((e)object0).height = 0;
                                    }
                                    r.i(((e)object0), s4);
                                    return;
                                }
                                if(object0 instanceof androidx.constraintlayout.widget.m) {
                                    ((androidx.constraintlayout.widget.m)object0).dimensionRatio = s4;
                                    return;
                                }
                                if(object0 instanceof k) {
                                    ((k)object0).c(5, s4);
                                    return;
                                }
                            }
                            else if("weight".equalsIgnoreCase(s3)) {
                                try {
                                    float f = Float.parseFloat(s4);
                                    if(object0 instanceof e) {
                                        if(v1 == 0) {
                                            ((e)object0).width = 0;
                                            ((e)object0).horizontalWeight = f;
                                            return;
                                        }
                                        ((e)object0).height = 0;
                                        ((e)object0).verticalWeight = f;
                                        return;
                                    }
                                    if(object0 instanceof androidx.constraintlayout.widget.m) {
                                        if(v1 == 0) {
                                            ((androidx.constraintlayout.widget.m)object0).mWidth = 0;
                                            ((androidx.constraintlayout.widget.m)object0).horizontalWeight = f;
                                            return;
                                        }
                                        ((androidx.constraintlayout.widget.m)object0).mHeight = 0;
                                        ((androidx.constraintlayout.widget.m)object0).verticalWeight = f;
                                        return;
                                    }
                                    if(object0 instanceof k) {
                                        if(v1 == 0) {
                                            ((k)object0).b(23, 0);
                                            ((k)object0).a(39, f);
                                            return;
                                        }
                                        ((k)object0).b(21, 0);
                                        ((k)object0).a(40, f);
                                        return;
                                    }
                                }
                                catch(NumberFormatException unused_ex) {
                                }
                            }
                            else if("parent".equalsIgnoreCase(s3)) {
                                try {
                                    float f1 = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(s4)));
                                    if(object0 instanceof e) {
                                        if(v1 == 0) {
                                            ((e)object0).width = 0;
                                            ((e)object0).matchConstraintPercentWidth = f1;
                                            ((e)object0).matchConstraintDefaultWidth = 2;
                                            return;
                                        }
                                        ((e)object0).height = 0;
                                        ((e)object0).matchConstraintPercentHeight = f1;
                                        ((e)object0).matchConstraintDefaultHeight = 2;
                                        return;
                                    }
                                    if(object0 instanceof androidx.constraintlayout.widget.m) {
                                        if(v1 == 0) {
                                            ((androidx.constraintlayout.widget.m)object0).mWidth = 0;
                                            ((androidx.constraintlayout.widget.m)object0).widthPercent = f1;
                                            ((androidx.constraintlayout.widget.m)object0).widthDefault = 2;
                                            return;
                                        }
                                        ((androidx.constraintlayout.widget.m)object0).mHeight = 0;
                                        ((androidx.constraintlayout.widget.m)object0).heightPercent = f1;
                                        ((androidx.constraintlayout.widget.m)object0).heightDefault = 2;
                                        return;
                                    }
                                    if(object0 instanceof k) {
                                        if(v1 == 0) {
                                            ((k)object0).b(23, 0);
                                            ((k)object0).b(54, 2);
                                            return;
                                        }
                                        ((k)object0).b(21, 0);
                                        ((k)object0).b(55, 2);
                                    }
                                    return;
                                }
                                catch(NumberFormatException unused_ex) {
                                }
                            }
                        }
                    }
                }
                return;
            label_85:
                int v4 = typedArray0.getInt(v, 0);
                if(v4 == -4) {
                    v2 = -2;
                }
                else {
                    switch(v4) {
                        case -3: {
                            z = false;
                            break;
                        }
                        case -2: {
                            z = false;
                            v2 = -2;
                            break;
                        }
                        default: {
                            if(v4 == -1) {
                                z = false;
                                v2 = -1;
                            }
                            else {
                                z = false;
                            }
                        }
                    }
                }
                break;
            }
            case 5: {
                z = false;
                v2 = typedArray0.getDimensionPixelSize(v, 0);
                break;
            }
            default: {
                goto label_85;
            }
        }
        if(object0 instanceof e) {
            if(v1 == 0) {
                ((e)object0).width = v2;
                ((e)object0).constrainedWidth = z;
                return;
            }
            ((e)object0).height = v2;
            ((e)object0).constrainedHeight = z;
            return;
        }
        if(object0 instanceof androidx.constraintlayout.widget.m) {
            if(v1 == 0) {
                ((androidx.constraintlayout.widget.m)object0).mWidth = v2;
                ((androidx.constraintlayout.widget.m)object0).constrainedWidth = z;
                return;
            }
            ((androidx.constraintlayout.widget.m)object0).mHeight = v2;
            ((androidx.constraintlayout.widget.m)object0).constrainedHeight = z;
            return;
        }
        if(object0 instanceof k) {
            if(v1 == 0) {
                ((k)object0).b(23, v2);
                ((k)object0).d(80, z);
                return;
            }
            ((k)object0).b(21, v2);
            ((k)object0).d(81, z);
        }
    }

    public static void i(e e0, String s) {
        float f = NaNf;
        int v = -1;
        if(s != null) {
            int v1 = s.length();
            int v2 = s.indexOf(44);
            int v3 = 0;
            if(v2 > 0 && v2 < v1 - 1) {
                String s1 = s.substring(0, v2);
                if(s1.equalsIgnoreCase("W")) {
                    v = 0;
                }
                else if(s1.equalsIgnoreCase("H")) {
                    v = 1;
                }
                v3 = v2 + 1;
            }
            int v4 = s.indexOf(58);
            if(v4 < 0 || v4 >= v1 - 1) {
                String s4 = s.substring(v3);
                if(s4.length() > 0) {
                    try {
                        f = Float.parseFloat(s4);
                        e0.dimensionRatio = s;
                        e0.mDimensionRatioValue = f;
                        e0.mDimensionRatioSide = v;
                        return;
                    }
                    catch(NumberFormatException unused_ex) {
                    }
                }
            }
            else {
                String s2 = s.substring(v3, v4);
                String s3 = s.substring(v4 + 1);
                if(s2.length() > 0 && s3.length() > 0) {
                    try {
                        float f1 = Float.parseFloat(s2);
                        float f2 = Float.parseFloat(s3);
                        if(f1 > 0.0f && f2 > 0.0f) {
                            f = v == 1 ? Math.abs(f2 / f1) : Math.abs(f1 / f2);
                        }
                    }
                    catch(NumberFormatException unused_ex) {
                    }
                }
            }
        }
        e0.dimensionRatio = s;
        e0.mDimensionRatioValue = f;
        e0.mDimensionRatioSide = v;
    }

    public boolean isForceId() {
        return this.d;
    }

    public boolean isValidateOnParse() {
        return this.a;
    }

    public static void j(l l0, TypedArray typedArray0) {
        int v = typedArray0.getIndexCount();
        k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        k0.a = new int[10];
        k0.b = new int[10];
        k0.c = 0;
        k0.d = new int[10];
        k0.e = new float[10];
        k0.f = 0;
        k0.g = new int[5];
        k0.h = new String[5];
        k0.i = 0;
        k0.j = new int[4];
        k0.k = new boolean[4];
        k0.l = 0;
        l0.c = k0;
        l0.motion.mApply = false;
        l0.layout.mApply = false;
        l0.propertySet.mApply = false;
        l0.transform.mApply = false;
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            int v3 = r.h.get(v2);
            SparseIntArray sparseIntArray0 = r.g;
            switch(v3) {
                case 2: {
                    k0.b(2, typedArray0.getDimensionPixelSize(v2, l0.layout.bottomMargin));
                    break;
                }
                case 5: {
                    k0.c(5, typedArray0.getString(v2));
                    break;
                }
                case 6: {
                    k0.b(6, typedArray0.getDimensionPixelOffset(v2, l0.layout.editorAbsoluteX));
                    break;
                }
                case 7: {
                    k0.b(7, typedArray0.getDimensionPixelOffset(v2, l0.layout.editorAbsoluteY));
                    break;
                }
                case 8: {
                    k0.b(8, typedArray0.getDimensionPixelSize(v2, l0.layout.endMargin));
                    break;
                }
                case 11: {
                    k0.b(11, typedArray0.getDimensionPixelSize(v2, l0.layout.goneBottomMargin));
                    break;
                }
                case 12: {
                    k0.b(12, typedArray0.getDimensionPixelSize(v2, l0.layout.goneEndMargin));
                    break;
                }
                case 13: {
                    k0.b(13, typedArray0.getDimensionPixelSize(v2, l0.layout.goneLeftMargin));
                    break;
                }
                case 14: {
                    k0.b(14, typedArray0.getDimensionPixelSize(v2, l0.layout.goneRightMargin));
                    break;
                }
                case 15: {
                    k0.b(15, typedArray0.getDimensionPixelSize(v2, l0.layout.goneStartMargin));
                    break;
                }
                case 16: {
                    k0.b(16, typedArray0.getDimensionPixelSize(v2, l0.layout.goneTopMargin));
                    break;
                }
                case 17: {
                    k0.b(17, typedArray0.getDimensionPixelOffset(v2, l0.layout.guideBegin));
                    break;
                }
                case 18: {
                    k0.b(18, typedArray0.getDimensionPixelOffset(v2, l0.layout.guideEnd));
                    break;
                }
                case 19: {
                    k0.a(19, typedArray0.getFloat(v2, l0.layout.guidePercent));
                    break;
                }
                case 20: {
                    k0.a(20, typedArray0.getFloat(v2, l0.layout.horizontalBias));
                    break;
                }
                case 21: {
                    k0.b(21, typedArray0.getLayoutDimension(v2, l0.layout.mHeight));
                    break;
                }
                case 22: {
                    k0.b(22, r.f[typedArray0.getInt(v2, l0.propertySet.visibility)]);
                    break;
                }
                case 23: {
                    k0.b(23, typedArray0.getLayoutDimension(v2, l0.layout.mWidth));
                    break;
                }
                case 24: {
                    k0.b(24, typedArray0.getDimensionPixelSize(v2, l0.layout.leftMargin));
                    break;
                }
                case 27: {
                    k0.b(27, typedArray0.getInt(v2, l0.layout.orientation));
                    break;
                }
                case 28: {
                    k0.b(28, typedArray0.getDimensionPixelSize(v2, l0.layout.rightMargin));
                    break;
                }
                case 0x1F: {
                    k0.b(0x1F, typedArray0.getDimensionPixelSize(v2, l0.layout.startMargin));
                    break;
                }
                case 34: {
                    k0.b(34, typedArray0.getDimensionPixelSize(v2, l0.layout.topMargin));
                    break;
                }
                case 37: {
                    k0.a(37, typedArray0.getFloat(v2, l0.layout.verticalBias));
                    break;
                }
                case 38: {
                    int v4 = typedArray0.getResourceId(v2, l0.a);
                    l0.a = v4;
                    k0.b(38, v4);
                    break;
                }
                case 39: {
                    k0.a(39, typedArray0.getFloat(v2, l0.layout.horizontalWeight));
                    break;
                }
                case 40: {
                    k0.a(40, typedArray0.getFloat(v2, l0.layout.verticalWeight));
                    break;
                }
                case 41: {
                    k0.b(41, typedArray0.getInt(v2, l0.layout.horizontalChainStyle));
                    break;
                }
                case 42: {
                    k0.b(42, typedArray0.getInt(v2, l0.layout.verticalChainStyle));
                    break;
                }
                case 43: {
                    k0.a(43, typedArray0.getFloat(v2, l0.propertySet.alpha));
                    break;
                }
                case 44: {
                    k0.d(44, true);
                    k0.a(44, typedArray0.getDimension(v2, l0.transform.elevation));
                    break;
                }
                case 45: {
                    k0.a(45, typedArray0.getFloat(v2, l0.transform.rotationX));
                    break;
                }
                case 46: {
                    k0.a(46, typedArray0.getFloat(v2, l0.transform.rotationY));
                    break;
                }
                case 0x2F: {
                    k0.a(0x2F, typedArray0.getFloat(v2, l0.transform.scaleX));
                    break;
                }
                case 0x30: {
                    k0.a(0x30, typedArray0.getFloat(v2, l0.transform.scaleY));
                    break;
                }
                case 49: {
                    k0.a(49, typedArray0.getDimension(v2, l0.transform.transformPivotX));
                    break;
                }
                case 50: {
                    k0.a(50, typedArray0.getDimension(v2, l0.transform.transformPivotY));
                    break;
                }
                case 51: {
                    k0.a(51, typedArray0.getDimension(v2, l0.transform.translationX));
                    break;
                }
                case 52: {
                    k0.a(52, typedArray0.getDimension(v2, l0.transform.translationY));
                    break;
                }
                case 53: {
                    k0.a(53, typedArray0.getDimension(v2, l0.transform.translationZ));
                    break;
                }
                case 54: {
                    k0.b(54, typedArray0.getInt(v2, l0.layout.widthDefault));
                    break;
                }
                case 55: {
                    k0.b(55, typedArray0.getInt(v2, l0.layout.heightDefault));
                    break;
                }
                case 56: {
                    k0.b(56, typedArray0.getDimensionPixelSize(v2, l0.layout.widthMax));
                    break;
                }
                case 57: {
                    k0.b(57, typedArray0.getDimensionPixelSize(v2, l0.layout.heightMax));
                    break;
                }
                case 58: {
                    k0.b(58, typedArray0.getDimensionPixelSize(v2, l0.layout.widthMin));
                    break;
                }
                case 59: {
                    k0.b(59, typedArray0.getDimensionPixelSize(v2, l0.layout.heightMin));
                    break;
                }
                case 60: {
                    k0.a(60, typedArray0.getFloat(v2, l0.transform.rotation));
                    break;
                }
                case 62: {
                    k0.b(62, typedArray0.getDimensionPixelSize(v2, l0.layout.circleRadius));
                    break;
                }
                case 0x3F: {
                    k0.a(0x3F, typedArray0.getFloat(v2, l0.layout.circleAngle));
                    break;
                }
                case 0x40: {
                    k0.b(0x40, r.g(typedArray0, v2, l0.motion.mAnimateRelativeTo));
                    break;
                }
                case 65: {
                    if(typedArray0.peekValue(v2).type == 3) {
                        k0.c(65, typedArray0.getString(v2));
                    }
                    else {
                        String[] arr_s = g.NAMED_EASING;
                        k0.c(65, arr_s[typedArray0.getInteger(v2, 0)]);
                    }
                    break;
                }
                case 66: {
                    k0.b(66, typedArray0.getInt(v2, 0));
                    break;
                }
                case 67: {
                    k0.a(67, typedArray0.getFloat(v2, l0.motion.mPathRotate));
                    break;
                }
                case 68: {
                    k0.a(68, typedArray0.getFloat(v2, l0.propertySet.mProgress));
                    break;
                }
                case 69: {
                    k0.a(69, typedArray0.getFloat(v2, 1.0f));
                    break;
                }
                case 70: {
                    k0.a(70, typedArray0.getFloat(v2, 1.0f));
                    break;
                }
                case 71: {
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                }
                case 72: {
                    k0.b(72, typedArray0.getInt(v2, l0.layout.mBarrierDirection));
                    break;
                }
                case 73: {
                    k0.b(73, typedArray0.getDimensionPixelSize(v2, l0.layout.mBarrierMargin));
                    break;
                }
                case 74: {
                    k0.c(74, typedArray0.getString(v2));
                    break;
                }
                case 75: {
                    k0.d(75, typedArray0.getBoolean(v2, l0.layout.mBarrierAllowsGoneWidgets));
                    break;
                }
                case 76: {
                    k0.b(76, typedArray0.getInt(v2, l0.motion.mPathMotionArc));
                    break;
                }
                case 77: {
                    k0.c(77, typedArray0.getString(v2));
                    break;
                }
                case 78: {
                    k0.b(78, typedArray0.getInt(v2, l0.propertySet.mVisibilityMode));
                    break;
                }
                case 0x4F: {
                    k0.a(0x4F, typedArray0.getFloat(v2, l0.motion.mMotionStagger));
                    break;
                }
                case 80: {
                    k0.d(80, typedArray0.getBoolean(v2, l0.layout.constrainedWidth));
                    break;
                }
                case 81: {
                    k0.d(81, typedArray0.getBoolean(v2, l0.layout.constrainedHeight));
                    break;
                }
                case 82: {
                    k0.b(82, typedArray0.getInteger(v2, l0.motion.mAnimateCircleAngleTo));
                    break;
                }
                case 83: {
                    k0.b(83, r.g(typedArray0, v2, l0.transform.transformPivotTarget));
                    break;
                }
                case 84: {
                    k0.b(84, typedArray0.getInteger(v2, l0.motion.mQuantizeMotionSteps));
                    break;
                }
                case 85: {
                    k0.a(85, typedArray0.getFloat(v2, l0.motion.mQuantizeMotionPhase));
                    break;
                }
                case 86: {
                    int v5 = typedArray0.peekValue(v2).type;
                    if(v5 == 1) {
                        l0.motion.mQuantizeInterpolatorID = typedArray0.getResourceId(v2, -1);
                        k0.b(89, l0.motion.mQuantizeInterpolatorID);
                        n n0 = l0.motion;
                        if(n0.mQuantizeInterpolatorID != -1) {
                            n0.mQuantizeInterpolatorType = -2;
                            k0.b(88, -2);
                        }
                    }
                    else if(v5 == 3) {
                        l0.motion.mQuantizeInterpolatorString = typedArray0.getString(v2);
                        k0.c(90, l0.motion.mQuantizeInterpolatorString);
                        if(l0.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                            l0.motion.mQuantizeInterpolatorID = typedArray0.getResourceId(v2, -1);
                            k0.b(89, l0.motion.mQuantizeInterpolatorID);
                            l0.motion.mQuantizeInterpolatorType = -2;
                            k0.b(88, -2);
                        }
                        else {
                            l0.motion.mQuantizeInterpolatorType = -1;
                            k0.b(88, -1);
                        }
                    }
                    else {
                        l0.motion.mQuantizeInterpolatorType = typedArray0.getInteger(v2, l0.motion.mQuantizeInterpolatorID);
                        k0.b(88, l0.motion.mQuantizeInterpolatorType);
                    }
                    break;
                }
                case 87: {
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                    break;
                }
                case 93: {
                    k0.b(93, typedArray0.getDimensionPixelSize(v2, l0.layout.baselineMargin));
                    break;
                }
                case 94: {
                    k0.b(94, typedArray0.getDimensionPixelSize(v2, l0.layout.goneBaselineMargin));
                    break;
                }
                case 0x5F: {
                    r.h(k0, typedArray0, v2, 0);
                    break;
                }
                case 0x60: {
                    r.h(k0, typedArray0, v2, 1);
                    break;
                }
                case 97: {
                    k0.b(97, typedArray0.getInt(v2, l0.layout.mWrapBehavior));
                    break;
                }
                case 98: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v6 = typedArray0.getResourceId(v2, l0.a);
                        l0.a = v6;
                        if(v6 == -1) {
                            l0.b = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        l0.b = typedArray0.getString(v2);
                    }
                    else {
                        l0.a = typedArray0.getResourceId(v2, l0.a);
                    }
                    break;
                }
                case 99: {
                    k0.d(99, typedArray0.getBoolean(v2, l0.layout.guidelineUseRtl));
                    break;
                }
                default: {
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
    }

    public static String k(int v) {
        switch(v) {
            case 1: {
                return "left";
            }
            case 2: {
                return "right";
            }
            case 3: {
                return "top";
            }
            case 4: {
                return "bottom";
            }
            case 5: {
                return "baseline";
            }
            case 6: {
                return "start";
            }
            case 7: {
                return "end";
            }
            default: {
                return "undefined";
            }
        }
    }

    public void load(Context context0, int v) {
        XmlResourceParser xmlResourceParser0 = context0.getResources().getXml(v);
        try {
            int v1 = xmlResourceParser0.getEventType();
            while(true) {
                switch(v1) {
                    case 1: {
                        return;
                    }
                    case 2: {
                        String s = xmlResourceParser0.getName();
                        l l0 = r.e(context0, Xml.asAttributeSet(xmlResourceParser0), false);
                        if(s.equalsIgnoreCase("Guideline")) {
                            l0.layout.mIsGuideline = true;
                        }
                        this.e.put(l0.a, l0);
                        v1 = xmlResourceParser0.next();
                        break;
                    }
                    default: {
                        v1 = xmlResourceParser0.next();
                        break;
                    }
                }
            }
            goto label_16;
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        catch(IOException iOException0) {
            goto label_16;
        }
        Log.e("ConstraintSet", "Error parsing resource: " + v, xmlPullParserException0);
        return;
    label_16:
        Log.e("ConstraintSet", "Error parsing resource: " + v, iOException0);
    }

    public void load(Context context0, XmlPullParser xmlPullParser0) {
        try {
            int v = xmlPullParser0.getEventType();
            l l0 = null;
            while(true) {
                switch(v) {
                    case 0: {
                        xmlPullParser0.getName();
                        v = xmlPullParser0.next();
                        break;
                    }
                    case 1: {
                        return;
                    }
                    case 2: {
                        switch(xmlPullParser0.getName()) {
                            case "Barrier": {
                                l0 = r.e(context0, Xml.asAttributeSet(xmlPullParser0), false);
                                l0.layout.mHelperType = 1;
                                break;
                            }
                            case "Constraint": {
                                l0 = r.e(context0, Xml.asAttributeSet(xmlPullParser0), false);
                                break;
                            }
                            case "ConstraintOverride": {
                                l0 = r.e(context0, Xml.asAttributeSet(xmlPullParser0), true);
                                break;
                            }
                            case "CustomAttribute": {
                            label_38:
                                if(l0 == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser0.getLineNumber());
                                }
                                a.parse(context0, xmlPullParser0, l0.mCustomConstraints);
                                break;
                            }
                            case "CustomMethod": {
                                goto label_38;
                            }
                            case "Guideline": {
                                l0 = r.e(context0, Xml.asAttributeSet(xmlPullParser0), false);
                                l0.layout.mIsGuideline = true;
                                l0.layout.mApply = true;
                                break;
                            }
                            case "Layout": {
                                if(l0 == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser0.getLineNumber());
                                }
                                AttributeSet attributeSet0 = Xml.asAttributeSet(xmlPullParser0);
                                l0.layout.a(context0, attributeSet0);
                                break;
                            }
                            case "Motion": {
                                if(l0 == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser0.getLineNumber());
                                }
                                AttributeSet attributeSet1 = Xml.asAttributeSet(xmlPullParser0);
                                l0.motion.a(context0, attributeSet1);
                                break;
                            }
                            case "PropertySet": {
                                if(l0 == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser0.getLineNumber());
                                }
                                AttributeSet attributeSet2 = Xml.asAttributeSet(xmlPullParser0);
                                l0.propertySet.a(context0, attributeSet2);
                                break;
                            }
                            case "Transform": {
                                if(l0 == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser0.getLineNumber());
                                }
                                AttributeSet attributeSet3 = Xml.asAttributeSet(xmlPullParser0);
                                l0.transform.a(context0, attributeSet3);
                            }
                        }
                        v = xmlPullParser0.next();
                        break;
                    }
                    case 3: {
                        switch(xmlPullParser0.getName().toLowerCase(Locale.ROOT)) {
                            case "constraint": 
                            case "constraintoverride": 
                            case "guideline": {
                                this.e.put(l0.a, l0);
                                l0 = null;
                                break;
                            }
                            case "constraintset": {
                                return;
                            }
                        }
                        v = xmlPullParser0.next();
                        break;
                    }
                    default: {
                        v = xmlPullParser0.next();
                        break;
                    }
                }
            }
            goto label_57;
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        catch(IOException iOException0) {
            goto label_57;
        }
        Log.e("ConstraintSet", "Error parsing XML resource", xmlPullParserException0);
        return;
    label_57:
        Log.e("ConstraintSet", "Error parsing XML resource", iOException0);
    }

    public boolean matchesLabels(String[] arr_s) {
        int v = 0;
    label_1:
        while(v < arr_s.length) {
            String s = arr_s[v];
            String[] arr_s1 = this.b;
            int v1 = 0;
            while(v1 < arr_s1.length) {
                if(!arr_s1[v1].equals(s)) {
                    ++v1;
                    continue;
                }
                ++v;
                continue label_1;
            }
            return false;
        }
        return true;
    }

    public void parseColorAttributes(l l0, String s) {
        String[] arr_s = s.split(",");
        for(int v = 0; v < arr_s.length; ++v) {
            String[] arr_s1 = arr_s[v].split("=");
            if(arr_s1.length == 2) {
                String s1 = arr_s1[0];
                int v1 = Color.parseColor(arr_s1[1]);
                l0.getClass();
                l0.c(s1, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(v1);
            }
            else {
                Log.w("ConstraintSet", " Unable to parse " + arr_s[v]);
            }
        }
    }

    public void parseFloatAttributes(l l0, String s) {
        String[] arr_s = s.split(",");
        for(int v = 0; v < arr_s.length; ++v) {
            String[] arr_s1 = arr_s[v].split("=");
            if(arr_s1.length == 2) {
                String s1 = arr_s1[0];
                float f = Float.parseFloat(arr_s1[1]);
                l0.getClass();
                l0.c(s1, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(f);
            }
            else {
                Log.w("ConstraintSet", " Unable to parse " + arr_s[v]);
            }
        }
    }

    public void parseIntAttributes(l l0, String s) {
        String[] arr_s = s.split(",");
        for(int v = 0; v < arr_s.length; ++v) {
            String[] arr_s1 = arr_s[v].split("=");
            if(arr_s1.length == 2) {
                String s1 = arr_s1[0];
                Integer integer0 = Integer.decode(arr_s1[1]);
                l0.getClass();
                l0.c(s1, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(((float)(((int)integer0))));
            }
            else {
                Log.w("ConstraintSet", " Unable to parse " + arr_s[v]);
            }
        }
    }

    public void parseStringAttributes(l l0, String s) {
        char[] arr_c = s.toCharArray();
        ArrayList arrayList0 = new ArrayList();
        int v1 = 0;
        int v2 = 0;
        for(int v = 0; v < arr_c.length; ++v) {
            int v3 = arr_c[v];
            if(v3 == 44 && v2 == 0) {
                arrayList0.add(new String(arr_c, v1, v - v1));
                v1 = v + 1;
            }
            else if(v3 == 34) {
                v2 ^= 1;
            }
        }
        arrayList0.add(new String(arr_c, v1, arr_c.length - v1));
        String[] arr_s = (String[])arrayList0.toArray(new String[arrayList0.size()]);
        for(int v4 = 0; v4 < arr_s.length; ++v4) {
            String[] arr_s1 = arr_s[v4].split("=");
            Log.w("ConstraintSet", " Unable to parse " + arr_s[v4]);
            String s1 = arr_s1[0];
            String s2 = arr_s1[1];
            l0.getClass();
            l0.c(s1, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(s2);
        }
    }

    public void readFallback(ConstraintLayout constraintLayout0) {
        int v = constraintLayout0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = constraintLayout0.getChildAt(v1);
            e e0 = (e)view0.getLayoutParams();
            int v2 = view0.getId();
            if(this.d && v2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            HashMap hashMap0 = this.e;
            if(!hashMap0.containsKey(v2)) {
                hashMap0.put(v2, new l());
            }
            l l0 = (l)hashMap0.get(v2);
            if(l0 != null) {
                if(!l0.layout.mApply) {
                    l0.a(v2, e0);
                    if(view0 instanceof androidx.constraintlayout.widget.b) {
                        l0.layout.mReferenceIds = ((androidx.constraintlayout.widget.b)view0).getReferencedIds();
                        if(view0 instanceof Barrier) {
                            l0.layout.mBarrierAllowsGoneWidgets = ((Barrier)view0).getAllowsGoneWidget();
                            l0.layout.mBarrierDirection = ((Barrier)view0).getType();
                            l0.layout.mBarrierMargin = ((Barrier)view0).getMargin();
                        }
                    }
                    l0.layout.mApply = true;
                }
                o o0 = l0.propertySet;
                if(!o0.mApply) {
                    o0.visibility = view0.getVisibility();
                    l0.propertySet.alpha = view0.getAlpha();
                    l0.propertySet.mApply = true;
                }
                p p0 = l0.transform;
                if(!p0.mApply) {
                    p0.mApply = true;
                    p0.rotation = view0.getRotation();
                    l0.transform.rotationX = view0.getRotationX();
                    l0.transform.rotationY = view0.getRotationY();
                    l0.transform.scaleX = view0.getScaleX();
                    l0.transform.scaleY = view0.getScaleY();
                    float f = view0.getPivotX();
                    float f1 = view0.getPivotY();
                    if(((double)f) != 0.0 || ((double)f1) != 0.0) {
                        l0.transform.transformPivotX = f;
                        l0.transform.transformPivotY = f1;
                    }
                    l0.transform.translationX = view0.getTranslationX();
                    l0.transform.translationY = view0.getTranslationY();
                    l0.transform.translationZ = view0.getTranslationZ();
                    p p1 = l0.transform;
                    if(p1.applyElevation) {
                        p1.elevation = view0.getElevation();
                    }
                }
            }
        }
    }

    public void readFallback(r r0) {
        for(Object object0: r0.e.keySet()) {
            Integer integer0 = (Integer)object0;
            integer0.intValue();
            l l0 = (l)r0.e.get(integer0);
            HashMap hashMap0 = this.e;
            if(!hashMap0.containsKey(integer0)) {
                hashMap0.put(integer0, new l());
            }
            l l1 = (l)hashMap0.get(integer0);
            if(l1 != null) {
                androidx.constraintlayout.widget.m m0 = l1.layout;
                if(!m0.mApply) {
                    m0.copyFrom(l0.layout);
                }
                o o0 = l1.propertySet;
                if(!o0.mApply) {
                    o0.copyFrom(l0.propertySet);
                }
                p p0 = l1.transform;
                if(!p0.mApply) {
                    p0.copyFrom(l0.transform);
                }
                n n0 = l1.motion;
                if(!n0.mApply) {
                    n0.copyFrom(l0.motion);
                }
                for(Object object1: l0.mCustomConstraints.keySet()) {
                    String s = (String)object1;
                    if(!l1.mCustomConstraints.containsKey(s)) {
                        l1.mCustomConstraints.put(s, ((a)l0.mCustomConstraints.get(s)));
                    }
                }
            }
        }
    }

    public void removeAttribute(String s) {
        this.c.remove(s);
    }

    public void removeFromHorizontalChain(int v) {
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(v)) {
            l l0 = (l)hashMap0.get(v);
            if(l0 == null) {
                return;
            }
            androidx.constraintlayout.widget.m m0 = l0.layout;
            int v1 = m0.leftToRight;
            int v2 = m0.rightToLeft;
            if(v1 == -1 && v2 == -1) {
                int v3 = m0.startToEnd;
                int v4 = m0.endToStart;
                if(v3 != -1 || v4 != -1) {
                    if(v3 != -1 && v4 != -1) {
                        this.connect(v3, 7, v4, 6, 0);
                        this.connect(v4, 6, -1, 7, 0);
                    }
                    else if(v4 != -1) {
                        int v5 = m0.rightToRight;
                        if(v5 == -1) {
                            int v6 = m0.leftToLeft;
                            if(v6 != -1) {
                                this.connect(v4, 6, v6, 6, 0);
                            }
                        }
                        else {
                            this.connect(-1, 7, v5, 7, 0);
                        }
                    }
                }
                this.clear(v, 6);
                this.clear(v, 7);
                return;
            }
            if(v1 == -1 || v2 == -1) {
                int v7 = m0.rightToRight;
                if(v7 == -1) {
                    int v8 = m0.leftToLeft;
                    if(v8 != -1) {
                        this.connect(v2, 1, v8, 1, 0);
                    }
                }
                else {
                    this.connect(v1, 2, v7, 2, 0);
                }
            }
            else {
                this.connect(v1, 2, v2, 1, 0);
                this.connect(v2, 1, v1, 2, 0);
            }
            this.clear(v, 1);
            this.clear(v, 2);
        }
    }

    public void removeFromVerticalChain(int v) {
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(v)) {
            l l0 = (l)hashMap0.get(v);
            if(l0 == null) {
                return;
            }
            androidx.constraintlayout.widget.m m0 = l0.layout;
            int v1 = m0.topToBottom;
            int v2 = m0.bottomToTop;
            if(v1 != -1 || v2 != -1) {
                if(v1 == -1 || v2 == -1) {
                    int v3 = m0.bottomToBottom;
                    if(v3 == -1) {
                        int v4 = m0.topToTop;
                        if(v4 != -1) {
                            this.connect(v2, 3, v4, 3, 0);
                        }
                    }
                    else {
                        this.connect(v1, 4, v3, 4, 0);
                    }
                }
                else {
                    this.connect(v1, 4, v2, 3, 0);
                    this.connect(v2, 3, v1, 4, 0);
                }
            }
        }
        this.clear(v, 3);
        this.clear(v, 4);
    }

    public void setAlpha(int v, float f) {
        this.f(v).propertySet.alpha = f;
    }

    public void setApplyElevation(int v, boolean z) {
        this.f(v).transform.applyElevation = z;
    }

    public void setBarrierType(int v, int v1) {
        this.f(v).layout.mHelperType = v1;
    }

    public void setColorValue(int v, String s, int v1) {
        l l0 = this.f(v);
        l0.getClass();
        l0.c(s, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(v1);
    }

    public void setDimensionRatio(int v, String s) {
        this.f(v).layout.dimensionRatio = s;
    }

    public void setEditorAbsoluteX(int v, int v1) {
        this.f(v).layout.editorAbsoluteX = v1;
    }

    public void setEditorAbsoluteY(int v, int v1) {
        this.f(v).layout.editorAbsoluteY = v1;
    }

    public void setElevation(int v, float f) {
        this.f(v).transform.elevation = f;
        this.f(v).transform.applyElevation = true;
    }

    public void setFloatValue(int v, String s, float f) {
        l l0 = this.f(v);
        l0.getClass();
        l0.c(s, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(f);
    }

    public void setForceId(boolean z) {
        this.d = z;
    }

    public void setGoneMargin(int v, int v1, int v2) {
        l l0 = this.f(v);
        switch(v1) {
            case 1: {
                l0.layout.goneLeftMargin = v2;
                return;
            }
            case 2: {
                l0.layout.goneRightMargin = v2;
                return;
            }
            case 3: {
                l0.layout.goneTopMargin = v2;
                return;
            }
            case 4: {
                l0.layout.goneBottomMargin = v2;
                return;
            }
            case 5: {
                l0.layout.goneBaselineMargin = v2;
                return;
            }
            case 6: {
                l0.layout.goneStartMargin = v2;
                return;
            }
            case 7: {
                l0.layout.goneEndMargin = v2;
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void setGuidelineBegin(int v, int v1) {
        this.f(v).layout.guideBegin = v1;
        this.f(v).layout.guideEnd = -1;
        this.f(v).layout.guidePercent = -1.0f;
    }

    public void setGuidelineEnd(int v, int v1) {
        this.f(v).layout.guideEnd = v1;
        this.f(v).layout.guideBegin = -1;
        this.f(v).layout.guidePercent = -1.0f;
    }

    public void setGuidelinePercent(int v, float f) {
        this.f(v).layout.guidePercent = f;
        this.f(v).layout.guideEnd = -1;
        this.f(v).layout.guideBegin = -1;
    }

    public void setHorizontalBias(int v, float f) {
        this.f(v).layout.horizontalBias = f;
    }

    public void setHorizontalChainStyle(int v, int v1) {
        this.f(v).layout.horizontalChainStyle = v1;
    }

    public void setHorizontalWeight(int v, float f) {
        this.f(v).layout.horizontalWeight = f;
    }

    public void setIntValue(int v, String s, int v1) {
        l l0 = this.f(v);
        l0.getClass();
        l0.c(s, ConstraintAttribute.AttributeType.INT_TYPE).setIntValue(v1);
    }

    public void setLayoutWrapBehavior(int v, int v1) {
        if(v1 >= 0 && v1 <= 3) {
            this.f(v).layout.mWrapBehavior = v1;
        }
    }

    public void setMargin(int v, int v1, int v2) {
        l l0 = this.f(v);
        switch(v1) {
            case 1: {
                l0.layout.leftMargin = v2;
                return;
            }
            case 2: {
                l0.layout.rightMargin = v2;
                return;
            }
            case 3: {
                l0.layout.topMargin = v2;
                return;
            }
            case 4: {
                l0.layout.bottomMargin = v2;
                return;
            }
            case 5: {
                l0.layout.baselineMargin = v2;
                return;
            }
            case 6: {
                l0.layout.startMargin = v2;
                return;
            }
            case 7: {
                l0.layout.endMargin = v2;
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void setReferencedIds(int v, int[] arr_v) {
        this.f(v).layout.mReferenceIds = arr_v;
    }

    public void setRotation(int v, float f) {
        this.f(v).transform.rotation = f;
    }

    public void setRotationX(int v, float f) {
        this.f(v).transform.rotationX = f;
    }

    public void setRotationY(int v, float f) {
        this.f(v).transform.rotationY = f;
    }

    public void setScaleX(int v, float f) {
        this.f(v).transform.scaleX = f;
    }

    public void setScaleY(int v, float f) {
        this.f(v).transform.scaleY = f;
    }

    public void setStateLabels(String s) {
        this.b = s.split(",");
        for(int v = 0; true; ++v) {
            String[] arr_s = this.b;
            if(v >= arr_s.length) {
                break;
            }
            arr_s[v] = arr_s[v].trim();
        }
    }

    public void setStateLabelsList(String[] arr_s) {
        this.b = arr_s;
        for(int v = 0; true; ++v) {
            String[] arr_s1 = this.b;
            if(v >= arr_s1.length) {
                break;
            }
            arr_s1[v] = arr_s1[v].trim();
        }
    }

    public void setStringValue(int v, String s, String s1) {
        l l0 = this.f(v);
        l0.getClass();
        l0.c(s, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(s1);
    }

    public void setTransformPivot(int v, float f, float f1) {
        l l0 = this.f(v);
        l0.transform.transformPivotY = f1;
        l0.transform.transformPivotX = f;
    }

    public void setTransformPivotX(int v, float f) {
        this.f(v).transform.transformPivotX = f;
    }

    public void setTransformPivotY(int v, float f) {
        this.f(v).transform.transformPivotY = f;
    }

    public void setTranslation(int v, float f, float f1) {
        l l0 = this.f(v);
        l0.transform.translationX = f;
        l0.transform.translationY = f1;
    }

    public void setTranslationX(int v, float f) {
        this.f(v).transform.translationX = f;
    }

    public void setTranslationY(int v, float f) {
        this.f(v).transform.translationY = f;
    }

    public void setTranslationZ(int v, float f) {
        this.f(v).transform.translationZ = f;
    }

    public void setValidateOnParse(boolean z) {
        this.a = z;
    }

    public void setVerticalBias(int v, float f) {
        this.f(v).layout.verticalBias = f;
    }

    public void setVerticalChainStyle(int v, int v1) {
        this.f(v).layout.verticalChainStyle = v1;
    }

    public void setVerticalWeight(int v, float f) {
        this.f(v).layout.verticalWeight = f;
    }

    public void setVisibility(int v, int v1) {
        this.f(v).propertySet.visibility = v1;
    }

    public void setVisibilityMode(int v, int v1) {
        this.f(v).propertySet.mVisibilityMode = v1;
    }

    public void writeState(Writer writer0, ConstraintLayout constraintLayout0, int v) {
        writer0.write("\n---------------------------------------------\n");
        HashMap hashMap0 = this.e;
        if((v & 1) == 1) {
            q q0 = new q(1);
            q0.d = 0;
            q0.e = new HashMap();
            q0.b = writer0;
            q0.c = constraintLayout0.getContext();
            Writer writer1 = (Writer)q0.b;
            writer1.write("\n<ConstraintSet>\n");
            for(Object object0: hashMap0.keySet()) {
                l l0 = (l)hashMap0.get(((Integer)object0));
                String s = q0.a(((int)(((Integer)object0))));
                writer1.write("  <Constraint");
                writer1.write("\n       android:id=\"" + s + "\"");
                androidx.constraintlayout.widget.m m0 = l0.layout;
                q0.b(m0.mWidth, "android:layout_width");
                q0.b(m0.mHeight, "android:layout_height");
                q0.j("app:layout_constraintGuide_begin", ((float)m0.guideBegin), -1.0f);
                q0.j("app:layout_constraintGuide_end", ((float)m0.guideEnd), -1.0f);
                q0.j("app:layout_constraintGuide_percent", m0.guidePercent, -1.0f);
                q0.j("app:layout_constraintHorizontal_bias", m0.horizontalBias, 0.5f);
                q0.j("app:layout_constraintVertical_bias", m0.verticalBias, 0.5f);
                q0.k("app:layout_constraintDimensionRatio", m0.dimensionRatio);
                q0.m(m0.circleConstraint, "app:layout_constraintCircle");
                q0.j("app:layout_constraintCircleRadius", ((float)m0.circleRadius), 0.0f);
                q0.j("app:layout_constraintCircleAngle", m0.circleAngle, 0.0f);
                q0.j("android:orientation", ((float)m0.orientation), -1.0f);
                q0.j("app:layout_constraintVertical_weight", m0.verticalWeight, -1.0f);
                q0.j("app:layout_constraintHorizontal_weight", m0.horizontalWeight, -1.0f);
                q0.j("app:layout_constraintHorizontal_chainStyle", ((float)m0.horizontalChainStyle), 0.0f);
                q0.j("app:layout_constraintVertical_chainStyle", ((float)m0.verticalChainStyle), 0.0f);
                q0.j("app:barrierDirection", ((float)m0.mBarrierDirection), -1.0f);
                q0.j("app:barrierMargin", ((float)m0.mBarrierMargin), 0.0f);
                q0.e(m0.leftMargin, 0, "app:layout_marginLeft");
                q0.e(m0.goneLeftMargin, 0x80000000, "app:layout_goneMarginLeft");
                q0.e(m0.rightMargin, 0, "app:layout_marginRight");
                q0.e(m0.goneRightMargin, 0x80000000, "app:layout_goneMarginRight");
                q0.e(m0.startMargin, 0, "app:layout_marginStart");
                q0.e(m0.goneStartMargin, 0x80000000, "app:layout_goneMarginStart");
                q0.e(m0.endMargin, 0, "app:layout_marginEnd");
                q0.e(m0.goneEndMargin, 0x80000000, "app:layout_goneMarginEnd");
                q0.e(m0.topMargin, 0, "app:layout_marginTop");
                q0.e(m0.goneTopMargin, 0x80000000, "app:layout_goneMarginTop");
                q0.e(m0.bottomMargin, 0, "app:layout_marginBottom");
                q0.e(m0.goneBottomMargin, 0x80000000, "app:layout_goneMarginBottom");
                q0.e(m0.goneBaselineMargin, 0x80000000, "app:goneBaselineMargin");
                q0.e(m0.baselineMargin, 0, "app:baselineMargin");
                q0.c("app:layout_constrainedWidth", m0.constrainedWidth, false);
                q0.c("app:layout_constrainedHeight", m0.constrainedHeight, false);
                q0.c("app:barrierAllowsGoneWidgets", m0.mBarrierAllowsGoneWidgets, true);
                q0.j("app:layout_wrapBehaviorInParent", ((float)m0.mWrapBehavior), 0.0f);
                q0.m(m0.baselineToBaseline, "app:baselineToBaseline");
                q0.m(m0.baselineToBottom, "app:baselineToBottom");
                q0.m(m0.baselineToTop, "app:baselineToTop");
                q0.m(m0.bottomToBottom, "app:layout_constraintBottom_toBottomOf");
                q0.m(m0.bottomToTop, "app:layout_constraintBottom_toTopOf");
                q0.m(m0.endToEnd, "app:layout_constraintEnd_toEndOf");
                q0.m(m0.endToStart, "app:layout_constraintEnd_toStartOf");
                q0.m(m0.leftToLeft, "app:layout_constraintLeft_toLeftOf");
                q0.m(m0.leftToRight, "app:layout_constraintLeft_toRightOf");
                q0.m(m0.rightToLeft, "app:layout_constraintRight_toLeftOf");
                q0.m(m0.rightToRight, "app:layout_constraintRight_toRightOf");
                q0.m(m0.startToEnd, "app:layout_constraintStart_toEndOf");
                q0.m(m0.startToStart, "app:layout_constraintStart_toStartOf");
                q0.m(m0.topToBottom, "app:layout_constraintTop_toBottomOf");
                q0.m(m0.topToTop, "app:layout_constraintTop_toTopOf");
                String[] arr_s = {"spread", "wrap", "percent"};
                q0.g("app:layout_constraintHeight_default", m0.heightDefault, arr_s, 0);
                q0.j("app:layout_constraintHeight_percent", m0.heightPercent, 1.0f);
                q0.e(m0.heightMin, 0, "app:layout_constraintHeight_min");
                q0.e(m0.heightMax, 0, "app:layout_constraintHeight_max");
                q0.c("android:layout_constrainedHeight", m0.constrainedHeight, false);
                q0.g("app:layout_constraintWidth_default", m0.widthDefault, arr_s, 0);
                q0.j("app:layout_constraintWidth_percent", m0.widthPercent, 1.0f);
                q0.e(m0.widthMin, 0, "app:layout_constraintWidth_min");
                q0.e(m0.widthMax, 0, "app:layout_constraintWidth_max");
                q0.c("android:layout_constrainedWidth", m0.constrainedWidth, false);
                q0.j("app:layout_constraintVertical_weight", m0.verticalWeight, -1.0f);
                q0.j("app:layout_constraintHorizontal_weight", m0.horizontalWeight, -1.0f);
                q0.h(m0.horizontalChainStyle, "app:layout_constraintHorizontal_chainStyle");
                q0.h(m0.verticalChainStyle, "app:layout_constraintVertical_chainStyle");
                q0.g("app:barrierDirection", m0.mBarrierDirection, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                q0.k("app:layout_constraintTag", m0.mConstraintTag);
                int[] arr_v = m0.mReferenceIds;
                if(arr_v != null) {
                    writer1.write("\n       \'ReferenceIds\'");
                    writer1.write(":");
                    for(int v1 = 0; v1 < arr_v.length; ++v1) {
                        writer1.write((v1 == 0 ? "[" : ", ") + q0.a(arr_v[v1]));
                    }
                    writer1.write("],\n");
                }
                writer1.write(" />\n");
            }
            writer1.write("</ConstraintSet>\n");
        }
        else {
            q q1 = new q(0);
            q1.d = 0;
            q1.e = new HashMap();
            q1.b = writer0;
            q1.c = constraintLayout0.getContext();
            Writer writer2 = (Writer)q1.b;
            writer2.write("\n\'ConstraintSet\':{\n");
            for(Object object1: hashMap0.keySet()) {
                l l1 = (l)hashMap0.get(((Integer)object1));
                writer2.write(q1.a(((int)(((Integer)object1)))) + ":{\n");
                androidx.constraintlayout.widget.m m1 = l1.layout;
                q1.f("height", m1.mHeight, m1.heightDefault, m1.heightMin, m1.heightMax, m1.heightPercent);
                q1.f("width", m1.mWidth, m1.widthDefault, m1.widthMin, m1.widthMax, m1.widthPercent);
                q1.d(m1.leftToLeft, m1.leftMargin, "\'left\'", "\'left\'");
                q1.d(m1.leftToRight, m1.leftMargin, "\'left\'", "\'right\'");
                q1.d(m1.rightToLeft, m1.rightMargin, "\'right\'", "\'left\'");
                q1.d(m1.rightToRight, m1.rightMargin, "\'right\'", "\'right\'");
                q1.d(m1.baselineToBaseline, -1, "\'baseline\'", "\'baseline\'");
                q1.d(m1.baselineToTop, -1, "\'baseline\'", "\'top\'");
                q1.d(m1.baselineToBottom, -1, "\'baseline\'", "\'bottom\'");
                q1.d(m1.topToBottom, m1.topMargin, "\'top\'", "\'bottom\'");
                q1.d(m1.topToTop, m1.topMargin, "\'top\'", "\'top\'");
                q1.d(m1.bottomToBottom, m1.bottomMargin, "\'bottom\'", "\'bottom\'");
                q1.d(m1.bottomToTop, m1.bottomMargin, "\'bottom\'", "\'top\'");
                q1.d(m1.startToStart, m1.startMargin, "\'start\'", "\'start\'");
                q1.d(m1.startToEnd, m1.startMargin, "\'start\'", "\'end\'");
                q1.d(m1.endToStart, m1.endMargin, "\'end\'", "\'start\'");
                q1.d(m1.endToEnd, m1.endMargin, "\'end\'", "\'end\'");
                q1.l("\'horizontalBias\'", m1.horizontalBias);
                q1.l("\'verticalBias\'", m1.verticalBias);
                int v2 = m1.circleConstraint;
                float f = m1.circleAngle;
                int v3 = m1.circleRadius;
                if(v2 != -1) {
                    writer2.write("       circle");
                    writer2.write(":[");
                    writer2.write(q1.a(v2));
                    writer2.write(", " + f);
                    writer2.write(v3 + "]");
                }
                int v4 = m1.guideBegin;
                int v5 = m1.guideEnd;
                float f1 = m1.guidePercent;
                q1.h(m1.orientation, "\'orientation\'");
                q1.h(v4, "\'guideBegin\'");
                q1.h(v5, "\'guideEnd\'");
                q1.i("\'guidePercent\'", f1);
                q1.k("\'dimensionRatio\'", m1.dimensionRatio);
                q1.h(m1.mBarrierMargin, "\'barrierMargin\'");
                q1.h(m1.mHelperType, "\'type\'");
                q1.k("\'ReferenceId\'", m1.mReferenceIdString);
                if(!m1.mBarrierAllowsGoneWidgets) {
                    writer2.write("       \'mBarrierAllowsGoneWidgets\'");
                    writer2.write(": " + false);
                    writer2.write(",\n");
                }
                q1.h(m1.mWrapBehavior, "\'WrapBehavior\'");
                q1.i("\'verticalWeight\'", m1.verticalWeight);
                q1.i("\'horizontalWeight\'", m1.horizontalWeight);
                q1.h(m1.horizontalChainStyle, "\'horizontalChainStyle\'");
                q1.h(m1.verticalChainStyle, "\'verticalChainStyle\'");
                q1.h(m1.mBarrierDirection, "\'barrierDirection\'");
                int[] arr_v1 = m1.mReferenceIds;
                if(arr_v1 != null) {
                    writer2.write("       \'ReferenceIds\'");
                    writer2.write(": ");
                    for(int v6 = 0; v6 < arr_v1.length; ++v6) {
                        writer2.write((v6 == 0 ? "[" : ", ") + q1.a(arr_v1[v6]));
                    }
                    writer2.write("],\n");
                }
                writer2.write("}\n");
            }
            writer2.write("}\n");
        }
        writer0.write("\n---------------------------------------------\n");
    }
}

