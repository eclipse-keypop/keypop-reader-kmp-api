/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.reader.selection

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Presence Notification
 * Policy](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardPresenceNotificationPolicy)
 *
 * @since 3.0.0
 */
public enum class CardPresenceNotificationPolicy {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Card Presence Notification Policy, row
   * `ALWAYS`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardPresenceNotificationPolicy)
   *
   * @since 3.0.0
   */
  ALWAYS,
  /**
   * [Normative definition -- Terminal Reader API 3.0, Card Presence Notification Policy, row
   * `MATCHED_ONLY`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardPresenceNotificationPolicy)
   *
   * @since 3.0.0
   */
  MATCHED_ONLY
}
