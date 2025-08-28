package p;

import A0.a;
import android.content.Context;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.collection.z0;
import java.util.ArrayList;
import q.G;
import q.y;

public final class g implements b {
    public final ActionMode.Callback a;
    public final Context b;
    public final ArrayList c;
    public final z0 d;

    public g(Context context0, ActionMode.Callback actionMode$Callback0) {
        super();
        this.b = context0;
        this.a = actionMode$Callback0;
        this.c = new ArrayList();
        this.d = new z0();
    }

    public ActionMode getActionModeWrapper(c c0) {
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ActionMode actionMode0 = (h)arrayList0.get(v1);
            if(actionMode0 != null && actionMode0.b == c0) {
                return actionMode0;
            }
        }
        ActionMode actionMode1 = new h(this.b, c0);
        arrayList0.add(actionMode1);
        return actionMode1;
    }

    @Override  // p.b
    public boolean onActionItemClicked(c c0, MenuItem menuItem0) {
        ActionMode actionMode0 = this.getActionModeWrapper(c0);
        y y0 = new y(this.b, ((A0.b)menuItem0));
        return this.a.onActionItemClicked(actionMode0, y0);
    }

    @Override  // p.b
    public boolean onCreateActionMode(c c0, Menu menu0) {
        ActionMode actionMode0 = this.getActionModeWrapper(c0);
        z0 z00 = this.d;
        Menu menu1 = (Menu)z00.get(menu0);
        if(menu1 == null) {
            menu1 = new G(this.b, ((a)menu0));
            z00.put(menu0, menu1);
        }
        return this.a.onCreateActionMode(actionMode0, menu1);
    }

    @Override  // p.b
    public void onDestroyActionMode(c c0) {
        ActionMode actionMode0 = this.getActionModeWrapper(c0);
        this.a.onDestroyActionMode(actionMode0);
    }

    @Override  // p.b
    public boolean onPrepareActionMode(c c0, Menu menu0) {
        ActionMode actionMode0 = this.getActionModeWrapper(c0);
        z0 z00 = this.d;
        Menu menu1 = (Menu)z00.get(menu0);
        if(menu1 == null) {
            menu1 = new G(this.b, ((a)menu0));
            z00.put(menu0, menu1);
        }
        return this.a.onPrepareActionMode(actionMode0, menu1);
    }
}

