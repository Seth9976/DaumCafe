package net.daum.android.cafe.activity.setting;

import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.chat.BlockCafe;
import xd.m;

public final class l implements AdapterView.OnItemClickListener {
    public final p b;

    public l(p p0) {
        super();
        this.b = p0;
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        if(view0.getId() == T0.item_chat_block_button_unblock) {
            this.b.r = (BlockCafe)this.b.n.getItem(v);
            new m(this.b.getActivity()).setTitle((this.b.h ? Z0.ChatBlockSettingFragment_chat_unblock_confirm : Z0.ChatBlockSettingFragment_chat_cafe_unblock_confirm)).setPositiveButton(Z0.ChatBlockSettingFragment_chat_unblock, new o(this.b)).setNegativeButton(Z0.cancel, new n()).setCancelable(true).show();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
    }
}

