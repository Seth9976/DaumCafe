package com.kakao.kemoticon;

import android.view.View.OnClickListener;
import android.view.View;

public final class b implements View.OnClickListener {
    public final ViewHolder b;
    public final Emoticon c;

    public b(ViewHolder emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0, Emoticon emoticon0) {
        super();
        this.b = emoticonKeyboard$PagesAdapter$ThumbnailsAdapter$ViewHolder0;
        this.c = emoticon0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        ViewHolder.bind$lambda$1(this.b, this.c, view0);
    }
}

