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
package org.eclipse.keypop.reader.selection.spi

/**
 * [Normative definition -- Terminal Reader API 3.0, Smart
 * Card](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_SmartCard)
 *
 * @since 3.0.0
 */
public interface SmartCard {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Get Power On
   * Data](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_SmartCard_getPowerOnData)
   *
   * @since 3.0.0
   */
  public fun getPowerOnData(): String?

  /**
   * [Normative definition -- Terminal Reader API 3.0, Is
   * Active](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#op_SmartCard_isActive)
   *
   * @since 3.0.0
   */
  public fun isActive(): Boolean
}
