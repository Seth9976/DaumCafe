package com.kakao.emoticon.controller;

import B.e;
import android.content.Context;
import com.kakao.emoticon.ui.KeyboardEmoticonManager.ShowType;

public final class n {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public KeyboardEmoticonManager.ShowType e;
    public final Context f;
    public final KeyboardHeightHelper.KeyboardHeightCache g;

    public n(Context context0, int v, int v1, int v2, int v3) {
        super();
        this.e = KeyboardEmoticonManager.ShowType.DEFAULT;
        this.a = v2;
        this.b = v;
        this.c = v1;
        this.d = v3;
        this.f = context0;
        this.g = new KeyboardHeightHelper.KeyboardHeightCache(context0);
    }

    public final int a() {
        return this.isHeightTooSmall() ? this.c : Math.min(this.g.getLandscapeTabHeight(this.c), this.d);
    }

    public int getKeyboardHeight() {
        if(this.f.getResources().getConfiguration().orientation == 2) {
            return this.a();
        }
        return this.isHeightTooSmall() ? this.b : this.g.getPortraitTabHeight(this.b);
    }

    public int getKeyboardHeight(int v) {
        switch(v) {
            case 1: {
                return this.isHeightTooSmall() ? this.b : this.g.getPortraitTabHeight(this.b);
            }
            case 2: {
                return this.a();
            }
            default: {
                return 0;
            }
        }
    }

    public boolean isHeightTooSmall() {
        return this.f.getResources().getConfiguration().orientation != 2 && this.e != KeyboardEmoticonManager.ShowType.POPUP && this.g.getPortraitTabHeight(this.b) < this.a;
    }

    public void setKeyboardHeight(int v, int v1) {
        KeyboardHeightHelper.KeyboardHeightCache keyboardHeightHelper$KeyboardHeightCache0 = this.g;
        switch(v1) {
            case 1: {
                keyboardHeightHelper$KeyboardHeightCache0.setPortraitTabHeight(v);
                return;
            }
            case 2: {
                int v2 = this.d;
                if(v > v2) {
                    v = v2;
                }
                keyboardHeightHelper$KeyboardHeightCache0.setLandscapeTabHeight(v);
            }
        }
    }

    public void setShowType(KeyboardEmoticonManager.ShowType keyboardEmoticonManager$ShowType0) {
        this.e = keyboardEmoticonManager$ShowType0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KeyboardHeightHelper{portraitHeight=");
        stringBuilder0.append((this.isHeightTooSmall() ? this.b : this.g.getPortraitTabHeight(this.b)));
        stringBuilder0.append(", landscapeHeight=");
        stringBuilder0.append(this.a());
        stringBuilder0.append(", minPortraitHeight=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", defaultPortraitHeight=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", defaultLandscapeHeight=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", cachedPortraitHeight=");
        return e.r(stringBuilder0, this.g.getPortraitTabHeight(this.b), '}');
    }
}

