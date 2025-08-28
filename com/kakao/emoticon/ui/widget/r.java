package com.kakao.emoticon.ui.widget;

import android.view.ViewGroup;

public final class r {
    public int a;
    public boolean b;
    public ViewGroup c;

    public r(int v, boolean z, ViewGroup viewGroup0) {
        super();
        this.a = v;
        this.b = z;
        this.c = viewGroup0;
    }

    public void setAutoSoundPlay(boolean z) {
        this.b = z;
    }

    public void setScrollContainer(ViewGroup viewGroup0) {
        this.c = viewGroup0;
    }

    public void setSize(int v) {
        this.a = v;
    }
}

