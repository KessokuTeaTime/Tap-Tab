package band.kessokuteatime.taptab;

import java.lang.reflect.InvocationTargetException;
import java.util.Set;

final class InventoryProfilesNextCompat {
	private static final String[] HANDLER_CLASSES = {
			"org.anti_ad.mc.ipnext.event.autorefill.AutoRefillHandler",
			"org.anti_ad.mc.ipnext.event.AutoRefillHandler"
	};

	private static boolean resolved;
	private static Set<Integer> swappedSlots;

	private InventoryProfilesNextCompat() {
	}

	static void markSwapped(int menuSlot) {
		Set<Integer> slots = swappedSlots();
		if (slots != null) {
			slots.add(menuSlot);
		}
	}

	private static Set<Integer> swappedSlots() {
		if (!resolved) {
			resolved = true;
			swappedSlots = findSwappedSlots();
		}
		return swappedSlots;
	}

	@SuppressWarnings("unchecked")
	private static Set<Integer> findSwappedSlots() {
		for (String className : HANDLER_CLASSES) {
			try {
				Class<?> handlerClass = Class.forName(className);
				Object handler = handlerClass.getField("INSTANCE").get(null);
				Object slots = handlerClass.getMethod("getProfilesSwappedItems").invoke(handler);
				if (slots instanceof Set<?>) {
					return (Set<Integer>) slots;
				}
			} catch (ClassNotFoundException ignored) {
				// Inventory Profiles Next is optional.
			} catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException
					| InvocationTargetException | LinkageError ignored) {
				// An incompatible Inventory Profiles Next version cannot be integrated safely.
			}
		}
		return null;
	}
}
