package ob;

import Ib.A3;
import Rd.a;
import Va.b;
import android.content.Context;
import android.text.Editable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Keyword;
import net.daum.android.cafe.model.SuggestedKeywords;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.i;
import xd.m;
import xd.q;

public final class h extends LinearLayout {
    public static final int $stable;
    public static final d Companion;
    public final A3 b;
    public final String c;
    public final String d;
    public r e;
    public q f;
    public q g;
    public final e h;
    public final f i;
    public long j;
    public List k;

    static {
        h.Companion = new d(null);
        h.$stable = 8;
    }

    public h(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public h(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public h(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        A3 a30 = A3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(a30, "inflate(...)");
        this.b = a30;
        String s = context0.getString(Z0.select_board);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.c = s;
        String s1 = context0.getString(Z0.KeyWordNotiSettingFragment_select_cafe);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        this.d = s1;
        this.h = new e(this);
        this.i = new f(this);
        this.setOrientation(1);
        Spanned spanned0 = this.d(0);
        a30.tvKeywordListTitle.setText(spanned0);
        a30.btnSelectBoardArrow.setEnabled(false);
        a30.btnKeywordAdd.setEnabled(false);
        A.checkNotNullExpressionValue(a30.rlSelectCafe, "rlSelectCafe");
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(Button.class);
        String s2 = this.getContext().getString(Z0.acc_setting_keyword_cafe);
        j.applyAccessibilityInfo$default(a30.rlSelectCafe, d0, null, s2, null, null, null, 58, null);
        c c0 = new c(this, 0);
        a30.rlSelectCafe.setOnClickListener(c0);
        A.checkNotNullExpressionValue(a30.rlSelectBoard, "rlSelectBoard");
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(Button.class);
        String s3 = this.getContext().getString(Z0.acc_setting_keyword_board);
        j.applyAccessibilityInfo$default(a30.rlSelectBoard, d1, null, s3, null, null, null, 58, null);
        c c1 = new c(this, 1);
        a30.rlSelectBoard.setOnClickListener(c1);
        A.checkNotNullExpressionValue(a30.etKeyword, "etKeyword");
        g g0 = new g(this);
        a30.etKeyword.addTextChangedListener(g0);
        b b0 = new b(this, 6);
        a30.etKeyword.setOnFocusChangeListener(b0);
        G9.f f0 = new G9.f(this, 4);
        a30.etKeyword.setOnEditorActionListener(f0);
        c c2 = new c(this, 2);
        a30.btnKeywordAdd.setOnClickListener(c2);
    }

    public h(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static void a(h h0) {
        h.setSuggestKeywords$lambda$17(h0);
    }

    public static final A3 access$getBinding$p(h h0) {
        return h0.b;
    }

    public static final q access$getBoardListPopup$p(h h0) {
        return h0.g;
    }

    public static final q access$getCafeListPopup$p(h h0) {
        return h0.f;
    }

    public static final String access$getDefaultFldName$p(h h0) {
        return h0.c;
    }

    public static final String access$getGrpIdFromButton(h h0) {
        return h0.getGrpIdFromButton();
    }

    public static final r access$getListener$p(h h0) {
        return h0.e;
    }

    public static final void access$onSelectedCafe(h h0, String s, String s1) {
        h0.f(s, s1);
    }

    public static final void access$onTextChangeInputKeyword(h h0, Editable editable0) {
        A3 a30 = h0.b;
        if(!z.limitEditTextByByteLength(a30.etKeyword, 40) && !A.areEqual(editable0.toString(), a30.etKeyword.getTag())) {
            f f0 = h0.i;
            f0.cancel();
            long v = System.currentTimeMillis();
            if(v - h0.j > 300L) {
                r r0 = h0.e;
                if(r0 == null) {
                    A.throwUninitializedPropertyAccessException("listener");
                    r0 = null;
                }
                r0.onRequestData("INPUT", editable0.toString());
            }
            else {
                h0.setSuggestKeywords(new SuggestedKeywords());
                f0.start();
            }
            h0.j = v;
            a30.etKeyword.setTag(editable0.toString());
        }
    }

    public static final void access$setBoardSelectButton(h h0, String s, String s1, boolean z) {
        h0.b.tvSelectBoard.setTag(s);
        h0.b.tvSelectBoard.setText(s1);
        h0.b.tvSelectBoard.setEnabled(z);
        h0.b.btnSelectBoardArrow.setEnabled(z);
    }

    public final void b(View view0) {
        String s1;
        Keyword keyword0 = new Keyword();
        keyword0.setGrpid(this.getGrpIdFromButton());
        keyword0.setFldid(this.getFldIdFromButton());
        String s = this.b.etKeyword.getText().toString();
        r r0 = null;
        if(z.isNotEmpty(s)) {
            int v = s.length() - 1;
            int v1 = 0;
            boolean z = false;
            while(v1 <= v) {
                boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
                if(z) {
                    if(!z1) {
                        break;
                    }
                    --v;
                }
                else if(z1) {
                    ++v1;
                }
                else {
                    z = true;
                }
            }
            s1 = s.subSequence(v1, v + 1).toString();
        }
        else {
            s1 = null;
        }
        keyword0.setKeyword(s1);
        if(z.hasEmoji(keyword0.getKeyword())) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            new m(context0, 0, 2, null).setTitle(Z0.KeyWordNotiSetting_alert_not_allow_keyword).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.profile.view.G(28)).setOnCancelListener(new Ab.g(5)).setCancelable(true).show();
            return;
        }
        r r1 = this.e;
        if(r1 == null) {
            A.throwUninitializedPropertyAccessException("listener");
        }
        else {
            r0 = r1;
        }
        r0.onClick(view0, keyword0);
        this.clearKeyword();
    }

    public final q c(vd.b b0, int v, int v1) {
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        return new m(context0, 0, 2, null).setTitle(v).setSingleChoiceItems(b0, v1, this.h).setOnCancelListener(new wd.b()).setCancelable(true).create();
    }

    public final void clearKeyword() {
        this.b.etKeyword.setText("");
        this.b.tclvSuggest.clear();
        this.b.llNotTagCloud.setVisibility(8);
        this.b.tvSuggestTitle.setVisibility(4);
        this.b.etKeyword.clearFocus();
        this.b.etKeyword.setVisibility(0);
        Editable editable0 = this.b.etKeyword.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        this.g(true, editable0);
    }

    public final void createBoardList(List list0, int v) {
        A.checkNotNullParameter(list0, "boardList");
        vd.b b0 = new vd.b();
        b0.initialize(this.getContext(), lb.b.getBuilder());
        b0.addAll(list0);
        this.g = this.c(b0, Z0.select_board, v);
        A3 a30 = this.b;
        if(v >= 0) {
            Board board0 = (Board)list0.get(v);
            String s = board0.getFldid();
            A.checkNotNullExpressionValue(s, "getFldid(...)");
            String s1 = board0.getName();
            A.checkNotNullExpressionValue(s1, "getName(...)");
            a30.tvSelectBoard.setTag(s);
            a30.tvSelectBoard.setText(s1);
            a30.tvSelectBoard.setEnabled(true);
            a30.btnSelectBoardArrow.setEnabled(true);
            return;
        }
        a30.tvSelectBoard.setEnabled(true);
        a30.btnSelectBoardArrow.setEnabled(true);
    }

    public final Spanned d(int v) {
        Spanned spanned0 = z.getTemplateMessage(this.getContext(), Z0.KeyWordNotiSettingFragment_all_keyword_list_title, new String[]{x.toHexColor(u0.h.getColor(this.getContext(), Q0.type_red)), String.valueOf(v)});
        A.checkNotNullExpressionValue(spanned0, "getTemplateMessage(...)");
        return spanned0;
    }

    public final void e(View view0) {
        if(z.isEmpty(this.getGrpIdFromButton())) {
            return;
        }
        A3 a30 = this.b;
        if(z.isEmpty(a30.etKeyword.getText())) {
            x0.showToast(this.getContext(), Z0.KeyWordNotiSetting_alert_empty_input);
            return;
        }
        String s = a30.etKeyword.getText().toString();
        int v = s.length() - 1;
        int v1 = 0;
        boolean z = false;
        while(v1 <= v) {
            boolean z1 = A.compare(s.charAt((z ? v : v1)), 0x20) <= 0;
            if(z) {
                if(!z1) {
                    break;
                }
                --v;
            }
            else if(z1) {
                ++v1;
            }
            else {
                z = true;
            }
        }
        if(z.isEmpty(s.subSequence(v1, v + 1).toString())) {
            x0.showToast(this.getContext(), Z0.KeyWordNotiSettingFragment_invalid_keyword_add_error);
            return;
        }
        if(SettingManager.isPushSetting() && SettingManager.isPushKeywordFeed()) {
            this.b(view0);
            return;
        }
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.KeyWordNotiSettingFragment_keyword_alert_not_allow_push).setPositiveButton(Z0.ok, new i(this, 3)).setOnCancelListener(new Ab.c(this, 8)).setCancelable(true).show();
    }

    public final void f(String s, String s1) {
        if(s1.length() == 0) {
            s = this.d;
        }
        A3 a30 = this.b;
        a30.tvSelectCafe.setText(s);
        a30.tvSelectCafe.setTag(s1);
        boolean z = false;
        boolean z1 = s1.length() > 0;
        a30.etKeyword.setEnabled(z1);
        boolean z2 = s1.length() > 0;
        a30.btnKeywordAdd.setEnabled(z2);
        boolean z3 = s1.length() > 0;
        ViewKt.setVisibleOrGone(a30.etKeyword, z3);
        if(s1.length() == 0) {
            z = true;
        }
        Editable editable0 = a30.etKeyword.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        this.g(z, editable0);
    }

    public final void g(boolean z, Editable editable0) {
        A3 a30 = this.b;
        ViewKt.setVisibleOrGone(a30.tvNoEdit, z);
        if(z.isEmpty(editable0)) {
            a30.tvNoEdit.setText(Z0.KeyWordNotiSettingFragment_edit_keyword_hint);
            return;
        }
        a30.tvNoEdit.setText(editable0);
    }

    private final String getFldIdFromButton() {
        Object object0 = this.b.tvSelectBoard.getTag();
        String s = object0 instanceof String ? ((String)object0) : null;
        return s == null ? "" : s;
    }

    private final String getGrpIdFromButton() {
        Object object0 = this.b.tvSelectCafe.getTag();
        String s = object0 instanceof String ? ((String)object0) : null;
        return s == null ? "" : s;
    }

    public final int getSelectAreaHeight() {
        return this.b.llSelectArea.getMeasuredHeight() - this.b.tvKeywordListTitle.getMeasuredHeight();
    }

    public final void initCafeList(List list0) {
        A.checkNotNullParameter(list0, "cafeList");
        this.k = list0;
    }

    public final void initCafeSelectButton(CafeInfo cafeInfo0) {
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        String s = cafeInfo0.getEscapedName().toString();
        String s1 = cafeInfo0.getGrpid();
        A.checkNotNullExpressionValue(s1, "getGrpid(...)");
        this.f(s, s1);
    }

    public final void onDestroy() {
        Object object0 = this.getContext().getSystemService("input_method");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager)object0).hideSoftInputFromWindow(this.b.etKeyword.getWindowToken(), 0);
    }

    public final void setCount(int v, int v1) {
        Spanned spanned0;
        ViewKt.setVisibleOrGone(this.b.tvKeywordListTitle, v > 0);
        TextView textView0 = this.b.tvKeywordListTitle;
        if(A.areEqual(this.b.tvSelectCafe.getText(), this.d)) {
            spanned0 = this.d(v);
        }
        else {
            spanned0 = z.getTemplateMessage(this.getContext(), Z0.KeyWordNotiSettingFragment_keyword_list_title, new String[]{x.toHexColor(u0.h.getColor(this.getContext(), Q0.type_red)), String.valueOf(v), String.valueOf(v1)});
            A.checkNotNullExpressionValue(spanned0, "getTemplateMessage(...)");
        }
        textView0.setText(spanned0);
    }

    public final void setKeyword(String s) {
        A.checkNotNullParameter(s, "keyword");
        this.b.etKeyword.setText(s);
        this.b.etKeyword.setVisibility(8);
        Editable editable0 = this.b.etKeyword.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        this.g(true, editable0);
    }

    public final void setListener(r r0) {
        A.checkNotNullParameter(r0, "listener");
        this.e = r0;
    }

    public final void setSuggestKeywords(SuggestedKeywords suggestedKeywords0) {
        A.checkNotNullParameter(suggestedKeywords0, "result");
        List list0 = suggestedKeywords0.getList();
        int v = list0.size();
        A3 a30 = this.b;
        a30.tclvSuggest.clear();
        boolean z = true;
        ViewKt.setVisibleOrGone(a30.llNotTagCloud, v > 0);
        TextView textView0 = a30.tvSuggestTitle;
        if(v <= 0) {
            z = false;
        }
        ViewKt.setVisibleOrInVisible(textView0, z);
        for(int v1 = 0; v1 < v; ++v1) {
            a a0 = new a(0, ((String)list0.get(v1)));
            a30.tclvSuggest.add(a0);
        }
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d d0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d(this, 6);
        a30.tclvSuggest.setOnTagSelectListener(d0);
        gb.m m0 = new gb.m(this, 17);
        a30.tclvSuggest.post(m0);
    }

    private static final void setSuggestKeywords$lambda$17(h h0) {
        h0.b.tclvSuggest.drawTags();
    }

    public final void showCafeList() {
        q q0 = this.f;
        if(q0 != null) {
            q0.dismiss();
        }
        vd.b b0 = new vd.b();
        b0.initialize(this.getContext(), lb.d.getBuilder());
        List list0 = null;
        if(z.isEmpty(this.getGrpIdFromButton())) {
            List list1 = this.k;
            if(list1 == null) {
                A.throwUninitializedPropertyAccessException("cafeList");
            }
            else {
                list0 = list1;
            }
            b0.addAll(list0);
        }
        else {
            List list2 = this.k;
            if(list2 == null) {
                A.throwUninitializedPropertyAccessException("cafeList");
            }
            else {
                list0 = list2;
            }
            ArrayList arrayList0 = new ArrayList();
            Cafe cafe0 = new Cafe();
            cafe0.setGrpname(this.getResources().getString(Z0.NotiSettingFragment_noti_user_select_all));
            cafe0.setGrpid("");
            arrayList0.add(cafe0);
            arrayList0.addAll(list0);
            b0.addAll(arrayList0);
        }
        q q1 = this.c(b0, Z0.KeyWordNotiSettingFragment_select_cafe, 0);
        q1.show();
        this.f = q1;
    }
}

