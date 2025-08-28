package gb;

import Ib.z3;
import android.text.Spanned;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.z1;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;
import u0.h;

public final class o extends z1 {
    public final z3 b;
    public final r c;

    public o(r r0, z3 z30) {
        this.c = r0;
        super(z30.getRoot());
        this.b = z30;
    }

    public void render() {
        r r0 = this.c;
        int v = 0;
        z3 z30 = this.b;
        if(r0.d.size() > 0) {
            z30.tvHotplyBoardCount.setVisibility(0);
            z30.flHeaderWrapper.setVisibility(0);
            int v1 = Z0.HotplyNotiSettingFragment_hotply_list_title;
            int v2 = r0.d.size();
            Spanned spanned0 = z.getTemplateMessage(r0.e, v1, new String[]{x.toHexColor(h.getColor(r0.e, Q0.type_red)), Integer.toString(v2)});
            z30.tvHotplyBoardCount.setText(spanned0);
            if(r0.d.size() == 20) {
                z30.llHotplyBoardArea.setVisibility(0);
                SettingManager.setHotplyTutorialClosed(true);
            }
            else {
                z30.llHotplyBoardArea.setVisibility(8);
            }
        }
        else {
            z30.llHotplyBoardArea.setVisibility(8);
            z30.tvHotplyBoardCount.setVisibility(8);
        }
        FrameLayout frameLayout0 = z30.flTutorial;
        if(SettingManager.isHotplyTutorialClosed() || r0.getData().size() == 0) {
            v = 8;
        }
        frameLayout0.setVisibility(v);
        Bb.h h0 = new Bb.h(this, 25);
        z30.btnTutorialClose.setOnClickListener(h0);
    }
}

