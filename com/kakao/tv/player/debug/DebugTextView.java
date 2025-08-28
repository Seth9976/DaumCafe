package com.kakao.tv.player.debug;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.kakao.tv.player.R.color;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0016¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/debug/DebugTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/L;", "draw", "(Landroid/graphics/Canvas;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class DebugTextView extends AppCompatTextView {
    private HashMap _$_findViewCache;

    public DebugTextView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
    }

    public DebugTextView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0);
    }

    public DebugTextView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0, v);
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

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        int v2;
        A.checkNotNullParameter(canvas0, "canvas");
        if(this.getLayout() != null) {
            Layout layout0 = this.getLayout();
            A.checkNotNullExpressionValue(layout0, "layout");
            int v = layout0.getLineCount();
            Rect rect0 = new Rect();
            Paint paint0 = new Paint();
            paint0.setColor(h.getColor(this.getContext(), color.ktv_c_CC000000));
            for(int v1 = 0; v1 < v; ++v1) {
                rect0.top = this.getLayout().getLineTop(v1);
                rect0.left = (int)this.getLayout().getLineLeft(v1);
                rect0.right = (int)this.getLayout().getLineRight(v1);
                if(v1 + 1 == v) {
                    v2 = 0;
                }
                else {
                    Layout layout1 = this.getLayout();
                    A.checkNotNullExpressionValue(layout1, "layout");
                    v2 = (int)layout1.getSpacingAdd();
                }
                rect0.bottom = this.getLayout().getLineBottom(v1) - v2;
                canvas0.drawRect(rect0, paint0);
            }
            super.draw(canvas0);
        }
    }
}

