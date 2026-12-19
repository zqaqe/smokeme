package ru.smokeme.jei;

import java.util.ArrayList;
import java.util.List;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Makes JEI treat every Smoke Me cigarette (a poisonous potato with its own item_model)
 * as a separate item, and adds all sorts to the JEI item list.
 */
public class SmokeMeJeiPlugin implements IModPlugin {
	private static final String NS = "smokebreak";

	// id|Russian name (the game shows the translated name when a language file exists)
	private static final String[] SORTS = {
		"classic|Обычная сигарета",
		"wood|Деревянная сигарета",
		"earth|Земляная сигарета",
		"stone|Каменная сигарета",
		"seed|Семечная сигарета",
		"sugar|Сахарная сигарета",
		"flower|Цветочная сигарета",
		"roast|Жареная сигарета",
		"apple|Яблочная сигарета",
		"pumpkin|Тыквенная сигарета",
		"bread|Хлебная сигарета",
		"bone|Костяная сигарета",
		"wool|Шерстяная сигарета",
		"raw|Сырая сигарета",
		"mint|Мятная сигарета",
		"ink|Чернильная сигарета",
		"copper|Медная сигарета",
		"iron|Железная сигарета",
		"lapis|Лазуритовая сигарета",
		"redstone|Редстоун-сигарета",
		"gold_bar|Купеческая сигарета",
		"emerald|Изумрудная сигарета",
		"diamond|Алмазная сигарета",
		"quartz|Кварцевая сигарета",
		"magma|Магмовая сигарета",
		"blaze|Адская сигарета",
		"warped|Искажённая сигарета",
		"nugget|Самородковая сигарета",
		"brick|Кирпичная сигарета",
		"golden|Золотая сигарета"
	};

	@Override
	public Identifier getPluginUid() {
		return Identifier.fromNamespaceAndPath("smokeme_jei", "main");
	}

	@Override
	public void registerItemSubtypes(ISubtypeRegistration registration) {
		registration.registerSubtypeInterpreter(Items.POISONOUS_POTATO, (stack, context) -> {
			Identifier model = stack.get(DataComponents.ITEM_MODEL);
			if (model != null && NS.equals(model.getNamespace())) {
				return model;
			}
			return null;
		});
	}

	@Override
	public void onRuntimeAvailable(IJeiRuntime runtime) {
		if (!FabricLoader.getInstance().isModLoaded(NS)) {
			return;
		}
		List<ItemStack> stacks = new ArrayList<>();
		stacks.add(make("nicotine", "Никотин"));
		for (String row : SORTS) {
			String[] p = row.split("\\|", 2);
			stacks.add(make(p[0], p[1]));
		}
		runtime.getIngredientManager().addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, stacks);
	}

	private static ItemStack make(String id, String fallbackName) {
		ItemStack stack = new ItemStack(Items.POISONOUS_POTATO);
		stack.remove(DataComponents.FOOD);
		stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath(NS, id));
		stack.set(DataComponents.ITEM_NAME, Component.translatableWithFallback("item." + NS + "." + id, fallbackName));
		return stack;
	}
}
