package com.kakao.tv.player.widget.tag;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.G0;
import com.kakao.tv.player.R.styleable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\tH\u0014¢\u0006\u0004\b\u000F\u0010\u0010J7\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0013\u001A\u00020\t2\u0006\u0010\u0014\u001A\u00020\t2\u0006\u0010\u0015\u001A\u00020\t2\u0006\u0010\u0016\u001A\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001B\u001A\u00020\u000E2\u0006\u0010\u001A\u001A\u00020\u0019¢\u0006\u0004\b\u001B\u0010\u001CJ\u0015\u0010\u001E\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\t¢\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010!\u001A\u00020\u000E2\u0006\u0010 \u001A\u00020\u0011¢\u0006\u0004\b!\u0010\"J!\u0010&\u001A\u00020\u000E2\b\u0010$\u001A\u0004\u0018\u00010#2\b\u0010%\u001A\u0004\u0018\u00010#¢\u0006\u0004\b&\u0010\'J\u0017\u0010&\u001A\u00020\u000E2\b\u0010$\u001A\u0004\u0018\u00010#¢\u0006\u0004\b&\u0010(J\u0017\u0010)\u001A\u00020\u000E2\b\u0010%\u001A\u0004\u0018\u00010#¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001A\u00020\u000E2\u0006\u0010\u001A\u001A\u00020\u0019¢\u0006\u0004\b*\u0010\u001CJ\u0015\u0010+\u001A\u00020\u000E2\u0006\u0010 \u001A\u00020\u0011¢\u0006\u0004\b+\u0010\"R\u0014\u0010-\u001A\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001A\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.¨\u00060"}, d2 = {"Lcom/kakao/tv/player/widget/tag/QualityTextView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/L;", "onMeasure", "(II)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "", "size", "setTextSize", "(F)V", "color", "setTextColor", "(I)V", "bold", "setTextBold", "(Z)V", "", "quality", "badge", "setQuality", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "setBadge", "setBadgeTextSize", "setBadgeBold", "Landroid/widget/TextView;", "textQuality", "Landroid/widget/TextView;", "textBadge", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class QualityTextView extends ViewGroup {
    private HashMap _$_findViewCache;
    private final TextView textBadge;
    private final TextView textQuality;

    public QualityTextView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public QualityTextView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        this(context0, attributeSet0, 0);
    }

    public QualityTextView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        TextView textView0 = new TextView(context0);
        textView0.setIncludeFontPadding(false);
        textView0.setImportantForAccessibility(2);
        this.addView(textView0);
        this.textBadge = textView0;
        TextView textView1 = new TextView(context0);
        textView1.setIncludeFontPadding(false);
        textView1.setImportantForAccessibility(2);
        this.addView(textView1);
        this.textQuality = textView1;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.QualityTextView, 0, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…le.QualityTextView, 0, 0)");
            int v1 = styleable.QualityTextView_qualitySize;
            Resources resources0 = context0.getResources();
            A.checkNotNullExpressionValue(resources0, "context.resources");
            this.setTextSize(((float)typedArray0.getDimensionPixelSize(v1, ((int)TypedValue.applyDimension(2, 11.0f, resources0.getDisplayMetrics())))));
            this.setTextColor(typedArray0.getColor(styleable.QualityTextView_qualityColor, -1));
            String s = typedArray0.getString(styleable.QualityTextView_qualityText);
            this.setTextBold(typedArray0.getBoolean(styleable.QualityTextView_qualityTextBold, false));
            this.setQuality(s, typedArray0.getString(styleable.QualityTextView_qualityBadgeText));
            this.setBadgeBold(typedArray0.getBoolean(styleable.QualityTextView_qualityBadgeTextBold, false));
            int v2 = styleable.QualityTextView_qualityBadgeSize;
            Resources resources1 = context0.getResources();
            A.checkNotNullExpressionValue(resources1, "context.resources");
            this.setBadgeTextSize(((float)typedArray0.getDimensionPixelSize(v2, ((int)TypedValue.applyDimension(2, 8.0f, resources1.getDisplayMetrics())))));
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

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getPaddingLeft();
        int v5 = this.getPaddingTop();
        int v6 = this.getMeasuredWidth();
        int v7 = this.getPaddingRight();
        int v8 = this.getMeasuredHeight();
        int v9 = this.getPaddingBottom();
        int v10 = v4 + (v6 - v7) - this.textQuality.getMeasuredWidth() - this.textBadge.getMeasuredWidth() >> 1;
        int v11 = v5 + (v8 - v9) - this.textQuality.getMeasuredHeight() >> 1;
        int v12 = this.textQuality.getMeasuredWidth();
        int v13 = this.textQuality.getMeasuredHeight();
        this.textQuality.layout(v10, v11, v12 + v10, v13 + v11);
        int v14 = this.textQuality.getMeasuredWidth();
        int v15 = this.textQuality.getMeasuredWidth();
        int v16 = this.textBadge.getMeasuredWidth();
        int v17 = this.textQuality.getMeasuredHeight();
        this.textBadge.layout(v14 + v10, v11, v16 + (v15 + v10), v17 + v11);
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        int v5;
        int v2;
        this.measureChildren(v, v1);
        if(View.MeasureSpec.getMode(v) == 0x40000000) {
            v2 = View.MeasureSpec.getSize(v);
        }
        else {
            int v3 = this.textQuality.getMeasuredWidth();
            int v4 = this.textBadge.getMeasuredWidth();
            v2 = this.getPaddingLeft() + (v4 + v3) + this.getPaddingRight();
        }
        if(View.MeasureSpec.getMode(v1) == 0x40000000) {
            v5 = View.MeasureSpec.getSize(v1);
        }
        else {
            int v6 = this.textQuality.getMeasuredHeight();
            int v7 = this.getPaddingTop();
            v5 = this.getPaddingBottom() + (v7 + v6);
        }
        this.setMeasuredDimension(Math.max(v2, G0.getMinimumWidth(this)), Math.max(v5, G0.getMinimumHeight(this)));
    }

    public final void setBadge(String s) {
        this.textBadge.setText(s);
    }

    public final void setBadgeBold(boolean z) {
        this.textBadge.setTypeface((z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT));
    }

    public final void setBadgeTextSize(float f) {
        this.textBadge.setTextSize(0, f);
    }

    public final void setQuality(String s) {
        this.textQuality.setText(s);
    }

    public final void setQuality(String s, String s1) {
        this.setQuality(s);
        this.setBadge(s1);
    }

    public final void setTextBold(boolean z) {
        this.textQuality.setTypeface((z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT));
    }

    public final void setTextColor(int v) {
        this.textQuality.setTextColor(v);
        this.textBadge.setTextColor(v);
    }

    public final void setTextSize(float f) {
        this.textQuality.setTextSize(0, f);
    }
}

