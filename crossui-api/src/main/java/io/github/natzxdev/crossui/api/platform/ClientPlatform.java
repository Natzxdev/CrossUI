/*
 * CrossUI - https://github.com/Natzxdev/CrossUI
 * Copyright (c) 2026 Natzxdev
 * Licensed under the MIT License. See the LICENSE file in the crossui-api directory.
 */
package io.github.natzxdev.crossui.api.platform;

/** The UI family a player's client is able to display. */
public enum ClientPlatform {
    /** Bedrock Edition client (via Geyser / Floodgate): rendered as Bedrock Forms. */
    BEDROCK,
    /** Java client 1.21.6 or newer: rendered as native Dialogs. */
    JAVA_DIALOG,
    /** Older Java client (for example through ViaVersion): rendered as inventory GUIs. */
    JAVA_LEGACY
}
