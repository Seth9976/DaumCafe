package com.kakao.emoticon.ui.widget;

import D9.b;
import S6.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.ImageView.ScaleType;
import com.kakao.digitalitem.image.lib.t;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.controller.e;
import com.kakao.emoticon.model.DrawType;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.response.ItemSubType;
import com.kakao.emoticon.util.ActionTracker;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public final class EmoticonView extends t implements h {
    public boolean A;
    public EmoticonViewParam B;
    public boolean C;
    public DrawType D;
    public boolean E;
    public h F;

    public EmoticonView(Context context0) {
        super(context0);
        this.E = false;
        this.setOnLongClickListener(new b(this, 2));
    }

    public EmoticonView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
        this.setOnLongClickListener(new b(this, 2));
    }

    public EmoticonView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        int v1 = 0;
        this.E = false;
        if(KakaoEmoticon.isSupportDecodeScale()) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, new int[]{0x10100F4, 0x10100F5});
            try {
                int v2 = typedArray0.getLayoutDimension(0, -1) <= 0 ? 0 : typedArray0.getDimensionPixelSize(0, -1);
                if(typedArray0.getLayoutDimension(1, -1) > 0) {
                    v1 = typedArray0.getDimensionPixelSize(1, -1);
                }
                typedArray0.recycle();
                if(v2 > 0 || v1 > 0) {
                    this.setAnimatedImageSize(v2, v1);
                }
            }
            catch(Exception unused_ex) {
            }
        }
        this.setOnLongClickListener(new b(this, 2));
    }

    public void enableAutoSoundPlay(boolean z) {
        this.A = z;
    }

    public static void f(EmoticonView emoticonView0, EmoticonViewParam emoticonViewParam0, View.OnClickListener view$OnClickListener0) {
        emoticonView0.getClass();
        if(emoticonViewParam0 != null) {
            JSONObject jSONObject0 = new JSONObject();
            try {
                jSONObject0.put("id", String.format(Locale.US, "%s_%03d", emoticonViewParam0.getEmoticonId(), emoticonViewParam0.getResourceId()));
                jSONObject0.put("t", emoticonViewParam0.getEmoticonType().getType());
            }
            catch(JSONException jSONException0) {
                jSONException0.printStackTrace();
            }
            ActionTracker.pushLog("A003", "01", jSONObject0);
            emoticonView0.super.startAnimation();
            if(emoticonViewParam0.getEmoticonType() == ItemSubType.SOUND_STICKER || emoticonViewParam0.getEmoticonType() == ItemSubType.SOUND_EMOTICON) {
                emoticonView0.playSoundIfSoundEmoticon();
            }
            if(view$OnClickListener0 != null) {
                view$OnClickListener0.onClick(emoticonView0);
            }
        }
    }

    public boolean isAutoSoundPlay() {
        return this.A;
    }

    @Override  // com.kakao.digitalitem.image.lib.t
    public boolean isSetImageNeedToRunOnMainThread() {
        return super.isSetImageNeedToRunOnMainThread();
    }

    public void loadEmoticon(EmoticonViewParam emoticonViewParam0, h h0) {
        this.loadEmoticon(emoticonViewParam0, h0, null);
    }

    public void loadEmoticon(EmoticonViewParam emoticonViewParam0, h h0, View.OnClickListener view$OnClickListener0) {
        this.setLongClickable(true);
        this.setOnClickListener(new A9.b(this, 3, emoticonViewParam0, view$OnClickListener0));
        if(this.B != null && !this.B.equals(emoticonViewParam0)) {
            this.setImageBitmap(null);
            this.clearView();
        }
        this.D = DrawType.EMOTICON;
        this.E = false;
        this.B = emoticonViewParam0;
        this.F = h0;
        e.INSTANCE.loadEmoticon(this, emoticonViewParam0, this);
    }

    public void loadThumbnail(EmoticonViewParam emoticonViewParam0, h h0) {
        this.D = DrawType.THUMB;
        this.setLongClickable(false);
        this.clearView();
        this.E = false;
        this.B = emoticonViewParam0;
        this.F = h0;
        e.INSTANCE.loadThumbnail(this, emoticonViewParam0, this);
    }

    @Override  // android.widget.ImageView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.C) {
            EmoticonViewParam emoticonViewParam0 = this.B;
            if(emoticonViewParam0 != null) {
                EmoticonView emoticonView0 = null;
                DrawType drawType0 = this.D;
                if(drawType0 != null) {
                    if(drawType0 == DrawType.EMOTICON) {
                        e e0 = e.INSTANCE;
                        if(!this.E) {
                            emoticonView0 = this;
                        }
                        e0.loadEmoticon(this, emoticonViewParam0, emoticonView0);
                        return;
                    }
                    e e1 = e.INSTANCE;
                    if(!this.E) {
                        emoticonView0 = this;
                    }
                    e1.loadThumbnail(this, emoticonViewParam0, emoticonView0);
                }
            }
        }
    }

    @Override  // S6.h
    public void onLoadComplete() {
        this.E = true;
        h h0 = this.F;
        if(h0 != null) {
            h0.onLoadComplete();
        }
    }

    @Override  // S6.h
    public void onLoadFailed() {
        this.E = true;
        h h0 = this.F;
        if(h0 != null) {
            h0.onLoadFailed();
        }
    }

    public void setChildOfRecyclerView(boolean z) {
        this.C = z;
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    @Override  // com.kakao.digitalitem.image.lib.t
    public void setVisibility(int v) {
        super.setVisibility(v);
        if(v != 0) {
            this.stopAnimation();
        }
    }

    @Override  // com.kakao.digitalitem.image.lib.t
    public void stopAnimation() {
        super.stopAnimation();
        this.stopSoundEmoticon();
    }
}

