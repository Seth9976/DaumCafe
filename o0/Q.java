package o0;

import android.view.View;
import m0.o;

public abstract class q extends o {
    public q() {
        super();
    }

    public static q makeSpline(String s) {
        if(s.startsWith("CUSTOM")) {
            return new e();
        }
        switch(s) {
            case "alpha": {
                return new d();  // 初始化器: Lo0/q;-><init>()V
            }
            case "elevation": {
                return new f();  // 初始化器: Lo0/q;-><init>()V
            }
            case "progress": {
                q q0 = new h();  // 初始化器: Lo0/q;-><init>()V
                q0.g = false;
                return q0;
            }
            case "rotation": {
                return new i();  // 初始化器: Lo0/q;-><init>()V
            }
            case "rotationX": {
                return new j();  // 初始化器: Lo0/q;-><init>()V
            }
            case "rotationY": {
                return new k();  // 初始化器: Lo0/q;-><init>()V
            }
            case "scaleX": {
                return new l();  // 初始化器: Lo0/q;-><init>()V
            }
            case "scaleY": {
                return new m();  // 初始化器: Lo0/q;-><init>()V
            }
            case "transitionPathRotate": {
                return new g();
            }
            case "translationX": {
                return new n();  // 初始化器: Lo0/q;-><init>()V
            }
            case "translationY": {
                return new o0.o();  // 初始化器: Lo0/q;-><init>()V
            }
            case "translationZ": {
                return new p();  // 初始化器: Lo0/q;-><init>()V
            }
            case "waveOffset": {
                return new d();  // 初始化器: Lo0/q;-><init>()V
            }
            case "waveVariesBy": {
                return new d();  // 初始化器: Lo0/q;-><init>()V
            }
            default: {
                return null;
            }
        }
    }

    public abstract void setProperty(View arg1, float arg2);
}

