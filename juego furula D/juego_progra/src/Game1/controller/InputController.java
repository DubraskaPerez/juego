package Game1.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputController implements KeyListener {
    private final boolean[] pressed = new boolean[256];
    private final boolean[] down = new boolean[256];

    @Override
    public void keyPressed(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (isValidKeyCode(keyCode)) {
            pressed[keyCode] = true;
            down[keyCode] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (isValidKeyCode(keyCode)) {
            down[keyCode] = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent event) {
    }

    public boolean isDown(int keyCode) {
        return isValidKeyCode(keyCode) && down[keyCode];
    }

    public boolean consumePress(int keyCode) {
        if (!isValidKeyCode(keyCode) || !pressed[keyCode]) {
            return false;
        }
        pressed[keyCode] = false;
        return true;
    }

    private boolean isValidKeyCode(int keyCode) {
        return keyCode >= 0 && keyCode < down.length;
    }
}
