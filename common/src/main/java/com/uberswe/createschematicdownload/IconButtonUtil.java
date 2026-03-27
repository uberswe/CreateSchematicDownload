package com.uberswe.createschematicdownload;

import com.simibubi.create.foundation.gui.widget.IconButton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class IconButtonUtil {
	// Converts the provided object, which should be an implementer of ScreenElement, into the appropriate ScreenElement
	// class for the currently running version of Create.
	// Create 6.0.x has ScreenElement split out into Catnip, whereas 0.5.x has it in Create Foundation.
	public static Object createScreenElement(Object object) {
		Class<?> screenElement = CreateVersionUtils.getScreenElementClass();
		return Proxy.newProxyInstance(
				screenElement.getClassLoader(),
				new Class<?>[] { screenElement },
				(p, m, args) -> object.getClass().getMethod(m.getName(), m.getParameterTypes()).invoke(object, args)
		);
	}

	// We have to call the constructor via reflection because the compiler generates a CHECKCAST instruction for the ScreenElement class.
	public static IconButton createIconButton(int x, int y, Object icon) {
		try {
			Constructor<IconButton> cons = IconButton.class.getConstructor(int.class, int.class, CreateVersionUtils.getScreenElementClass());
			return cons.newInstance(x, y, icon);
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | InstantiationException e) {
			throw new RuntimeException("Failed to create IconButton", e);
		}
	}

	// We have to call the method via reflection because AbstractSimiWidget moves between Create versions.
	public static void setButtonCallback(IconButton button, Runnable runnable) {
		try {
			Method withCallback = button.getClass().getMethod("withCallback", Runnable.class);
			withCallback.invoke(button, runnable);
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			throw new RuntimeException("Failed to set callback", e);
		}
	}

	// We have to call the method via reflection because the compiler generates a CHECKCAST instruction for the ScreenElement class.
	public static void setButtonIcon(IconButton button, Object icon) {
		try {
			Method setIcon = button.getClass().getMethod("setIcon", CreateVersionUtils.getScreenElementClass());
			setIcon.invoke(button, icon);
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			throw new RuntimeException("Failed to set icon", e);
		}
	}
}
