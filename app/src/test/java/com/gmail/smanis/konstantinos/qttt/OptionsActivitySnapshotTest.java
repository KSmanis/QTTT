package com.gmail.smanis.konstantinos.qttt;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.graphics.Rect;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.TextView;
import app.cash.paparazzi.DeviceConfig;
import app.cash.paparazzi.Paparazzi;
import com.android.resources.ScreenOrientation;
import org.junit.Rule;
import org.junit.Test;

public class OptionsActivitySnapshotTest {
    @Rule public final Paparazzi paparazzi = new Paparazzi();

    @Test
    public void defaultOptions() {
        paparazzi.unsafeUpdateConfig(null, "Theme.AppCompat.Light.NoActionBar", null);
        View view = paparazzi.inflate(R.layout.activity_options);

        paparazzi.snapshot(view);
    }

    @Test
    public void greekOptions() {
        paparazzi.unsafeUpdateConfig(
                pixel2(ScreenOrientation.PORTRAIT, 1f, "el"),
                "Theme.AppCompat.Light.NoActionBar",
                null);
        View view = paparazzi.inflate(R.layout.activity_options);
        TextView playerLabel = view.findViewById(R.id.textView_player);

        assertEquals("Ανθρώπινος Παίκτης", playerLabel.getText().toString());
        paparazzi.snapshot(view);
    }

    @Test
    public void startIsReachableInLandscapeWithLargeFont() {
        DeviceConfig device = pixel2(ScreenOrientation.LANDSCAPE, 2f, "en");
        paparazzi.unsafeUpdateConfig(device, "Theme.AppCompat.Light.NoActionBar", null);
        View view = paparazzi.inflate(R.layout.activity_options);
        view.measure(
                MeasureSpec.makeMeasureSpec(device.getScreenWidth(), MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(device.getScreenHeight(), MeasureSpec.EXACTLY));
        view.layout(0, 0, device.getScreenWidth(), device.getScreenHeight());

        TextView start = view.findViewById(R.id.button_start);
        assertTrue(start.getHeight() >= start.getLineHeight());
        Rect bounds = new Rect();
        start.getDrawingRect(bounds);
        start.requestRectangleOnScreen(bounds, true);
        assertTrue(start.getLocalVisibleRect(bounds));
        assertEquals(start.getHeight(), bounds.height());
    }

    private static DeviceConfig pixel2(
            ScreenOrientation orientation, float fontScale, String locale) {
        DeviceConfig device = DeviceConfig.PIXEL_2;
        boolean landscape = orientation == ScreenOrientation.LANDSCAPE;
        return new DeviceConfig(
                landscape ? device.getScreenWidth() : device.getScreenHeight(),
                landscape ? device.getScreenHeight() : device.getScreenWidth(),
                device.getXdpi(),
                device.getYdpi(),
                orientation,
                device.getUiMode(),
                device.getNightMode(),
                device.getDensity(),
                fontScale,
                device.getLayoutDirection(),
                locale,
                device.getRatio(),
                device.getSize(),
                device.getKeyboard(),
                device.getTouchScreen(),
                device.getKeyboardState(),
                device.getSoftButtons(),
                device.getNavigation(),
                device.getScreenRound(),
                device.getReleased());
    }
}
