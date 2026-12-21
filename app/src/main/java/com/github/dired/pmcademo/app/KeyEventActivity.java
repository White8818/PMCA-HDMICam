package com.github.dired.pmcahdmicam;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;

public class KeyEventActivity extends BaseActivity {
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.log);

        textView = (TextView) findViewById(R.id.logView);
    }

    protected void log(String msg) {
        textView.append(msg + "\n");
    }

    protected boolean logKey(Boolean down, String key) {
        log(key + (down ? "按下" : "松开"));
        return true;
    }

    protected boolean logDial(String key, int value) {
        log(key + "转动：" + value);
        return true;
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (!super.onKeyDown(keyCode, event))
            log("未知按键按下：" + keyCode + " / " + event.getScanCode());
        return true;
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (!super.onKeyUp(keyCode, event))
            log("未知按键松开：" + keyCode + " / " + event.getScanCode());
        return true;
    }

    protected boolean onUpKeyDown() { return logKey(true, "上方向键"); }
    protected boolean onUpKeyUp() { return logKey(false, "上方向键"); }
    protected boolean onDownKeyDown() { return logKey(true, "下方向键"); }
    protected boolean onDownKeyUp() { return logKey(false, "下方向键"); }
    protected boolean onLeftKeyDown() { return logKey(true, "左方向键"); }
    protected boolean onLeftKeyUp() { return logKey(false, "左方向键"); }
    protected boolean onRightKeyDown() { return logKey(true, "右方向键"); }
    protected boolean onRightKeyUp() { return logKey(false, "右方向键"); }
    protected boolean onEnterKeyDown() { return logKey(true, "确认键"); }
    protected boolean onEnterKeyUp() { return logKey(false, "确认键"); }
    protected boolean onFnKeyDown() { return logKey(true, "Fn 键"); }
    protected boolean onFnKeyUp() { return logKey(false, "Fn 键"); }
    protected boolean onAelKeyDown() { return logKey(true, "AEL 键"); }
    protected boolean onAelKeyUp() { return logKey(false, "AEL 键"); }
    protected boolean onMenuKeyDown() { return logKey(true, "菜单键"); }
    protected boolean onMenuKeyUp() { return logKey(false, "菜单键"); }
    protected boolean onFocusKeyDown() { return logKey(true, "对焦键"); }
    protected boolean onFocusKeyUp() { return logKey(false, "对焦键"); }
    protected boolean onShutterKeyDown() { return logKey(true, "快门键"); }
    protected boolean onShutterKeyUp() { return logKey(false, "快门键"); }
    protected boolean onPlayKeyDown() { return logKey(true, "回放键"); }
    protected boolean onPlayKeyUp() { return logKey(false, "回放键"); }
    protected boolean onMovieKeyDown() { return logKey(true, "录像键"); }
    protected boolean onMovieKeyUp() { return logKey(false, "录像键"); }
    protected boolean onC1KeyDown() { return logKey(true, "C1 键"); }
    protected boolean onC1KeyUp() { return logKey(false, "C1 键"); }
    protected boolean onLensAttached() { log("镜头已安装"); return true; }
    protected boolean onLensDetached() { log("镜头已取下"); return true; }
    protected boolean onUpperDialChanged(int value) { return logDial("上拨轮", value); }
    protected boolean onLowerDialChanged(int value) { return logDial("下拨轮", value); }
    protected boolean onModeDialChanged(int value) { return logDial("模式拨轮", value); }
}
