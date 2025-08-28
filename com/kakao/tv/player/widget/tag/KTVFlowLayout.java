package com.kakao.tv.player.widget.tag;

import B.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.kakao.tv.player.R.styleable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000267B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0007\u00A2\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u0005\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001A\u00020\r2\u0006\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001A\u001A\u00020\r2\u0006\u0010\u0019\u001A\u00020\n\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u001D\u001A\u00020\r2\u0006\u0010\u001C\u001A\u00020\n\u00A2\u0006\u0004\b\u001D\u0010\u001BJ\u001F\u0010 \u001A\u00020\r2\u0006\u0010\u001E\u001A\u00020\n2\u0006\u0010\u001F\u001A\u00020\nH\u0014\u00A2\u0006\u0004\b \u0010!J7\u0010(\u001A\u00020\r2\u0006\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020\n2\u0006\u0010%\u001A\u00020\n2\u0006\u0010&\u001A\u00020\n2\u0006\u0010\'\u001A\u00020\nH\u0014\u00A2\u0006\u0004\b(\u0010)J\u0017\u0010+\u001A\u00020\r2\u0006\u0010*\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b+\u0010\u0013R\u001A\u0010-\u001A\b\u0012\u0004\u0012\u00020\n0,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b-\u0010.R\u001A\u0010/\u001A\b\u0012\u0004\u0012\u00020\n0,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b/\u0010.R\u001A\u00100\u001A\b\u0012\u0004\u0012\u00020\n0,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b0\u0010.R\u0016\u0010\u001C\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001C\u00101R\u0016\u0010\u0019\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0019\u00101R\u0016\u00102\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u00101R\u0016\u00103\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u00101R\u0016\u00104\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00101R\u0018\u0010\u0016\u001A\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0016\u00105\u00A8\u00068"}, d2 = {"Lcom/kakao/tv/player/widget/tag/KTVFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "updateChildPadding", "()V", "Landroid/view/View;", "child", "setChildPadding", "(Landroid/view/View;)V", "onViewAdded", "Lcom/kakao/tv/player/widget/tag/KTVFlowLayout$OnClickChildListener;", "onClickChildListener", "setOnClickChildListener", "(Lcom/kakao/tv/player/widget/tag/KTVFlowLayout$OnClickChildListener;)V", "childPaddingVertical", "setChildPaddingVertical", "(I)V", "childPaddingHorizontal", "setChildPaddingHorizontal", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "v", "onClick", "Ljava/util/ArrayList;", "lineChildCounts", "Ljava/util/ArrayList;", "lineWidths", "lineHeights", "I", "childSpacingHorizontal", "childSpacingVertical", "childGravity", "Lcom/kakao/tv/player/widget/tag/KTVFlowLayout$OnClickChildListener;", "Companion", "OnClickChildListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KTVFlowLayout extends ViewGroup implements View.OnClickListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/tag/KTVFlowLayout$Companion;", "", "()V", "GRAVITY_CENTER", "", "GRAVITY_END", "GRAVITY_START", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/tag/KTVFlowLayout$OnClickChildListener;", "", "Landroid/view/View;", "view", "", "index", "Lkotlin/L;", "onClickChild", "(Landroid/view/View;I)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnClickChildListener {
        void onClickChild(View arg1, int arg2);
    }

    public static final Companion Companion = null;
    public static final int GRAVITY_CENTER = 1;
    public static final int GRAVITY_END = 2;
    public static final int GRAVITY_START;
    private HashMap _$_findViewCache;
    private int childGravity;
    private int childPaddingHorizontal;
    private int childPaddingVertical;
    private int childSpacingHorizontal;
    private int childSpacingVertical;
    private final ArrayList lineChildCounts;
    private final ArrayList lineHeights;
    private final ArrayList lineWidths;
    private OnClickChildListener onClickChildListener;

    static {
        KTVFlowLayout.Companion = new Companion(null);
    }

    public KTVFlowLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public KTVFlowLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        this(context0, attributeSet0, 0);
    }

    public KTVFlowLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.lineChildCounts = new ArrayList();
        this.lineWidths = new ArrayList();
        this.lineHeights = new ArrayList();
        this.childPaddingHorizontal = -1;
        this.childPaddingVertical = -1;
        this.childSpacingHorizontal = -1;
        this.childSpacingVertical = -1;
        this.childGravity = 1;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.KTVFlowLayout, 0, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…able.KTVFlowLayout, 0, 0)");
            this.childPaddingHorizontal = typedArray0.getDimensionPixelSize(styleable.KTVFlowLayout_flow_paddingHorizontal, -1);
            this.childPaddingVertical = typedArray0.getDimensionPixelSize(styleable.KTVFlowLayout_flow_paddingVertical, -1);
            this.childSpacingHorizontal = typedArray0.getDimensionPixelSize(styleable.KTVFlowLayout_flow_spacingHorizontal, -1);
            this.childSpacingVertical = typedArray0.getDimensionPixelSize(styleable.KTVFlowLayout_flow_spacingVertical, -1);
            this.childGravity = typedArray0.getInt(styleable.KTVFlowLayout_flow_gravity, 1);
            typedArray0.recycle();
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        OnClickChildListener kTVFlowLayout$OnClickChildListener0 = this.onClickChildListener;
        if(kTVFlowLayout$OnClickChildListener0 != null) {
            kTVFlowLayout$OnClickChildListener0.onClickChild(view0, this.indexOfChild(view0));
        }
    }

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v14;
        int v4 = this.getPaddingLeft();
        int v5 = this.getPaddingTop();
        int v6 = v2 - v - this.getPaddingRight();
        this.getPaddingBottom();
        int v7 = this.lineChildCounts.size();
        int v9 = 0;
        for(int v8 = 0; v8 < v7; ++v8) {
            Object object0 = this.lineChildCounts.get(v8);
            A.checkNotNullExpressionValue(object0, "lineChildCounts[i]");
            int v10 = ((Number)object0).intValue();
            Object object1 = this.lineWidths.get(v8);
            A.checkNotNullExpressionValue(object1, "lineWidths[i]");
            int v11 = ((Number)object1).intValue();
            Object object2 = this.lineHeights.get(v8);
            A.checkNotNullExpressionValue(object2, "lineHeights[i]");
            int v12 = ((Number)object2).intValue();
            int v13 = this.childGravity;
            if(v13 == 0) {
                v14 = v4;
            }
            else {
                switch(v13) {
                    case 1: {
                        v14 = (v4 + v6 - v11) / 2;
                        break;
                    }
                    case 2: {
                        v14 = v6 - v11;
                        break;
                    }
                    default: {
                        throw new Exception(e.r(new StringBuilder("Invalid gravity value "), this.childGravity, '.'));
                    }
                }
            }
            for(int v15 = 0; v15 < v10; ++v15) {
                View view0 = this.getChildAt(v9 + v15);
                A.checkNotNullExpressionValue(view0, "child");
                view0.layout(v14, v5, view0.getMeasuredWidth() + v14, view0.getMeasuredHeight() + v5);
                v14 += view0.getMeasuredWidth() + this.childSpacingHorizontal;
            }
            v9 += v10;
            v5 += v12 + this.childSpacingVertical;
        }
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getSize(v) - this.getPaddingLeft() - this.getPaddingRight();
        this.measureChildren(v, v1);
        this.lineChildCounts.clear();
        this.lineWidths.clear();
        this.lineHeights.clear();
        int v3 = this.getChildCount();
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        for(int v4 = 0; v4 < v3; ++v4) {
            View view0 = this.getChildAt(v4);
            int v10 = v6 <= 1 ? 0 : this.childSpacingHorizontal;
            A.checkNotNullExpressionValue(view0, "child");
            if(view0.getMeasuredWidth() + (v5 + v10) <= v2) {
                ++v6;
                v5 = view0.getMeasuredWidth() + v10 + v5;
            }
            else {
                if(v5 > v7) {
                    v7 = v5;
                }
                this.lineChildCounts.add(v6);
                this.lineWidths.add(v5);
                this.lineHeights.add(v8);
                v5 = view0.getMeasuredWidth();
                v9 += v8;
                v9 = v4 >= v3 ? v9 + v8 : v9 + this.childSpacingVertical;
                v8 = 0;
                v6 = 1;
            }
            if(view0.getMeasuredHeight() > v8) {
                v8 = view0.getMeasuredHeight();
            }
        }
        if(v8 > 0) {
            this.lineChildCounts.add(v6);
            this.lineWidths.add(v5);
            this.lineHeights.add(v8);
            v9 += v8;
        }
        int v11 = this.getPaddingLeft();
        int v12 = this.getPaddingRight();
        int v13 = this.getPaddingTop();
        this.setMeasuredDimension(v12 + (v11 + v2), this.getPaddingBottom() + (v13 + v9));
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
        A.checkNotNullParameter(view0, "child");
        super.onViewAdded(view0);
        this.setChildPadding(view0);
        view0.setOnClickListener(this);
    }

    private final void setChildPadding(View view0) {
        int v = this.childPaddingHorizontal > -1 ? this.childPaddingHorizontal : view0.getPaddingLeft();
        int v1 = this.childPaddingHorizontal > -1 ? this.childPaddingHorizontal : view0.getPaddingRight();
        view0.setPadding(v, (this.childPaddingVertical > -1 ? this.childPaddingVertical : view0.getPaddingTop()), v1, (this.childPaddingVertical > -1 ? this.childPaddingVertical : view0.getPaddingBottom()));
    }

    public final void setChildPaddingHorizontal(int v) {
        this.childPaddingHorizontal = v;
        this.updateChildPadding();
    }

    public final void setChildPaddingVertical(int v) {
        this.childPaddingVertical = v;
        this.updateChildPadding();
    }

    public final void setOnClickChildListener(OnClickChildListener kTVFlowLayout$OnClickChildListener0) {
        A.checkNotNullParameter(kTVFlowLayout$OnClickChildListener0, "onClickChildListener");
        this.onClickChildListener = kTVFlowLayout$OnClickChildListener0;
    }

    private final void updateChildPadding() {
        for(Object object0: ViewGroupKt.getChildren(this)) {
            this.setChildPadding(((View)object0));
        }
    }
}

