package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.widget.AbsListView.SelectionBoundsAdjuster;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import k.a;
import k.f;
import k.g;
import k.h;
import k.j;
import q.E;
import q.p;
import q.t;
import r.T1;

public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, E {
    public t b;
    public ImageView c;
    public RadioButton d;
    public TextView e;
    public CheckBox f;
    public TextView g;
    public ImageView h;
    public ImageView i;
    public LinearLayout j;
    public final Drawable k;
    public final int l;
    public final Context m;
    public boolean n;
    public final Drawable o;
    public final boolean p;
    public LayoutInflater q;
    public boolean r;

    public ListMenuItemView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.listMenuViewStyle);
    }

    public ListMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0);
        T1 t10 = T1.obtainStyledAttributes(this.getContext(), attributeSet0, j.MenuView, v, 0);
        this.k = t10.getDrawable(j.MenuView_android_itemBackground);
        this.l = t10.getResourceId(j.MenuView_android_itemTextAppearance, -1);
        this.n = t10.getBoolean(j.MenuView_preserveIconSpacing, false);
        this.m = context0;
        this.o = t10.getDrawable(j.MenuView_subMenuArrow);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(null, new int[]{0x1010129}, a.dropDownListViewStyle, 0);
        this.p = typedArray0.hasValue(0);
        t10.recycle();
        typedArray0.recycle();
    }

    @Override  // android.widget.AbsListView$SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect0) {
        if(this.i != null && this.i.getVisibility() == 0) {
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.i.getLayoutParams();
            int v = rect0.top;
            rect0.top = this.i.getHeight() + linearLayout$LayoutParams0.topMargin + linearLayout$LayoutParams0.bottomMargin + v;
        }
    }

    private LayoutInflater getInflater() {
        if(this.q == null) {
            this.q = LayoutInflater.from(this.getContext());
        }
        return this.q;
    }

    @Override  // q.E
    public t getItemData() {
        return this.b;
    }

    @Override  // q.E
    public void initialize(t t0, int v) {
        this.b = t0;
        boolean z = false;
        this.setVisibility((t0.isVisible() ? 0 : 8));
        this.setTitle((this.prefersCondensedTitle() ? t0.getTitleCondensed() : t0.getTitle()));
        this.setCheckable(t0.isCheckable());
        if(t0.n.isShortcutsVisible() && (t0.n.isQwertyMode() ? t0.j : t0.h) != 0) {
            z = true;
        }
        this.setShortcut(z, (t0.n.isQwertyMode() ? t0.j : t0.h));
        this.setIcon(t0.getIcon());
        this.setEnabled(t0.isEnabled());
        this.setSubMenuArrowVisible(t0.hasSubMenu());
        this.setContentDescription(t0.getContentDescription());
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.setBackground(this.k);
        TextView textView0 = (TextView)this.findViewById(f.title);
        this.e = textView0;
        int v = this.l;
        if(v != -1) {
            textView0.setTextAppearance(this.m, v);
        }
        this.g = (TextView)this.findViewById(f.shortcut);
        ImageView imageView0 = (ImageView)this.findViewById(f.submenuarrow);
        this.h = imageView0;
        if(imageView0 != null) {
            imageView0.setImageDrawable(this.o);
        }
        this.i = (ImageView)this.findViewById(f.group_divider);
        this.j = (LinearLayout)this.findViewById(f.content);
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        if(this.c != null && this.n) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.c.getLayoutParams();
            int v2 = viewGroup$LayoutParams0.height;
            if(v2 > 0 && linearLayout$LayoutParams0.width <= 0) {
                linearLayout$LayoutParams0.width = v2;
            }
        }
        super.onMeasure(v, v1);
    }

    @Override  // q.E
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override  // q.E
    public void setCheckable(boolean z) {
        CheckBox checkBox0;
        RadioButton radioButton1;
        if(!z && this.d == null && this.f == null) {
            return;
        }
        if(this.b.isExclusiveCheckable()) {
            if(this.d == null) {
                RadioButton radioButton0 = (RadioButton)this.getInflater().inflate(g.abc_list_menu_item_radio, this, false);
                this.d = radioButton0;
                LinearLayout linearLayout0 = this.j;
                if(linearLayout0 == null) {
                    this.addView(radioButton0, -1);
                }
                else {
                    linearLayout0.addView(radioButton0, -1);
                }
            }
            radioButton1 = this.d;
            checkBox0 = this.f;
        }
        else {
            if(this.f == null) {
                CheckBox checkBox1 = (CheckBox)this.getInflater().inflate(g.abc_list_menu_item_checkbox, this, false);
                this.f = checkBox1;
                LinearLayout linearLayout1 = this.j;
                if(linearLayout1 == null) {
                    this.addView(checkBox1, -1);
                }
                else {
                    linearLayout1.addView(checkBox1, -1);
                }
            }
            radioButton1 = this.f;
            checkBox0 = this.d;
        }
        if(z) {
            radioButton1.setChecked(this.b.isChecked());
            if(radioButton1.getVisibility() != 0) {
                radioButton1.setVisibility(0);
            }
            if(checkBox0 != null && checkBox0.getVisibility() != 8) {
                checkBox0.setVisibility(8);
            }
        }
        else {
            CheckBox checkBox2 = this.f;
            if(checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.d;
            if(radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    @Override  // q.E
    public void setChecked(boolean z) {
        RadioButton radioButton1;
        if(this.b.isExclusiveCheckable()) {
            if(this.d == null) {
                RadioButton radioButton0 = (RadioButton)this.getInflater().inflate(g.abc_list_menu_item_radio, this, false);
                this.d = radioButton0;
                LinearLayout linearLayout0 = this.j;
                if(linearLayout0 == null) {
                    this.addView(radioButton0, -1);
                }
                else {
                    linearLayout0.addView(radioButton0, -1);
                }
            }
            radioButton1 = this.d;
        }
        else {
            if(this.f == null) {
                CheckBox checkBox0 = (CheckBox)this.getInflater().inflate(g.abc_list_menu_item_checkbox, this, false);
                this.f = checkBox0;
                LinearLayout linearLayout1 = this.j;
                if(linearLayout1 == null) {
                    this.addView(checkBox0, -1);
                }
                else {
                    linearLayout1.addView(checkBox0, -1);
                }
            }
            radioButton1 = this.f;
        }
        radioButton1.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.r = z;
        this.n = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView0 = this.i;
        if(imageView0 != null) {
            imageView0.setVisibility((this.p || !z ? 8 : 0));
        }
    }

    @Override  // q.E
    public void setIcon(Drawable drawable0) {
        boolean z = this.b.shouldShowIcon() || this.r;
        if(!z && !this.n) {
            return;
        }
        ImageView imageView0 = this.c;
        if(imageView0 == null && drawable0 == null && !this.n) {
            return;
        }
        if(imageView0 == null) {
            ImageView imageView1 = (ImageView)this.getInflater().inflate(g.abc_list_menu_item_icon, this, false);
            this.c = imageView1;
            LinearLayout linearLayout0 = this.j;
            if(linearLayout0 == null) {
                this.addView(imageView1, 0);
            }
            else {
                linearLayout0.addView(imageView1, 0);
            }
        }
        if(drawable0 == null && !this.n) {
            this.c.setVisibility(8);
            return;
        }
        ImageView imageView2 = this.c;
        if(!z) {
            drawable0 = null;
        }
        imageView2.setImageDrawable(drawable0);
        if(this.c.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
    }

    @Override  // q.E
    public void setShortcut(boolean z, char c) {
        String s;
        int v;
        if(z) {
            t t0 = this.b;
            v = 0;
            if(!t0.n.isShortcutsVisible() || (t0.n.isQwertyMode() ? t0.j : t0.h) == 0) {
                v = 8;
            }
            else {
                TextView textView0 = this.g;
                t t1 = this.b;
                int v1 = t1.n.isQwertyMode() ? t1.j : t1.h;
                if(v1 == 0) {
                    s = "";
                }
                else {
                    p p0 = t1.n;
                    Resources resources0 = p0.getContext().getResources();
                    StringBuilder stringBuilder0 = new StringBuilder();
                    if(ViewConfiguration.get(p0.getContext()).hasPermanentMenuKey()) {
                        stringBuilder0.append(resources0.getString(h.abc_prepend_shortcut_label));
                    }
                    int v2 = p0.isQwertyMode() ? t1.k : t1.i;
                    t.a(v2, 0x10000, resources0.getString(h.abc_menu_meta_shortcut_label), stringBuilder0);
                    t.a(v2, 0x1000, resources0.getString(h.abc_menu_ctrl_shortcut_label), stringBuilder0);
                    t.a(v2, 2, resources0.getString(h.abc_menu_alt_shortcut_label), stringBuilder0);
                    t.a(v2, 1, resources0.getString(h.abc_menu_shift_shortcut_label), stringBuilder0);
                    t.a(v2, 4, resources0.getString(h.abc_menu_sym_shortcut_label), stringBuilder0);
                    t.a(v2, 8, resources0.getString(h.abc_menu_function_shortcut_label), stringBuilder0);
                    switch(v1) {
                        case 8: {
                            stringBuilder0.append(resources0.getString(h.abc_menu_delete_shortcut_label));
                            break;
                        }
                        case 10: {
                            stringBuilder0.append(resources0.getString(h.abc_menu_enter_shortcut_label));
                            break;
                        }
                        case 0x20: {
                            stringBuilder0.append(resources0.getString(h.abc_menu_space_shortcut_label));
                            break;
                        }
                        default: {
                            stringBuilder0.append(((char)v1));
                        }
                    }
                    s = stringBuilder0.toString();
                }
                textView0.setText(s);
            }
        }
        else {
            v = 8;
        }
        if(this.g.getVisibility() != v) {
            this.g.setVisibility(v);
        }
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView0 = this.h;
        if(imageView0 != null) {
            imageView0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // q.E
    public void setTitle(CharSequence charSequence0) {
        if(charSequence0 != null) {
            this.e.setText(charSequence0);
            if(this.e.getVisibility() != 0) {
                this.e.setVisibility(0);
            }
        }
        else if(this.e.getVisibility() != 8) {
            this.e.setVisibility(8);
        }
    }

    @Override  // q.E
    public boolean showsIcon() {
        return this.r;
    }
}

