package U0;

import G0.H;
import G0.z;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

public final class a implements H {
    public final DrawerLayout a;

    public a(DrawerLayout drawerLayout0) {
        super();
        this.a = drawerLayout0;
    }

    @Override  // G0.H
    public boolean perform(View view0, z z0) {
        DrawerLayout drawerLayout0 = this.a;
        if(drawerLayout0.isDrawerOpen(view0) && drawerLayout0.getDrawerLockMode(view0) != 2) {
            drawerLayout0.closeDrawer(view0);
            return true;
        }
        return false;
    }
}

