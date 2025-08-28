package com.kakao.tv.player.widget.tag;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.kakao.tv.player.R.styleable;
import com.kakao.tv.player.utils.PlayerQualityUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u001B\u0010\u0014\u001A\u00020\u000E2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0016\u001A\u00020\t\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001A\u001A\u00020\u000E2\u0006\u0010\u0019\u001A\u00020\t\u00A2\u0006\u0004\b\u001A\u0010\u0018J\u0015\u0010\u001D\u001A\u00020\u000E2\u0006\u0010\u001C\u001A\u00020\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0015\u0010 \u001A\u00020\u000E2\u0006\u0010\u001F\u001A\u00020\t\u00A2\u0006\u0004\b \u0010\u0018J\u0015\u0010\"\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020\t\u00A2\u0006\u0004\b\"\u0010\u0018R\u0016\u0010\u001C\u001A\u00020\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001C\u0010#R\u0016\u0010!\u001A\u00020\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b!\u0010#R\u0016\u0010\u001F\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010$R\u0016\u0010\u0019\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0019\u0010$R\u0016\u0010&\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u0016\u0010(\u001A\u00020%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b(\u0010\'R\u0016\u0010\u0016\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0016\u0010$\u00A8\u0006)"}, d2 = {"Lcom/kakao/tv/player/widget/tag/QualityFlowLayout;", "Lcom/kakao/tv/player/widget/tag/KTVFlowLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "child", "Lkotlin/L;", "onViewAdded", "(Landroid/view/View;)V", "", "", "qualities", "setQualities", "(Ljava/util/List;)V", "selectedIndex", "setSelectedIndex", "(I)V", "textSelectedColor", "setTextSelectedColor", "", "textSize", "setTextSize", "(F)V", "textColor", "setTextColor", "textBadgeSize", "setBadgeTextSize", "F", "I", "", "textBold", "Z", "textBadgeBold", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class QualityFlowLayout extends KTVFlowLayout {
    private HashMap _$_findViewCache;
    private int selectedIndex;
    private boolean textBadgeBold;
    private float textBadgeSize;
    private boolean textBold;
    private int textColor;
    private int textSelectedColor;
    private float textSize;

    public QualityFlowLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public QualityFlowLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        this(context0, attributeSet0, 0);
    }

    public QualityFlowLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.textColor = -1;
        this.textSelectedColor = 0xFFFFFF00;
        this.selectedIndex = -1;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.QualityFlowLayout, 0, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr….QualityFlowLayout, 0, 0)");
            int v1 = styleable.QualityFlowLayout_flow_qualitySize;
            Resources resources0 = context0.getResources();
            A.checkNotNullExpressionValue(resources0, "context.resources");
            this.textSize = (float)typedArray0.getDimensionPixelSize(v1, ((int)TypedValue.applyDimension(2, 11.0f, resources0.getDisplayMetrics())));
            int v2 = styleable.QualityFlowLayout_flow_qualityBadgeSize;
            Resources resources1 = context0.getResources();
            A.checkNotNullExpressionValue(resources1, "context.resources");
            this.textBadgeSize = (float)typedArray0.getDimensionPixelSize(v2, ((int)TypedValue.applyDimension(2, 8.0f, resources1.getDisplayMetrics())));
            this.textColor = typedArray0.getColor(styleable.QualityFlowLayout_flow_qualityColor, -1);
            this.textSelectedColor = typedArray0.getColor(styleable.QualityFlowLayout_flow_qualitySelectedColor, 0xFFFFFF00);
            this.textBold = typedArray0.getBoolean(styleable.QualityFlowLayout_flow_qualityBold, false);
            this.textBadgeBold = typedArray0.getBoolean(styleable.QualityFlowLayout_flow_qualityBadgeBold, false);
            typedArray0.recycle();
        }
    }

    @Override  // com.kakao.tv.player.widget.tag.KTVFlowLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.tag.KTVFlowLayout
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

    @Override  // com.kakao.tv.player.widget.tag.KTVFlowLayout
    public void onViewAdded(View view0) {
        A.checkNotNullParameter(view0, "child");
        super.onViewAdded(view0);
        if(view0 instanceof QualityTextView) {
            ((QualityTextView)view0).setTextColor(this.textColor);
            ((QualityTextView)view0).setTextSize(this.textSize);
            ((QualityTextView)view0).setBadgeTextSize(this.textBadgeSize);
        }
    }

    public final void setBadgeTextSize(int v) {
        this.textBadgeSize = (float)v;
        int v1 = this.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = this.getChildAt(v2);
            if(view0 instanceof QualityTextView) {
                ((QualityTextView)view0).setBadgeTextSize(((float)v));
            }
        }
    }

    public final void setQualities(List list0) {
        A.checkNotNullParameter(list0, "qualities");
        for(Object object0: list0) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            QualityTextView qualityTextView0 = new QualityTextView(context0);
            qualityTextView0.setQuality(PlayerQualityUtils.INSTANCE.getQualityFromLabel(((String)object0)), PlayerQualityUtils.INSTANCE.getBadgeFromLabel(((String)object0)));
            this.addView(qualityTextView0);
        }
    }

    public final void setSelectedIndex(int v) {
        int v1 = this.selectedIndex;
        if(v1 != v) {
            View view0 = this.getChildAt(v1);
            if(view0 instanceof QualityTextView) {
                view0.setSelected(false);
                ((QualityTextView)view0).setTextColor(this.textColor);
            }
            this.selectedIndex = v;
            View view1 = this.getChildAt(v);
            if(view1 instanceof QualityTextView) {
                view1.setSelected(true);
                ((QualityTextView)view1).setTextColor(this.textSelectedColor);
            }
        }
    }

    public final void setTextColor(int v) {
        this.textColor = v;
        int v1 = this.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = this.getChildAt(v2);
            if(view0 instanceof QualityTextView) {
                ((QualityTextView)view0).setTextColor(v);
            }
        }
    }

    public final void setTextSelectedColor(int v) {
        this.textSelectedColor = v;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            if(view0 instanceof QualityTextView) {
                ((QualityTextView)view0).setTextSize(f);
            }
        }
    }
}

