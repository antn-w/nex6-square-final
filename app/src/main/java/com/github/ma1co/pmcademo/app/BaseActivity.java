package com.github.ma1co.pmcademo.app;

import android.app.Activity;
import android.view.KeyEvent;

public class BaseActivity extends Activity {
    private static final int ISV_KEY_S1_1 = 516;
    private static final int ISV_KEY_S1_2 = 517;
    private static final int ISV_KEY_S2 = 518;
    private static final int ISV_KEY_MENU = 514;
    private static final int ISV_KEY_SK1 = 229;
    private static final int ISV_KEY_DELETE = 595;
    private static final int ISV_KEY_SK2 = 513;

    protected void setColorDepth(boolean highQuality) {
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        switch (event.getScanCode()) {
            case ISV_KEY_S1_1:
                return onFocusKeyDown();
            case ISV_KEY_S1_2:
                return true;
            case ISV_KEY_S2:
                return onShutterKeyDown();
            case ISV_KEY_MENU:
            case ISV_KEY_SK1:
                return onMenuKeyDown();
            case ISV_KEY_DELETE:
            case ISV_KEY_SK2:
                return onDeleteKeyDown();
            default:
                break;
        }
        switch (keyCode) {
            case KeyEvent.KEYCODE_FOCUS:
                return onFocusKeyDown();
            case KeyEvent.KEYCODE_CAMERA:
                return onShutterKeyDown();
            case KeyEvent.KEYCODE_MENU:
                return onMenuKeyDown();
            case KeyEvent.KEYCODE_DEL:
                return onDeleteKeyDown();
            default:
                return super.onKeyDown(keyCode, event);
        }
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        switch (event.getScanCode()) {
            case ISV_KEY_S1_1:
                return onFocusKeyUp();
            case ISV_KEY_S1_2:
                return true;
            case ISV_KEY_S2:
                return onShutterKeyUp();
            case ISV_KEY_MENU:
            case ISV_KEY_SK1:
            case ISV_KEY_DELETE:
            case ISV_KEY_SK2:
                return true;
            default:
                break;
        }
        switch (keyCode) {
            case KeyEvent.KEYCODE_FOCUS:
                return onFocusKeyUp();
            case KeyEvent.KEYCODE_CAMERA:
                return onShutterKeyUp();
            default:
                return super.onKeyUp(keyCode, event);
        }
    }

    protected boolean onFocusKeyDown() {
        return false;
    }

    protected boolean onFocusKeyUp() {
        return false;
    }

    protected boolean onShutterKeyDown() {
        return false;
    }

    protected boolean onShutterKeyUp() {
        return false;
    }

    protected boolean onMenuKeyDown() {
        return false;
    }

    protected boolean onDeleteKeyDown() {
        return false;
    }
}
