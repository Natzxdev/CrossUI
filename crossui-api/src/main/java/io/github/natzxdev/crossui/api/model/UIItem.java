/*
 * CrossUI - https://github.com/Natzxdev/CrossUI
 * Copyright (c) 2026 Natzxdev
 * Licensed under the MIT License. See the LICENSE file in the crossui-api directory.
 */
package io.github.natzxdev.crossui.api.model;

import org.bukkit.inventory.ItemStack;

import java.util.Objects;

/**
 * An item shown at the top of a menu, next to a short description.
 *
 * <p>Java dialogs (1.21.6+) draw the real item. Bedrock forms cannot show an item inside the
 * text, so they show the description as text. The classic chest menu shows the item in a
 * slot in front of the buttons, which does nothing when clicked.</p>
 */
public final class UIItem {

    private final ItemStack item;
    private final String description;

    public UIItem(ItemStack item, String description) {
        this.item = Objects.requireNonNull(item, "item").clone();
        this.description = description == null ? "" : description;
    }

    /** A copy of the item. */
    public ItemStack item() {
        return item.clone();
    }

    /** Text next to the item. Supports legacy {@code &} color codes and {@code \n}. May be empty. */
    public String description() {
        return description;
    }
}
