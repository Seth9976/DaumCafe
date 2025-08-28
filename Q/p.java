package q;

import A0.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.KeyCharacterMap.KeyData;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.K0;
import androidx.core.view.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import u0.h;

public class p implements a {
    public static final int[] A;
    public final Context a;
    public final Resources b;
    public boolean c;
    public boolean d;
    public n e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public int l;
    public ContextMenu.ContextMenuInfo m;
    public CharSequence n;
    public Drawable o;
    public View p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public final ArrayList v;
    public final CopyOnWriteArrayList w;
    public t x;
    public boolean y;
    public boolean z;

    static {
        p.A = new int[]{1, 4, 5, 3, 2, 0};
    }

    public p(Context context0) {
        super();
        this.l = 0;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = new ArrayList();
        this.w = new CopyOnWriteArrayList();
        this.y = false;
        this.a = context0;
        this.b = context0.getResources();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        this.g(true);
    }

    public final t a(int v, int v1, int v2, CharSequence charSequence0) {
        int v6;
        int v3 = (0xFFFF0000 & v2) >> 16;
        if(v3 < 0 || v3 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int v4 = p.A[v3] << 16 | 0xFFFF & v2;
        t t0 = new t(this, v, v1, v2, v4, charSequence0, this.l);
        ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0 = this.m;
        if(contextMenu$ContextMenuInfo0 != null) {
            t0.E = contextMenu$ContextMenuInfo0;
        }
        ArrayList arrayList0 = this.f;
        for(int v5 = arrayList0.size() - 1; true; --v5) {
            v6 = 0;
            if(v5 < 0) {
                break;
            }
            if(((t)arrayList0.get(v5)).getOrdering() <= v4) {
                v6 = v5 + 1;
                break;
            }
        }
        arrayList0.add(v6, t0);
        this.onItemsChanged(true);
        return t0;
    }

    @Override  // android.view.Menu
    public MenuItem add(int v) {
        return this.a(0, 0, 0, this.b.getString(v));
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, int v3) {
        return this.a(v, v1, v2, this.b.getString(v3));
    }

    @Override  // android.view.Menu
    public MenuItem add(int v, int v1, int v2, CharSequence charSequence0) {
        return this.a(v, v1, v2, charSequence0);
    }

    @Override  // android.view.Menu
    public MenuItem add(CharSequence charSequence0) {
        return this.a(0, 0, 0, charSequence0);
    }

    @Override  // android.view.Menu
    public int addIntentOptions(int v, int v1, int v2, ComponentName componentName0, Intent[] arr_intent, Intent intent0, int v3, MenuItem[] arr_menuItem) {
        PackageManager packageManager0 = this.a.getPackageManager();
        List list0 = packageManager0.queryIntentActivityOptions(componentName0, arr_intent, intent0, 0);
        int v5 = list0 == null ? 0 : list0.size();
        if((v3 & 1) == 0) {
            this.removeGroup(v);
        }
        for(int v4 = 0; v4 < v5; ++v4) {
            ResolveInfo resolveInfo0 = (ResolveInfo)list0.get(v4);
            Intent intent1 = new Intent((resolveInfo0.specificIndex >= 0 ? arr_intent[resolveInfo0.specificIndex] : intent0));
            intent1.setComponent(new ComponentName(resolveInfo0.activityInfo.applicationInfo.packageName, resolveInfo0.activityInfo.name));
            MenuItem menuItem0 = this.add(v, v1, v2, resolveInfo0.loadLabel(packageManager0)).setIcon(resolveInfo0.loadIcon(packageManager0)).setIntent(intent1);
            if(arr_menuItem != null) {
                int v6 = resolveInfo0.specificIndex;
                if(v6 >= 0) {
                    arr_menuItem[v6] = menuItem0;
                }
            }
        }
        return v5;
    }

    public void addMenuPresenter(D d0) {
        this.addMenuPresenter(d0, this.a);
    }

    public void addMenuPresenter(D d0, Context context0) {
        WeakReference weakReference0 = new WeakReference(d0);
        this.w.add(weakReference0);
        d0.initForMenu(context0, this);
        this.k = true;
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v) {
        return this.addSubMenu(0, 0, 0, this.b.getString(v));
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, int v3) {
        return this.addSubMenu(v, v1, v2, this.b.getString(v3));
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(int v, int v1, int v2, CharSequence charSequence0) {
        t t0 = this.a(v, v1, v2, charSequence0);
        SubMenu subMenu0 = new L(this.a, this, t0);
        t0.setSubMenu(((L)subMenu0));
        return subMenu0;
    }

    @Override  // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence0) {
        return this.addSubMenu(0, 0, 0, charSequence0);
    }

    public boolean b(p p0, t t0) {
        return this.e != null && this.e.onMenuItemSelected(p0, t0);
    }

    public final t c(int v, KeyEvent keyEvent0) {
        ArrayList arrayList0 = this.v;
        arrayList0.clear();
        this.d(arrayList0, v, keyEvent0);
        if(arrayList0.isEmpty()) {
            return null;
        }
        int v1 = keyEvent0.getMetaState();
        KeyCharacterMap.KeyData keyCharacterMap$KeyData0 = new KeyCharacterMap.KeyData();
        keyEvent0.getKeyData(keyCharacterMap$KeyData0);
        int v2 = arrayList0.size();
        if(v2 == 1) {
            return (t)arrayList0.get(0);
        }
        boolean z = this.isQwertyMode();
        for(int v3 = 0; v3 < v2; ++v3) {
            t t0 = (t)arrayList0.get(v3);
            int v4 = z ? t0.getAlphabeticShortcut() : t0.getNumericShortcut();
            if(v4 == keyCharacterMap$KeyData0.meta[0] && (v1 & 2) == 0 || v4 == keyCharacterMap$KeyData0.meta[2] && (v1 & 2) != 0 || z && v4 == 8 && v == 67) {
                return t0;
            }
        }
        return null;
    }

    public void changeMenuMode() {
        n n0 = this.e;
        if(n0 != null) {
            n0.onMenuModeChange(this);
        }
    }

    @Override  // android.view.Menu
    public void clear() {
        t t0 = this.x;
        if(t0 != null) {
            this.collapseItemActionView(t0);
        }
        this.f.clear();
        this.onItemsChanged(true);
    }

    public void clearAll() {
        this.q = true;
        this.clear();
        this.clearHeader();
        this.w.clear();
        this.q = false;
        this.r = false;
        this.s = false;
        this.onItemsChanged(true);
    }

    public void clearHeader() {
        this.o = null;
        this.n = null;
        this.p = null;
        this.onItemsChanged(false);
    }

    @Override  // android.view.Menu
    public void close() {
        this.close(true);
    }

    public final void close(boolean z) {
        if(this.u) {
            return;
        }
        this.u = true;
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            D d0 = (D)weakReference0.get();
            if(d0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                d0.onCloseMenu(this, z);
            }
        }
        this.u = false;
    }

    public boolean collapseItemActionView(t t0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        boolean z = false;
        if(!copyOnWriteArrayList0.isEmpty() && this.x == t0) {
            this.stopDispatchingItemsChanged();
            for(Object object0: copyOnWriteArrayList0) {
                WeakReference weakReference0 = (WeakReference)object0;
                D d0 = (D)weakReference0.get();
                if(d0 == null) {
                    copyOnWriteArrayList0.remove(weakReference0);
                }
                else {
                    z = d0.collapseItemActionView(this, t0);
                    if(z) {
                        break;
                    }
                }
            }
            this.startDispatchingItemsChanged();
            if(z) {
                this.x = null;
            }
        }
        return z;
    }

    public final void d(ArrayList arrayList0, int v, KeyEvent keyEvent0) {
        boolean z = this.isQwertyMode();
        int v1 = keyEvent0.getModifiers();
        KeyCharacterMap.KeyData keyCharacterMap$KeyData0 = new KeyCharacterMap.KeyData();
        if(!keyEvent0.getKeyData(keyCharacterMap$KeyData0) && v != 67) {
            return;
        }
        ArrayList arrayList1 = this.f;
        int v2 = arrayList1.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            t t0 = (t)arrayList1.get(v3);
            if(t0.hasSubMenu()) {
                ((p)t0.getSubMenu()).d(arrayList0, v, keyEvent0);
            }
            int v4 = z ? t0.getAlphabeticShortcut() : t0.getNumericShortcut();
            if((v1 & 0x1100F) == ((z ? t0.getAlphabeticModifiers() : t0.getNumericModifiers()) & 0x1100F) && v4 != 0 && ((v4 == keyCharacterMap$KeyData0.meta[0] || v4 == keyCharacterMap$KeyData0.meta[2] || z && v4 == 8 && v == 67) && t0.isEnabled())) {
                arrayList0.add(t0);
            }
        }
    }

    public final void e(int v, boolean z) {
        if(v >= 0) {
            ArrayList arrayList0 = this.f;
            if(v < arrayList0.size()) {
                arrayList0.remove(v);
                if(z) {
                    this.onItemsChanged(true);
                }
            }
        }
    }

    public boolean expandItemActionView(t t0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        boolean z = false;
        if(copyOnWriteArrayList0.isEmpty()) {
            return false;
        }
        this.stopDispatchingItemsChanged();
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            D d0 = (D)weakReference0.get();
            if(d0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                z = d0.expandItemActionView(this, t0);
                if(z) {
                    break;
                }
            }
        }
        this.startDispatchingItemsChanged();
        if(z) {
            this.x = t0;
        }
        return z;
    }

    public final void f(int v, CharSequence charSequence0, int v1, Drawable drawable0, View view0) {
        if(view0 == null) {
            if(v > 0) {
                this.n = this.b.getText(v);
            }
            else if(charSequence0 != null) {
                this.n = charSequence0;
            }
            if(v1 > 0) {
                this.o = h.getDrawable(this.getContext(), v1);
            }
            else if(drawable0 != null) {
                this.o = drawable0;
            }
            this.p = null;
        }
        else {
            this.p = view0;
            this.n = null;
            this.o = null;
        }
        this.onItemsChanged(false);
    }

    public int findGroupIndex(int v) {
        return this.findGroupIndex(v, 0);
    }

    public int findGroupIndex(int v, int v1) {
        int v2 = this.size();
        if(v1 < 0) {
            v1 = 0;
        }
        while(v1 < v2) {
            if(((t)this.f.get(v1)).getGroupId() == v) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    @Override  // android.view.Menu
    public MenuItem findItem(int v) {
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            MenuItem menuItem0 = (t)this.f.get(v2);
            if(((t)menuItem0).getItemId() == v) {
                return menuItem0;
            }
            if(((t)menuItem0).hasSubMenu()) {
                MenuItem menuItem1 = ((t)menuItem0).getSubMenu().findItem(v);
                if(menuItem1 != null) {
                    return menuItem1;
                }
            }
        }
        return null;
    }

    public int findItemIndex(int v) {
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((t)this.f.get(v2)).getItemId() == v) {
                return v2;
            }
        }
        return -1;
    }

    public void flagActionItems() {
        ArrayList arrayList0 = this.getVisibleItems();
        if(!this.k) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        boolean z = false;
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            D d0 = (D)weakReference0.get();
            if(d0 == null) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
            else {
                z |= d0.flagActionItems();
            }
        }
        ArrayList arrayList1 = this.i;
        ArrayList arrayList2 = this.j;
        if(z) {
            arrayList1.clear();
            arrayList2.clear();
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                t t0 = (t)arrayList0.get(v1);
                if(t0.isActionButton()) {
                    arrayList1.add(t0);
                }
                else {
                    arrayList2.add(t0);
                }
            }
        }
        else {
            arrayList1.clear();
            arrayList2.clear();
            arrayList2.addAll(this.getVisibleItems());
        }
        this.k = false;
    }

    public final void g(boolean z) {
        this.d = z && this.b.getConfiguration().keyboard != 1 && K0.shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration.get(this.a), this.a);
    }

    public ArrayList getActionItems() {
        this.flagActionItems();
        return this.i;
    }

    public String getActionViewStatesKey() {
        return "android:menu:actionviewstates";
    }

    public Context getContext() {
        return this.a;
    }

    public t getExpandedItem() {
        return this.x;
    }

    public Drawable getHeaderIcon() {
        return this.o;
    }

    public CharSequence getHeaderTitle() {
        return this.n;
    }

    public View getHeaderView() {
        return this.p;
    }

    @Override  // android.view.Menu
    public MenuItem getItem(int v) {
        return (MenuItem)this.f.get(v);
    }

    public ArrayList getNonActionItems() {
        this.flagActionItems();
        return this.j;
    }

    public p getRootMenu() {
        return this;
    }

    public ArrayList getVisibleItems() {
        ArrayList arrayList0 = this.g;
        if(!this.h) {
            return arrayList0;
        }
        arrayList0.clear();
        ArrayList arrayList1 = this.f;
        int v = arrayList1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            t t0 = (t)arrayList1.get(v1);
            if(t0.isVisible()) {
                arrayList0.add(t0);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList0;
    }

    @Override  // android.view.Menu
    public boolean hasVisibleItems() {
        if(this.z) {
            return true;
        }
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((t)this.f.get(v1)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isDispatchingItemsChanged() {
        return !this.q;
    }

    public boolean isGroupDividerEnabled() {
        return this.y;
    }

    public boolean isQwertyMode() {
        return this.c;
    }

    @Override  // android.view.Menu
    public boolean isShortcutKey(int v, KeyEvent keyEvent0) {
        return this.c(v, keyEvent0) != null;
    }

    public boolean isShortcutsVisible() {
        return this.d;
    }

    public void onItemsChanged(boolean z) {
        if(this.q) {
            this.r = true;
            if(z) {
                this.s = true;
            }
        }
        else {
            if(z) {
                this.h = true;
                this.k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
            if(!copyOnWriteArrayList0.isEmpty()) {
                this.stopDispatchingItemsChanged();
                for(Object object0: copyOnWriteArrayList0) {
                    WeakReference weakReference0 = (WeakReference)object0;
                    D d0 = (D)weakReference0.get();
                    if(d0 == null) {
                        copyOnWriteArrayList0.remove(weakReference0);
                    }
                    else {
                        d0.updateMenuView(z);
                    }
                }
                this.startDispatchingItemsChanged();
            }
        }
    }

    @Override  // android.view.Menu
    public boolean performIdentifierAction(int v, int v1) {
        return this.performItemAction(this.findItem(v), v1);
    }

    public boolean performItemAction(MenuItem menuItem0, int v) {
        return this.performItemAction(menuItem0, null, v);
    }

    public boolean performItemAction(MenuItem menuItem0, D d0, int v) {
        boolean z = false;
        if(((t)menuItem0) != null && ((t)menuItem0).isEnabled()) {
            boolean z1 = ((t)menuItem0).invoke();
            e e0 = ((t)menuItem0).getSupportActionProvider();
            boolean z2 = e0 != null && e0.hasSubMenu();
            if(((t)menuItem0).hasCollapsibleActionView()) {
                z1 |= ((t)menuItem0).expandActionView();
                if(z1) {
                    this.close(true);
                    return true;
                }
            }
            else if(((t)menuItem0).hasSubMenu() || z2) {
                if((v & 4) == 0) {
                    this.close(false);
                }
                if(!((t)menuItem0).hasSubMenu()) {
                    ((t)menuItem0).setSubMenu(new L(this.getContext(), this, ((t)menuItem0)));
                }
                L l0 = (L)((t)menuItem0).getSubMenu();
                if(z2) {
                    e0.onPrepareSubMenu(l0);
                }
                CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
                if(!copyOnWriteArrayList0.isEmpty()) {
                    if(d0 != null) {
                        z = d0.onSubMenuSelected(l0);
                    }
                    for(Object object0: copyOnWriteArrayList0) {
                        WeakReference weakReference0 = (WeakReference)object0;
                        D d1 = (D)weakReference0.get();
                        if(d1 == null) {
                            copyOnWriteArrayList0.remove(weakReference0);
                        }
                        else if(!z) {
                            z = d1.onSubMenuSelected(l0);
                        }
                    }
                }
                z1 |= z;
                if(!z1) {
                    this.close(true);
                }
            }
            else if((v & 1) == 0) {
                this.close(true);
                return z1;
            }
            return z1;
        }
        return false;
    }

    @Override  // android.view.Menu
    public boolean performShortcut(int v, KeyEvent keyEvent0, int v1) {
        t t0 = this.c(v, keyEvent0);
        boolean z = t0 == null ? false : this.performItemAction(t0, v1);
        if((v1 & 2) != 0) {
            this.close(true);
        }
        return z;
    }

    @Override  // android.view.Menu
    public void removeGroup(int v) {
        int v1 = this.findGroupIndex(v);
        if(v1 >= 0) {
            ArrayList arrayList0 = this.f;
            int v2 = arrayList0.size();
            for(int v3 = 0; v3 < v2 - v1 && ((t)arrayList0.get(v1)).getGroupId() == v; ++v3) {
                this.e(v1, false);
            }
            this.onItemsChanged(true);
        }
    }

    @Override  // android.view.Menu
    public void removeItem(int v) {
        this.e(this.findItemIndex(v), true);
    }

    public void removeItemAt(int v) {
        this.e(v, true);
    }

    public void removeMenuPresenter(D d0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        for(Object object0: copyOnWriteArrayList0) {
            WeakReference weakReference0 = (WeakReference)object0;
            D d1 = (D)weakReference0.get();
            if(d1 == null || d1 == d0) {
                copyOnWriteArrayList0.remove(weakReference0);
            }
        }
    }

    public void restoreActionViewStates(Bundle bundle0) {
        if(bundle0 == null) {
            return;
        }
        SparseArray sparseArray0 = bundle0.getSparseParcelableArray(this.getActionViewStatesKey());
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            MenuItem menuItem0 = this.getItem(v1);
            View view0 = menuItem0.getActionView();
            if(view0 != null && view0.getId() != -1) {
                view0.restoreHierarchyState(sparseArray0);
            }
            if(menuItem0.hasSubMenu()) {
                ((L)menuItem0.getSubMenu()).restoreActionViewStates(bundle0);
            }
        }
        int v2 = bundle0.getInt("android:menu:expandedactionview");
        if(v2 > 0) {
            MenuItem menuItem1 = this.findItem(v2);
            if(menuItem1 != null) {
                menuItem1.expandActionView();
            }
        }
    }

    public void restorePresenterStates(Bundle bundle0) {
        SparseArray sparseArray0 = bundle0.getSparseParcelableArray("android:menu:presenters");
        if(sparseArray0 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
            if(!copyOnWriteArrayList0.isEmpty()) {
                for(Object object0: copyOnWriteArrayList0) {
                    WeakReference weakReference0 = (WeakReference)object0;
                    D d0 = (D)weakReference0.get();
                    if(d0 == null) {
                        copyOnWriteArrayList0.remove(weakReference0);
                    }
                    else {
                        int v = d0.getId();
                        if(v > 0) {
                            Parcelable parcelable0 = (Parcelable)sparseArray0.get(v);
                            if(parcelable0 != null) {
                                d0.onRestoreInstanceState(parcelable0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void saveActionViewStates(Bundle bundle0) {
        int v = this.size();
        SparseArray sparseArray0 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            MenuItem menuItem0 = this.getItem(v1);
            View view0 = menuItem0.getActionView();
            if(view0 != null && view0.getId() != -1) {
                if(sparseArray0 == null) {
                    sparseArray0 = new SparseArray();
                }
                view0.saveHierarchyState(sparseArray0);
                if(menuItem0.isActionViewExpanded()) {
                    bundle0.putInt("android:menu:expandedactionview", menuItem0.getItemId());
                }
            }
            if(menuItem0.hasSubMenu()) {
                ((L)menuItem0.getSubMenu()).saveActionViewStates(bundle0);
            }
        }
        if(sparseArray0 != null) {
            bundle0.putSparseParcelableArray(this.getActionViewStatesKey(), sparseArray0);
        }
    }

    public void savePresenterStates(Bundle bundle0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.w;
        if(!copyOnWriteArrayList0.isEmpty()) {
            SparseArray sparseArray0 = new SparseArray();
            for(Object object0: copyOnWriteArrayList0) {
                WeakReference weakReference0 = (WeakReference)object0;
                D d0 = (D)weakReference0.get();
                if(d0 == null) {
                    copyOnWriteArrayList0.remove(weakReference0);
                }
                else {
                    int v = d0.getId();
                    if(v > 0) {
                        Parcelable parcelable0 = d0.onSaveInstanceState();
                        if(parcelable0 != null) {
                            sparseArray0.put(v, parcelable0);
                        }
                    }
                }
            }
            bundle0.putSparseParcelableArray("android:menu:presenters", sparseArray0);
        }
    }

    public void setCallback(n n0) {
        this.e = n0;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
        this.m = contextMenu$ContextMenuInfo0;
    }

    public p setDefaultShowAsAction(int v) {
        this.l = v;
        return this;
    }

    @Override  // android.view.Menu
    public void setGroupCheckable(int v, boolean z, boolean z1) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            t t0 = (t)arrayList0.get(v2);
            if(t0.getGroupId() == v) {
                t0.setExclusiveCheckable(z1);
                t0.setCheckable(z);
            }
        }
    }

    @Override  // A0.a
    public void setGroupDividerEnabled(boolean z) {
        this.y = z;
    }

    @Override  // android.view.Menu
    public void setGroupEnabled(int v, boolean z) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            t t0 = (t)arrayList0.get(v2);
            if(t0.getGroupId() == v) {
                t0.setEnabled(z);
            }
        }
    }

    @Override  // android.view.Menu
    public void setGroupVisible(int v, boolean z) {
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        boolean z1 = false;
        for(int v2 = 0; v2 < v1; ++v2) {
            t t0 = (t)arrayList0.get(v2);
            if(t0.getGroupId() == v) {
                int v3 = t0.y;
                int v4 = v3 & -9 | (z ? 0 : 8);
                t0.y = v4;
                if(v3 != v4) {
                    z1 = true;
                }
            }
        }
        if(z1) {
            this.onItemsChanged(true);
        }
    }

    public void setOptionalIconsVisible(boolean z) {
        this.t = z;
    }

    public void setOverrideVisibleItems(boolean z) {
        this.z = z;
    }

    @Override  // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        this.onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean z) {
        if(this.d == z) {
            return;
        }
        this.g(z);
        this.onItemsChanged(false);
    }

    @Override  // android.view.Menu
    public int size() {
        return this.f.size();
    }

    public void startDispatchingItemsChanged() {
        this.q = false;
        if(this.r) {
            this.r = false;
            this.onItemsChanged(this.s);
        }
    }

    public void stopDispatchingItemsChanged() {
        if(!this.q) {
            this.q = true;
            this.r = false;
            this.s = false;
        }
    }
}

