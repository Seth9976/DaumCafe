package com.kakao.emoticon.ui.widget;

import B6.d;
import L6.a;
import T6.b;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.digitalitem.image.lib.C;
import com.kakao.digitalitem.image.lib.l;
import com.kakao.emoticon.controller.e;
import com.kakao.emoticon.model.DrawType;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.response.ItemSubType;
import com.kakao.emoticon.util.ActionTracker;
import com.kakao.emoticon.util.ScreenUtils;
import java.util.Locale;
import l.w;
import org.json.JSONException;
import org.json.JSONObject;
import u0.h;

public final class s extends l {
    public final EmoticonViewParam D;
    public final TextView E;
    public final C F;
    public final boolean G;
    public final ViewGroup H;
    public Rect I;

    public s(TextView textView0, EmoticonViewParam emoticonViewParam0, r r0, C c0) {
        super();
        this.G = true;
        this.b = textView0.getContext();
        this.D = emoticonViewParam0;
        this.E = textView0;
        this.F = c0;
        try {
            b b0 = new b(emoticonViewParam0, DrawType.EMOTICON);
            a a0 = b0.getSignature();
            if(e.INSTANCE.isCachedItem(a0, b0.getEmoticonId())) {
                this.setImageDrawable(h.getDrawable(this.b, d.icon_emoticon_transparent));
            }
            else {
                this.setImageDrawable(h.getDrawable(this.b, d.emoticon_not_found_padding));
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            this.setImageDrawable(h.getDrawable(this.b, d.emoticon_not_found_padding));
        }
        if(r0 == null) {
            int v = ScreenUtils.INSTANCE.dp2px(100.0f);
            int v1 = ScreenUtils.INSTANCE.dp2px(100.0f);
            this.r = v;
            this.s = v1;
        }
        else {
            this.H = r0.c;
            this.G = r0.b;
            this.r = r0.a;
            this.s = r0.a;
        }
        textView0.setMovementMethod(U6.s.getInstance());
        this.setOnIndexChangeListener(new p(textView0));
        textView0.addOnAttachStateChangeListener(new q(this));
        this.setStartAnimationWhenImageLoaded(false);
        t.getInstance().add(this);
        e.INSTANCE.loadEmoticon(this, emoticonViewParam0, null);
        C c1 = this.F;
        if(c1 != null) {
            this.setOnPreparedListener(c1);
            return;
        }
        this.setOnPreparedListener(new p(textView0));
    }

    public boolean contains(int v, int v1) {
        return this.I == null ? false : this.I.contains(v, v1);
    }

    @Override  // com.kakao.digitalitem.image.lib.l
    public void draw(Canvas canvas0, CharSequence charSequence0, int v, int v1, float f, int v2, int v3, int v4, Paint paint0) {
        Rect rect0 = new Rect();
        TextView textView0 = this.E;
        ViewGroup viewGroup0 = this.H;
        if(viewGroup0 == null) {
            rect0.left = textView0.getScrollX();
            rect0.top = textView0.getScrollY();
            int v9 = rect0.left;
            rect0.right = textView0.getRight() - textView0.getLeft() + v9;
            int v10 = rect0.top;
            rect0.bottom = textView0.getBottom() - textView0.getTop() + v10;
        }
        else {
            int v5 = viewGroup0.getScrollY();
            int v6 = viewGroup0.getScrollX();
            if(!(viewGroup0 instanceof ListView)) {
                if(viewGroup0 instanceof RecyclerView) {
                    v6 = Math.abs(((RecyclerView)viewGroup0).computeHorizontalScrollOffset());
                    v5 = Math.abs(((RecyclerView)viewGroup0).computeVerticalScrollOffset());
                }
            }
            else if(viewGroup0.getChildAt(0) != null) {
                v5 = Math.abs(viewGroup0.getChildAt(0).getTop());
            }
            rect0.left = v6 - textView0.getPaddingLeft();
            rect0.top = v5 - textView0.getPaddingTop();
            int v7 = rect0.left;
            rect0.right = viewGroup0.getRight() - viewGroup0.getLeft() + v7;
            int v8 = rect0.top;
            rect0.bottom = viewGroup0.getBottom() - viewGroup0.getTop() + v8;
        }
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            return;
        }
        int v11 = v4 - drawable0.getBounds().bottom;
        if(this.mVerticalAlignment == 1) {
            v11 -= paint0.getFontMetricsInt().descent;
        }
        Rect rect1 = new Rect(((int)f), v11, drawable0.getBounds().right + ((int)f), drawable0.getBounds().bottom + v11);
        this.I = rect1;
        boolean z = rect0.intersect(rect1);
        EmoticonViewParam emoticonViewParam0 = this.D;
        if(!z) {
            if(emoticonViewParam0.getEmoticonType() != ItemSubType.STICKER && this.isAnimating()) {
                this.stopAnimation();
                if(this.c != null) {
                    this.c.clearFrames();
                }
            }
        }
        else if(emoticonViewParam0.getEmoticonType() != ItemSubType.STICKER) {
            this.startAnimation();
        }
        super.draw(canvas0, charSequence0, v, v1, f, v2, v3, v4, paint0);
    }

    public View getAttachedView() {
        return this.E;
    }

    public EmoticonViewParam getEmoticonViewParam() {
        return this.D;
    }

    public boolean isAutoSoundPlay() {
        return this.G;
    }

    @Override  // com.kakao.digitalitem.image.lib.l
    public boolean isSetImageNeedToRunOnMainThread() {
        return super.isSetImageNeedToRunOnMainThread();
    }

    public void onClick(View view0) {
        this.startAnimation();
        this.playSoundIfSoundEmoticon();
    }

    public void onLongClick(View view0, int v, int v1) {
        EmoticonViewParam emoticonViewParam0 = this.D;
        if(view0 instanceof EditText) {
            return;
        }
        JSONObject jSONObject0 = new JSONObject();
        try {
            jSONObject0.put("id", String.format(Locale.US, "%s_%03d", emoticonViewParam0.getEmoticonId(), emoticonViewParam0.getResourceId()));
            jSONObject0.put("t", emoticonViewParam0.getEmoticonType().getType());
        }
        catch(JSONException jSONException0) {
            jSONException0.printStackTrace();
        }
        ActionTracker.pushLog("A003", "02", jSONObject0);
        j j0 = (j)j.getInstance(emoticonViewParam0);
        if(j0 != null) {
            j0.show(((w)view0.getContext()).getSupportFragmentManager(), "EmoticonInfoDialogFragment");
        }
    }

    public void stopEmoticonSpan() {
        this.a();
        if(this.c != null) {
            this.c.clearFrames();
        }
    }
}

