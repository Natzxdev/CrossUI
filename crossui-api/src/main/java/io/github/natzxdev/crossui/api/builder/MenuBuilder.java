/*
 * CrossUI - https://github.com/Natzxdev/CrossUI
 * Copyright (c) 2026 Natzxdev
 * Licensed under the MIT License. See the LICENSE file in the crossui-api directory.
 */
package io.github.natzxdev.crossui.api.builder;

import io.github.natzxdev.crossui.api.model.UIButton;
import io.github.natzxdev.crossui.api.model.UIItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/** Unified builder for a menu made of buttons. */
public final class MenuBuilder {

    private final Player player;
    private final Consumer<MenuBuilder> opener;
    private final List<UIButton> buttons = new ArrayList<>();
    private final List<UIItem> items = new ArrayList<>();
    private String title = "Menu";
    private String content = "";
    private Consumer<Player> onClose;

    /**
     * Internal: builders are created through {@link io.github.natzxdev.crossui.api.CrossUI}.
     * The opener is supplied by the CrossUI plugin.
     */
    public MenuBuilder(Player player, Consumer<MenuBuilder> opener) {
        this.player = Objects.requireNonNull(player, "player");
        this.opener = Objects.requireNonNull(opener, "opener");
    }

    public MenuBuilder title(String title) {
        this.title = Objects.requireNonNull(title, "title");
        return this;
    }

    public MenuBuilder content(String content) {
        this.content = Objects.requireNonNull(content, "content");
        return this;
    }

    /**
     * Shows an item with a short description above the buttons.
     *
     * <p>Java dialogs (1.21.6+) draw the item itself. Bedrock forms show the description as
     * text, and the chest menu shows the item in a slot that does nothing when clicked.</p>
     */
    public MenuBuilder item(ItemStack item, String description) {
        this.items.add(new UIItem(item, description));
        return this;
    }

    /** Same as {@link #item(ItemStack, String)} for a plain item of the given material. */
    public MenuBuilder item(Material material, String description) {
        return item(new ItemStack(Objects.requireNonNull(material, "material")), description);
    }

    public MenuBuilder button(UIButton button) {
        this.buttons.add(Objects.requireNonNull(button, "button"));
        return this;
    }

    public MenuBuilder button(String title, Consumer<Player> action) {
        return button(new UIButton(title, null, null, action));
    }

    public MenuBuilder button(String title, String subtext, Consumer<Player> action) {
        return button(new UIButton(title, subtext, null, action));
    }

    public MenuBuilder button(String title, String subtext, String icon, Consumer<Player> action) {
        return button(new UIButton(title, subtext, icon, action));
    }

    /** Called when the player dismisses the menu without choosing a button (not supported by Java Dialogs). */
    public MenuBuilder onClose(Consumer<Player> onClose) {
        this.onClose = onClose;
        return this;
    }

    public Player player() {
        return player;
    }

    public String title() {
        return title;
    }

    public String content() {
        return content;
    }

    public List<UIItem> items() {
        return Collections.unmodifiableList(items);
    }

    public List<UIButton> buttons() {
        return Collections.unmodifiableList(buttons);
    }

    public Consumer<Player> onClose() {
        return onClose;
    }

    /** Shows the menu using the best UI the player's client supports. */
    public void open() {
        opener.accept(this);
    }
}
