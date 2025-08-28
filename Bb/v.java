package Bb;

import Cb.b;
import Cb.d;
import Cb.g;
import Cb.j;
import Fb.a;
import android.graphics.Rect;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.dto.BoardInfoWithTemplate;
import net.daum.android.cafe.activity.write.memo.WriteFragment;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.activity.write.memo.widget.WriteEditorContentLayout;
import net.daum.android.cafe.activity.write.memo.widget.WriteEditorLinearLayout;
import net.daum.android.cafe.activity.write.memo.widget.WriteScrollView;
import net.daum.android.cafe.model.ArticleForUpdate;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WritableList;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class v extends a implements k, d, g, j {
    public static final int MAX_ALLOW_LAST_FOCUSING_COUNT = 10;
    public WriteFragment d;
    public CafeLayout e;
    public WriteScrollView f;
    public WriteEditorLinearLayout g;
    public n h;
    public final Rect i;
    public boolean j;
    public EditText k;
    public WriteEditorContentLayout l;
    public l m;
    public final WritableList n;
    public Board o;
    public WriteArticleSettingInfo p;
    public zb.d q;
    public boolean r;

    public v(O o0, View view0, String s, String s1) {
        super(o0, view0);
        this.i = new Rect();
        this.j = false;
        this.n = new WritableList();
        this.o = new Board();
        this.r = false;
        this.e.setOnClickNavigationBarMenuListener(new c(this, 2));
        this.m.setOnBottomViewCallback(this);
        this.f.setOverScrollMode(2);
        this.f.setDescendantFocusability(0x20000);
        this.f.setFocusable(true);
        this.f.setFocusableInTouchMode(true);
        this.f.setOnTouchListener(new r(this));
        this.f.setOnScrollViewListener(this);
        this.d();
    }

    @Override  // Fb.a
    public final void a() {
        this.d = (WriteFragment)this.c.getSupportFragmentManager().findFragmentByTag(WriteFragment.TAG);
        this.e = (CafeLayout)this.b.findViewById(T0.fragment_write_cafe_layout);
        this.f = (WriteScrollView)this.b.findViewById(T0.fragment_write_scrollview);
        this.g = (WriteEditorLinearLayout)this.b.findViewById(T0.fragment_write_scrollview_body);
        this.l = (WriteEditorContentLayout)this.b.findViewById(T0.fragment_write_editor_main_content);
        this.h = new n(this.c, this.b);
        this.m = new l(this.c, this.b);
    }

    public void addWritableLayout(List list0) {
        for(Object object0: list0) {
            this.g.addWritableLayout(((WritableData)object0), this.n, this);
            this.g(false);
        }
        this.f();
    }

    @Override  // Cb.d
    public void afterTextChanged(EditText editText0) {
        z.limitEditTextByCharLength(editText0, 600);
    }

    public void applyEditedWritableData(WritableData writableData0) {
        this.g.applyEditedWritable(writableData0);
        this.f();
    }

    public final void b() {
        EditText editText0 = this.k;
        if(editText0 == null) {
            return;
        }
        if(this.j) {
            vc.a.hide(editText0);
        }
    }

    public final void c(List list0, boolean z) {
        int v = list0.size();
        boolean z1 = false;
        boolean z2 = false;
        for(int v1 = 0; v1 < v; ++v1) {
            WritableData writableData0 = (WritableData)list0.get(v1);
            WriteContentType writeContentType0 = writableData0.getType();
            WritableList writableList0 = this.n;
            if(writeContentType0 == WriteContentType.TEXT && !z1) {
                this.g.addWritableLayout(writableData0, writableList0, this, z);
                z1 = true;
            }
            if(writableData0.getType() == WriteContentType.IMAGE && !z2) {
                this.g.addWritableLayout(writableData0, writableList0, this, z);
                z2 = true;
            }
            if(z2 && z1) {
                break;
            }
        }
        this.f();
    }

    public void composeWriteArticleEntity(WriteArticleEntity writeArticleEntity0) {
        writeArticleEntity0.setFldid(this.o.getFldid());
        writeArticleEntity0.setBoardtype(this.o.getBoardType());
        writeArticleEntity0.setMemoBoard(this.o.isMemoBoard());
        writeArticleEntity0.setSearchOpenBoard(this.o.isSearchOpen());
        writeArticleEntity0.updateWriteArticleEntity(this.p);
        writeArticleEntity0.setWritableDataInfoList(this.n.getWritableDataInfoList());
    }

    public final void d() {
        WritableContent writableContent0 = new WritableContent();
        this.n.addWritable(this.l);
        this.l.initWritable(writableContent0, this);
        this.g(true);
    }

    public void disableBoardView() {
        this.h.disableBoardView();
    }

    public static boolean e(b b0) {
        return b0.getWritableData().getType() == WriteContentType.TEXT && z.isEmpty(((WritableContent)b0.getWritableData()).getContent());
    }

    public final void f() {
        this.f.getViewTreeObserver().addOnGlobalLayoutListener(new t(this));
    }

    public final void g(boolean z) {
        EditText editText0 = this.l.getContentEditText();
        Boolean boolean0 = (Boolean)editText0.getTag();
        if(boolean0 != null && boolean0.booleanValue() == z) {
            return;
        }
        if(z) {
            this.f.getViewTreeObserver().addOnGlobalLayoutListener(new s(this, editText0));
        }
        else {
            editText0.setMinimumHeight(z0.getPx(40));
        }
        editText0.setTag(Boolean.valueOf(z));
    }

    public void initBoardList(String s, WritableBoardListResult writableBoardListResult0) {
        Member member0 = writableBoardListResult0.getMember();
        if(member0 == null) {
            member0 = new Member();
        }
        WriteArticleSettingInfo writeArticleSettingInfo0 = this.p;
        if(writeArticleSettingInfo0 == null) {
            this.p = new WriteArticleSettingInfo(this.o, member0);
        }
        else {
            writeArticleSettingInfo0.updateSettingInfo(this.o, member0);
        }
        this.m.setBoardInfo(this.p);
        this.m.setCafeInfo(writableBoardListResult0.getCafeInfo());
        this.h.initBoardInfo(writableBoardListResult0.getCafeInfo().getGrpcode(), s, writableBoardListResult0);
        this.showBottomBarWhenEmptyFldid(z.isEmpty(s));
    }

    public boolean isEmptyContents() {
        return this.n.isEmptyContents();
    }

    @Override  // Cb.g
    public boolean isUpdateArticleMode() {
        return this.d.isUpdateArticleMode();
    }

    @Override  // Cb.d
    public void onContentLayoutRemove(WriteEditorContentLayout writeEditorContentLayout0) {
        if(this.g.getChildCount(WriteContentType.TEXT) == 1) {
            return;
        }
        this.n.deleteWritable(writeEditorContentLayout0);
        this.g.removeView(writeEditorContentLayout0);
        if(writeEditorContentLayout0.getContentEditText() == this.k) {
            this.b();
            EditText editText0 = this.k;
            if(editText0 != null) {
                editText0.clearFocus();
                this.k.setCursorVisible(false);
                this.k = null;
            }
        }
    }

    @Override  // Cb.g
    public void onDeleteClick(Cb.a a0) {
        this.g.removeView(a0);
        this.f();
        this.n.deleteWritable(a0);
        List list0 = this.n.getWritableList();
        for(int v = list0.size() - 1; v > 0; --v) {
            if(v.e(((b)list0.get(v)))) {
                b b0 = (b)list0.get(v - 1);
                if(v.e(b0)) {
                    this.g.removeViewWithWritable(b0);
                    list0.remove(b0);
                }
            }
        }
        if(this.n.size() == 0 && this.g.getChildCount() == 1) {
            this.d();
            this.g.addView(this.l);
            return;
        }
        if(this.n.size() == 1 && this.n.hasNoMediaContent()) {
            this.g(true);
        }
    }

    @Override  // Cb.d
    public void onEditTextFocusChanged(EditText editText0, boolean z) {
        if(z) {
            editText0.setCursorVisible(true);
            this.k = editText0;
        }
    }

    @Override  // Cb.g
    public void onEmptySpaceClick(Cb.a a0, boolean z) {
        if(this.o.isMemoBoard()) {
            return;
        }
        int v = this.g.getPositionForThumbLayout(a0);
        this.g.addContentLayout(v + !z, this.n, this);
    }

    @Override  // Cb.g
    public void onImageEditClick(AttachableImage attachableImage0) {
        this.q.goToEditPhoto(attachableImage0);
    }

    @Override  // Bb.k
    public void onKeyboardVisibilityChanged(boolean z) {
        this.j = z;
    }

    @Override  // Cb.g
    public void onPreviewClick(WritableData writableData0) {
        if(writableData0.getType() == WriteContentType.IMAGE) {
            this.q.previewPhoto(((AttachableImage)writableData0));
        }
    }

    @Override  // Bb.k
    public void onRequestHideKeyboard() {
        this.b();
    }

    @Override  // Cb.j
    public void onScrollChanged(int v, int v1, int v2, int v3) {
        if(this.k == null) {
            this.b();
        }
        if(!this.j && this.f.getVisibility() == 0) {
            this.f.getHitRect(this.i);
            this.g.setImageByVisibility(this.i);
        }
    }

    @Override  // Cb.j
    public void onScrollSizeChanged(int v, int v1, int v2, int v3) {
        this.f.getVisibility();
    }

    public void onSelectBoard(Board board0) {
        this.o = board0;
        this.p.updateSettingInfo(board0);
        WritableList writableList0 = this.n;
        if(writableList0.trimWritableForMemo()) {
            this.g.trimChildLayout(this.h.getRootView(), writableList0);
        }
        this.f();
        this.m.onSelectBoard(this.p);
        this.m.setBottomBarVisibility(0);
        this.afterTextChanged(this.g.findFirstEditText());
    }

    @Override  // Cb.g
    public void onThumbClick() {
        this.b();
    }

    public void performIconClick(int v) {
        this.m.performIconClick(v);
    }

    public void saveTempArticle() {
        if(this.isEmptyContents()) {
            x0.showToast(this.c, Z0.WriteFragment_toast_need_contents);
            return;
        }
        this.q.saveTempWriteArticle(false);
    }

    public void setContents(ArticleForUpdate articleForUpdate0) {
        this.n.clear();
        this.g.trimChildLayout(this.h.getRootView(), this.n);
        this.p.updateSettingInfo(articleForUpdate0);
        this.c(articleForUpdate0.getWritableDataList(), true);
    }

    public void setContents(WriteArticleEntity writeArticleEntity0) {
        this.n.clear();
        this.g.trimChildLayout(this.h.getRootView(), this.n);
        this.p.updateSettingInfo(writeArticleEntity0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: writeArticleEntity0.getWritableDataInfoList()) {
            arrayList0.add(((WritableDataInfo)object0).getWritableData());
        }
        this.c(arrayList0, false);
    }

    public void setNavigationTitle(String s) {
        this.e.setNavigationBarTitle(s);
    }

    public void setResultBoardAndTemplate(BoardInfoWithTemplate boardInfoWithTemplate0) {
        if(this.d.isUpdateArticleMode() || this.r) {
            this.r = false;
            this.h.selectBoard(boardInfoWithTemplate0.getBoard());
        }
        else {
            this.h.selectBoard(boardInfoWithTemplate0.getBoard());
            if(this.n.size() == 0 && this.g.getChildCount() == 1) {
                this.d();
                this.g.addView(this.l);
            }
        }
    }

    public void setTemporaryArticle(boolean z) {
        this.r = z;
    }

    public void setWriteArticleSettingInfo(WriteArticleSettingInfo writeArticleSettingInfo0) {
        this.p = writeArticleSettingInfo0;
    }

    public void setWriteFragmentViewListener(zb.d d0) {
        this.q = d0;
        this.h.setWriteEditorInfo(d0);
        this.m.setWriteEditorInfo(this.n, d0);
    }

    public void showBottomBarWhenEmptyFldid(boolean z) {
        if(z) {
            this.m.setBottomBarVisibility(0);
        }
    }

    public void showTempCabinet() {
        this.m.showTempCabinetIcon();
    }

    public void updateTempCabinetCount(int v) {
        this.m.updateTempCabinetCount(v);
    }
}

