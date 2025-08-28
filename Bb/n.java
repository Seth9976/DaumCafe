package Bb;

import Ab.b;
import Fb.a;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.fragment.app.O;
import java.util.ArrayList;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.z;
import xd.m;
import zb.d;

public final class n extends a implements View.OnClickListener {
    public View d;
    public TextView e;
    public final ArrayList f;
    public d g;
    public String h;

    public n(O o0, View view0) {
        super(o0, view0);
        this.f = new ArrayList();
        this.h = "";
        this.e.setOnClickListener(this);
    }

    @Override  // Fb.a
    public final void a() {
        this.d = this.b.findViewById(T0.fragment_write_scrollview_header);
        this.e = (TextView)this.b.findViewById(T0.fragment_write_editor_header_select_board);
    }

    public void disableBoardView() {
        this.e.setEnabled(false);
        this.e.setTextColor(this.c.getResources().getColorStateList(Q0.type_5_disable));
    }

    public View getRootView() {
        return this.d;
    }

    public void initBoardInfo(String s, String s1, WritableBoardListResult writableBoardListResult0) {
        if(writableBoardListResult0.getBoard() != null) {
            this.f.addAll(writableBoardListResult0.getBoard());
        }
        this.h = s;
        this.setBoardByFldId(s1);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == T0.fragment_write_editor_header_select_board) {
            O o0 = this.c;
            if(C0.isEnableToShowDialog(o0, view0)) {
                ArrayList arrayList0 = this.f;
                if(arrayList0.size() != 0) {
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object0: arrayList0) {
                        arrayList1.add(z.replaceFullSpaceToHalfSpace(((Board)object0).getName()));
                    }
                    ArrayAdapter arrayAdapter0 = new ArrayAdapter(o0, V0.item_cafe_flatdialog_list, 0x1020014, arrayList1);
                    new m(o0).setTitle(Z0.select_board).setAdapter(arrayAdapter0, new b(this, 3)).setCancelable(true).show();
                }
            }
        }
    }

    public void selectBoard(Board board0) {
        this.e.setText(z.replaceFullSpaceToHalfSpace(board0.getName()));
        this.g.onSelectBoard(board0);
    }

    public void setBoardByFldId(String s) {
        if(z.isEmpty(s)) {
            this.e.setText(Z0.select_board);
            return;
        }
        for(Object object0: this.f) {
            Board board0 = (Board)object0;
            if(s.equals(board0.getFldid())) {
                this.g.requestArticleTemplateBoard(board0.getFldid());
                return;
            }
            if(false) {
                break;
            }
        }
    }

    public void setWriteEditorInfo(d d0) {
        this.g = d0;
    }
}

